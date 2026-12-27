package com.adjust.sdk.network;

import android.content.Context;
import android.net.Uri;
import coil3.network.internal.UtilsKt;
import com.adjust.sdk.ActivityKind;
import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.AdjustSigner;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.PackageBuilder;
import com.adjust.sdk.ResponseData;
import com.adjust.sdk.SharedPreferencesManager;
import com.adjust.sdk.TrackingState;
import com.adjust.sdk.Util;
import com.adjust.sdk.network.IActivityPackageSender;
import com.adjust.sdk.network.UtilNetworking;
import com.adjust.sdk.scheduler.SingleThreadCachedScheduler;
import com.adjust.sdk.scheduler.ThreadExecutor;
import com.google.common.net.HttpHeaders;
import com.miami.game.core.firebase.notification.NotificationIntentExtras;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONException;
import org.json.JSONObject;
public class ActivityPackageSender implements IActivityPackageSender {
    private String basePath;
    private String clientSdk;
    private int connectionTimeout;
    private Context context;
    private String gdprPath;
    private String purchaseVerificationPath;
    private String subscriptionPath;
    private UrlStrategy urlStrategy;
    private ILogger logger = AdjustFactory.getLogger();
    private ThreadExecutor executor = new SingleThreadCachedScheduler("ActivityPackageSender");
    private UtilNetworking.IHttpsURLConnectionProvider httpsURLConnectionProvider = AdjustFactory.getHttpsURLConnectionProvider();
    private UtilNetworking.IConnectionOptions connectionOptions = AdjustFactory.getConnectionOptions();

    public ActivityPackageSender(List<String> list, boolean z, String str, String str2, String str3, String str4, String str5, int i, Context context) {
        this.basePath = str;
        this.gdprPath = str2;
        this.subscriptionPath = str3;
        this.purchaseVerificationPath = str4;
        this.clientSdk = str5;
        this.connectionTimeout = i;
        this.context = context;
        this.urlStrategy = new UrlStrategy(AdjustFactory.getBaseUrl(), AdjustFactory.getGdprUrl(), AdjustFactory.getSubscriptionUrl(), AdjustFactory.getPurchaseVerificationUrl(), list, z);
    }

    private DataOutputStream configConnectionForGET(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.setRequestMethod(UtilsKt.HTTP_METHOD_GET);
        return null;
    }

    private DataOutputStream configConnectionForPOST(HttpsURLConnection httpsURLConnection, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setDoOutput(true);
        String generatePOSTBodyString = generatePOSTBodyString(map, map2, map3);
        if (generatePOSTBodyString == null) {
            return null;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
        dataOutputStream.writeBytes(generatePOSTBodyString);
        return dataOutputStream;
    }

    private String errorMessage(Throwable th, String str, ActivityPackage activityPackage) {
        return Util.formatString("%s. (%s)", activityPackage.getFailureMessage(), Util.getReasonString(str, th));
    }

    private static String extractAuthorizationHeader(Map<String, String> map) {
        return map.remove("authorization");
    }

    private static String extractTargetUrl(Map<String, String> map, ActivityKind activityKind, UrlStrategy urlStrategy) {
        String remove = map.remove("endpoint");
        return remove != null ? remove : urlStrategy.targetUrlByActivityKind(activityKind);
    }

    private String generatePOSTBodyString(Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        StringBuilder sb = new StringBuilder();
        if (map3 != null && !map3.isEmpty()) {
            injectParametersToPOSTStringBuilder(map3, sb);
        } else {
            if (map != null && !map.isEmpty()) {
                injectParametersToPOSTStringBuilder(map, sb);
            }
            if (map2 != null && !map2.isEmpty()) {
                injectParametersToPOSTStringBuilder(map2, sb);
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '&') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private String generateUrlStringForGET(ActivityKind activityKind, String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        URL url = new URL(urlWithExtraPathByActivityKind(activityKind, extractTargetUrl(map3, activityKind, this.urlStrategy)));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(url.getProtocol());
        builder.encodedAuthority(url.getAuthority());
        builder.path(url.getPath());
        builder.appendPath(str);
        this.logger.debug("Making request to url: %s", builder.toString());
        if (map3 == null || map3.isEmpty()) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builder.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            if (map2 != null) {
                for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                    builder.appendQueryParameter(entry2.getKey(), entry2.getValue());
                }
            }
        } else {
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                builder.appendQueryParameter(entry3.getKey(), entry3.getValue());
            }
        }
        return builder.build().toString();
    }

    private String generateUrlStringForPOST(ActivityKind activityKind, String str, Map<String, String> map) {
        String formatString = Util.formatString("%s%s", urlWithExtraPathByActivityKind(activityKind, extractTargetUrl(map, activityKind, this.urlStrategy)), str);
        this.logger.debug("Making request to url : %s", formatString);
        return formatString;
    }

    private void injectParametersToPOSTStringBuilder(Map<String, String> map, StringBuilder sb) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String encode = URLEncoder.encode(entry.getKey(), "UTF-8");
            String value = entry.getValue();
            String encode2 = value != null ? URLEncoder.encode(value, "UTF-8") : "";
            sb.append(encode);
            sb.append("=");
            sb.append(encode2);
            sb.append("&");
        }
    }

    private void localError(Throwable th, String str, ResponseData responseData, int i) {
        String errorMessage = errorMessage(th, str, responseData.activityPackage);
        this.logger.error(errorMessage, new Object[0]);
        responseData.message = errorMessage;
        responseData.willRetry = false;
        responseData.activityPackage.addError(i);
    }

    private void parseResponse(ResponseData responseData, String str) {
        JSONObject jSONObject;
        if (str.length() == 0) {
            this.logger.error("Empty response string", new Object[0]);
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            this.logger.error(errorMessage(e, "Failed to parse JSON response", responseData.activityPackage), new Object[0]);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        responseData.jsonResponse = jSONObject;
        responseData.message = UtilNetworking.extractJsonString(jSONObject, "message");
        responseData.adid = UtilNetworking.extractJsonString(jSONObject, "adid");
        responseData.timestamp = UtilNetworking.extractJsonString(jSONObject, "timestamp");
        String extractJsonString = UtilNetworking.extractJsonString(jSONObject, "tracking_state");
        if (extractJsonString != null && extractJsonString.equals("opted_out")) {
            responseData.trackingState = TrackingState.OPTED_OUT;
        }
        responseData.askIn = UtilNetworking.extractJsonLong(jSONObject, "ask_in");
        responseData.retryIn = UtilNetworking.extractJsonLong(jSONObject, "retry_in");
        responseData.continueIn = UtilNetworking.extractJsonLong(jSONObject, "continue_in");
        responseData.attribution = Util.attributionFromJson(jSONObject.optJSONObject("attribution"), Util.getSdkPrefixPlatform(this.clientSdk));
        responseData.resolvedDeeplink = UtilNetworking.extractJsonString(jSONObject, "resolved_click_url");
        responseData.controlParams = jSONObject.optJSONObject("control_params");
    }

    private void remoteError(Throwable th, String str, ResponseData responseData, Integer num) {
        String str2 = errorMessage(th, str, responseData.activityPackage) + " Will retry later";
        this.logger.error(str2, new Object[0]);
        responseData.message = str2;
        responseData.willRetry = true;
        responseData.activityPackage.addError(num.intValue());
    }

    private boolean shouldRetryToSendWithUrlStrategy(ResponseData responseData) {
        if (responseData.jsonResponse != null) {
            this.logger.debug("Will not retry with current url strategy, already got a valid json response", new Object[0]);
            this.urlStrategy.resetAfterSuccess();
            return false;
        }
        boolean shouldRetryAfterFailure = this.urlStrategy.shouldRetryAfterFailure(responseData.activityKind);
        ILogger iLogger = this.logger;
        if (shouldRetryAfterFailure) {
            iLogger.error("Failed with current url strategy, but it will retry with new", new Object[0]);
            return true;
        }
        iLogger.error("Failed with current url strategy and it will not retry", new Object[0]);
        return false;
    }

    private Map<String, String> signParameters(ActivityPackage activityPackage, Map<String, String> map) {
        HashMap hashMap = new HashMap(activityPackage.getParameters());
        if (map != null) {
            hashMap.putAll(map);
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("client_sdk", activityPackage.getClientSdk());
        hashMap2.put("activity_kind", activityPackage.getActivityKind().toString());
        hashMap2.put("endpoint", this.urlStrategy.targetUrlByActivityKind(activityPackage.getActivityKind()));
        JSONObject controlParamsJson = SharedPreferencesManager.getDefaultInstance(this.context).getControlParamsJson();
        if (controlParamsJson != null) {
            Iterator<String> keys = controlParamsJson.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if (controlParamsJson.get(next) instanceof String) {
                        hashMap2.put(next, (String) controlParamsJson.get(next));
                    }
                } catch (JSONException unused) {
                    this.logger.error("JSONException while iterating control params", new Object[0]);
                }
            }
        }
        return AdjustSigner.sign(hashMap, hashMap2, this.context, this.logger);
    }

    private void tryToGetResponse(ResponseData responseData) {
        ActivityPackageSender activityPackageSender;
        String extractAuthorizationHeader;
        boolean z;
        boolean z2;
        ActivityPackageSender activityPackageSender2;
        String generateUrlStringForPOST;
        DataOutputStream configConnectionForPOST;
        DataOutputStream dataOutputStream = null;
        try {
            try {
                extractAuthorizationHeader = extractAuthorizationHeader(responseData.signedParameters);
                this.logger.verbose("authorizationHeader: %s", extractAuthorizationHeader);
                z = true;
                z2 = responseData.activityPackage.getActivityKind() == ActivityKind.ATTRIBUTION;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    } catch (IOException e) {
                        activityPackageSender.logger.error(activityPackageSender.errorMessage(e, "Flushing and closing connection output stream", responseData.activityPackage), new Object[0]);
                    }
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e2) {
            e = e2;
            activityPackageSender = this;
        } catch (MalformedURLException e3) {
            e = e3;
            activityPackageSender = this;
        } catch (ProtocolException e4) {
            e = e4;
            activityPackageSender = this;
        } catch (SocketTimeoutException e5) {
            e = e5;
            activityPackageSender = this;
        } catch (SSLHandshakeException e6) {
            e = e6;
            activityPackageSender = this;
        } catch (IOException e7) {
            e = e7;
            activityPackageSender = this;
        } catch (Throwable th2) {
            th = th2;
            activityPackageSender = this;
        }
        try {
            if (z2) {
                activityPackageSender2 = this;
                generateUrlStringForPOST = activityPackageSender2.generateUrlStringForGET(responseData.activityPackage.getActivityKind(), responseData.activityPackage.getPath(), responseData.activityPackage.getParameters(), responseData.sendingParameters, responseData.signedParameters);
            } else {
                activityPackageSender2 = this;
                generateUrlStringForPOST = activityPackageSender2.generateUrlStringForPOST(responseData.activityPackage.getActivityKind(), responseData.activityPackage.getPath(), responseData.signedParameters);
            }
            HttpsURLConnection generateHttpsURLConnection = activityPackageSender2.httpsURLConnectionProvider.generateHttpsURLConnection(new URL(generateUrlStringForPOST));
            activityPackageSender2.connectionOptions.applyConnectionOptions(generateHttpsURLConnection, activityPackageSender2.clientSdk, activityPackageSender2.connectionTimeout);
            if (extractAuthorizationHeader != null) {
                generateHttpsURLConnection.setRequestProperty(HttpHeaders.AUTHORIZATION, extractAuthorizationHeader);
            }
            if (z2) {
                configConnectionForPOST = activityPackageSender2.configConnectionForGET(generateHttpsURLConnection);
            } else {
                configConnectionForPOST = activityPackageSender2.configConnectionForPOST(generateHttpsURLConnection, responseData.activityPackage.getParameters(), responseData.sendingParameters, responseData.signedParameters);
            }
            DataOutputStream dataOutputStream2 = configConnectionForPOST;
            Integer readConnectionResponse = activityPackageSender2.readConnectionResponse(generateHttpsURLConnection, responseData);
            responseData.success = responseData.jsonResponse != null && responseData.retryIn == null && readConnectionResponse != null && readConnectionResponse.intValue() == 200;
            JSONObject jSONObject = responseData.jsonResponse;
            if (jSONObject != null && responseData.retryIn == null) {
                z = false;
            }
            responseData.willRetry = z;
            if (jSONObject == null) {
                responseData.activityPackage.addError(1000);
            } else if (responseData.retryIn != null) {
                responseData.activityPackage.addError(1001);
            }
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (IOException e8) {
                    activityPackageSender2.logger.error(activityPackageSender2.errorMessage(e8, "Flushing and closing connection output stream", responseData.activityPackage), new Object[0]);
                }
            }
        } catch (UnsupportedEncodingException e9) {
            e = e9;
            activityPackageSender.localError(e, "Failed to encode parameters", responseData, 1002);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e10) {
                    String errorMessage = activityPackageSender.errorMessage(e10, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger = activityPackageSender.logger;
                    iLogger.error(errorMessage, new Object[0]);
                    responseData = iLogger;
                }
            }
        } catch (MalformedURLException e11) {
            e = e11;
            activityPackageSender.localError(e, "Malformed URL", responseData, 1003);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e12) {
                    String errorMessage2 = activityPackageSender.errorMessage(e12, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger2 = activityPackageSender.logger;
                    iLogger2.error(errorMessage2, new Object[0]);
                    responseData = iLogger2;
                }
            }
        } catch (ProtocolException e13) {
            e = e13;
            activityPackageSender.localError(e, "Protocol Error", responseData, 1004);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e14) {
                    String errorMessage3 = activityPackageSender.errorMessage(e14, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger3 = activityPackageSender.logger;
                    iLogger3.error(errorMessage3, new Object[0]);
                    responseData = iLogger3;
                }
            }
        } catch (SocketTimeoutException e15) {
            e = e15;
            activityPackageSender.remoteError(e, "Request timed out", responseData, 1005);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e16) {
                    String errorMessage4 = activityPackageSender.errorMessage(e16, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger4 = activityPackageSender.logger;
                    iLogger4.error(errorMessage4, new Object[0]);
                    responseData = iLogger4;
                }
            }
        } catch (SSLHandshakeException e17) {
            e = e17;
            activityPackageSender.remoteError(e, "Certificate failed", responseData, 1006);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e18) {
                    String errorMessage5 = activityPackageSender.errorMessage(e18, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger5 = activityPackageSender.logger;
                    iLogger5.error(errorMessage5, new Object[0]);
                    responseData = iLogger5;
                }
            }
        } catch (IOException e19) {
            e = e19;
            activityPackageSender.remoteError(e, "Request failed", responseData, 1007);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e20) {
                    String errorMessage6 = activityPackageSender.errorMessage(e20, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger6 = activityPackageSender.logger;
                    iLogger6.error(errorMessage6, new Object[0]);
                    responseData = iLogger6;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            activityPackageSender.localError(th, "Sending SDK package", responseData, ErrorCodes.THROWABLE);
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    responseData = responseData;
                } catch (IOException e21) {
                    String errorMessage7 = activityPackageSender.errorMessage(e21, "Flushing and closing connection output stream", responseData.activityPackage);
                    ILogger iLogger7 = activityPackageSender.logger;
                    iLogger7.error(errorMessage7, new Object[0]);
                    responseData = iLogger7;
                }
            }
        }
    }

    private Map<String, String> updateSendingParameters(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        PackageBuilder.addString(map, NotificationIntentExtras.SENT_AT, Util.dateFormatter.format(Long.valueOf(System.currentTimeMillis())));
        return map;
    }

    private String urlWithExtraPathByActivityKind(ActivityKind activityKind, String str) {
        if (activityKind == ActivityKind.GDPR) {
            if (this.gdprPath != null) {
                return str + this.gdprPath;
            }
        } else if (activityKind == ActivityKind.SUBSCRIPTION) {
            if (this.subscriptionPath != null) {
                return str + this.subscriptionPath;
            }
        } else if (activityKind == ActivityKind.PURCHASE_VERIFICATION) {
            if (this.purchaseVerificationPath != null) {
                return str + this.purchaseVerificationPath;
            }
        } else if (this.basePath != null) {
            return str + this.basePath;
        }
        return str;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Integer readConnectionResponse(javax.net.ssl.HttpsURLConnection r7, com.adjust.sdk.ResponseData r8) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 0
            r7.connect()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            int r3 = r7.getResponseCode()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r4 = 400(0x190, float:5.6E-43)
            if (r3 < r4) goto L1b
            java.io.InputStream r3 = r7.getErrorStream()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            goto L1f
        L1b:
            java.io.InputStream r3 = r7.getInputStream()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
        L1f:
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
        L29:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            if (r4 == 0) goto L48
            r0.append(r4)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            goto L29
        L33:
            r6 = move-exception
            goto Lad
        L36:
            r3 = move-exception
            java.lang.String r4 = "Connecting and reading response"
            com.adjust.sdk.ActivityPackage r5 = r8.activityPackage     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = r6.errorMessage(r3, r4, r5)     // Catch: java.lang.Throwable -> L33
            com.adjust.sdk.ILogger r4 = r6.logger     // Catch: java.lang.Throwable -> L33
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L33
            r4.error(r3, r5)     // Catch: java.lang.Throwable -> L33
            if (r7 == 0) goto L4b
        L48:
            r7.disconnect()
        L4b:
            int r7 = r0.length()
            if (r7 != 0) goto L5b
            com.adjust.sdk.ILogger r6 = r6.logger
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r8 = "Empty response string buffer"
            r6.error(r8, r7)
            return r2
        L5b:
            int r7 = r2.intValue()
            com.adjust.sdk.ILogger r3 = r6.logger
            r4 = 429(0x1ad, float:6.01E-43)
            if (r7 != r4) goto L6d
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r7 = "Too frequent requests to the endpoint (429)"
            r3.error(r7, r6)
            return r2
        L6d:
            java.lang.String r7 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r7}
            java.lang.String r1 = "Response string: %s"
            r3.debug(r1, r0)
            r6.parseResponse(r8, r7)
            org.json.JSONObject r7 = r8.controlParams
            if (r7 == 0) goto L8c
            android.content.Context r7 = r6.context
            com.adjust.sdk.SharedPreferencesManager r7 = com.adjust.sdk.SharedPreferencesManager.getDefaultInstance(r7)
            org.json.JSONObject r0 = r8.controlParams
            r7.saveControlParams(r0)
        L8c:
            java.lang.String r7 = r8.message
            if (r7 != 0) goto L91
            goto Lac
        L91:
            int r8 = r2.intValue()
            com.adjust.sdk.ILogger r6 = r6.logger
            java.lang.String r0 = "Response message: %s"
            r1 = 200(0xc8, float:2.8E-43)
            if (r8 != r1) goto La5
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r6.info(r0, r7)
            goto Lac
        La5:
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r6.error(r0, r7)
        Lac:
            return r2
        Lad:
            if (r7 == 0) goto Lb2
            r7.disconnect()
        Lb2:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.network.ActivityPackageSender.readConnectionResponse(javax.net.ssl.HttpsURLConnection, com.adjust.sdk.ResponseData):java.lang.Integer");
    }

    @Override
    public void sendActivityPackage(final ActivityPackage activityPackage, final Map<String, String> map, final IActivityPackageSender.ResponseDataCallbackSubscriber responseDataCallbackSubscriber) {
        this.executor.submit(new Runnable() {
            @Override
            public final void run() {
                responseDataCallbackSubscriber.onResponseDataCallback(ActivityPackageSender.this.sendActivityPackageSync(activityPackage, map));
            }
        });
    }

    @Override
    public ResponseData sendActivityPackageSync(ActivityPackage activityPackage, Map<String, String> map) {
        ResponseData buildResponseData;
        do {
            Map<String, String> updateSendingParameters = updateSendingParameters(map);
            buildResponseData = ResponseData.buildResponseData(activityPackage, updateSendingParameters, signParameters(activityPackage, updateSendingParameters));
            tryToGetResponse(buildResponseData);
        } while (shouldRetryToSendWithUrlStrategy(buildResponseData));
        return buildResponseData;
    }
}
