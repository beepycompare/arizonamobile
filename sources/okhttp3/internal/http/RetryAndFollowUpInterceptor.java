package okhttp3.internal.http;

import androidx.core.app.NotificationCompat;
import coil3.network.internal.UtilsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ConnectionShutdownException;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor;", "Lokhttp3/Interceptor;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "recover", "", "e", "Ljava/io/IOException;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/internal/connection/RealCall;", "userRequest", "Lokhttp3/Request;", "requestIsOneShot", "isRecoverable", "requestSendStarted", "followUpRequest", "userResponse", "exchange", "Lokhttp3/internal/connection/Exchange;", "buildRedirectRequest", FirebaseAnalytics.Param.METHOD, "", "retryAfter", "", "defaultDelay", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_FOLLOW_UPS = 20;
    private final OkHttpClient client;

    public RetryAndFollowUpInterceptor(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r13) throws java.io.IOException {
        /*
            r12 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            okhttp3.internal.http.RealInterceptorChain r13 = (okhttp3.internal.http.RealInterceptorChain) r13
            okhttp3.Request r0 = r13.getRequest$okhttp()
            okhttp3.internal.connection.RealCall r1 = r13.getCall$okhttp()
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            r3 = 0
            r4 = 0
            r5 = 1
            r8 = r3
            r7 = r4
        L18:
            r6 = r5
        L19:
            r1.enterNetworkInterceptorExchange(r0, r6, r13)
            boolean r6 = r1.isCanceled()     // Catch: java.lang.Throwable -> Lec
            if (r6 != 0) goto Le4
            okhttp3.Response r6 = r13.proceed(r0)     // Catch: java.io.IOException -> Lc0 java.lang.Throwable -> Lec
            okhttp3.Response$Builder r6 = r6.newBuilder()     // Catch: java.lang.Throwable -> Lec
            okhttp3.Response$Builder r0 = r6.request(r0)     // Catch: java.lang.Throwable -> Lec
            if (r7 == 0) goto L35
            okhttp3.Response r6 = okhttp3.internal.UnreadableResponseBodyKt.stripBody(r7)     // Catch: java.lang.Throwable -> Lec
            goto L36
        L35:
            r6 = r4
        L36:
            okhttp3.Response$Builder r0 = r0.priorResponse(r6)     // Catch: java.lang.Throwable -> Lec
            okhttp3.Response r7 = r0.build()     // Catch: java.lang.Throwable -> Lec
            okhttp3.internal.connection.Exchange r0 = r1.getInterceptorScopedExchange$okhttp()     // Catch: java.lang.Throwable -> Lec
            okhttp3.Request r6 = r12.followUpRequest(r7, r0)     // Catch: java.lang.Throwable -> Lec
            if (r6 != 0) goto L64
            if (r0 == 0) goto L53
            boolean r12 = r0.isDuplex$okhttp()     // Catch: java.lang.Throwable -> Lec
            if (r12 == 0) goto L53
            r1.timeoutEarlyExit()     // Catch: java.lang.Throwable -> Lec
        L53:
            okhttp3.EventListener r12 = r1.getEventListener$okhttp()     // Catch: java.lang.Throwable -> L61
            r13 = r1
            okhttp3.Call r13 = (okhttp3.Call) r13     // Catch: java.lang.Throwable -> L61
            r12.followUpDecision(r13, r7, r4)     // Catch: java.lang.Throwable -> L61
            r1.exitNetworkInterceptorExchange$okhttp(r3)
            return r7
        L61:
            r12 = move-exception
            goto Lee
        L64:
            okhttp3.RequestBody r0 = r6.body()     // Catch: java.lang.Throwable -> Lec
            if (r0 == 0) goto L7e
            boolean r0 = r0.isOneShot()     // Catch: java.lang.Throwable -> Lec
            if (r0 == 0) goto L7e
            okhttp3.EventListener r12 = r1.getEventListener$okhttp()     // Catch: java.lang.Throwable -> L61
            r13 = r1
            okhttp3.Call r13 = (okhttp3.Call) r13     // Catch: java.lang.Throwable -> L61
            r12.followUpDecision(r13, r7, r4)     // Catch: java.lang.Throwable -> L61
            r1.exitNetworkInterceptorExchange$okhttp(r3)
            return r7
        L7e:
            okhttp3.ResponseBody r0 = r7.body()     // Catch: java.lang.Throwable -> Lec
            java.io.Closeable r0 = (java.io.Closeable) r0     // Catch: java.lang.Throwable -> Lec
            okhttp3.internal._UtilCommonKt.closeQuietly(r0)     // Catch: java.lang.Throwable -> Lec
            int r8 = r8 + 1
            r0 = 20
            if (r8 > r0) goto L9d
            okhttp3.EventListener r0 = r1.getEventListener$okhttp()     // Catch: java.lang.Throwable -> Lec
            r9 = r1
            okhttp3.Call r9 = (okhttp3.Call) r9     // Catch: java.lang.Throwable -> Lec
            r0.followUpDecision(r9, r7, r6)     // Catch: java.lang.Throwable -> Lec
            r1.exitNetworkInterceptorExchange$okhttp(r5)
            r0 = r6
            goto L18
        L9d:
            okhttp3.EventListener r12 = r1.getEventListener$okhttp()     // Catch: java.lang.Throwable -> Lec
            r13 = r1
            okhttp3.Call r13 = (okhttp3.Call) r13     // Catch: java.lang.Throwable -> Lec
            r12.followUpDecision(r13, r7, r4)     // Catch: java.lang.Throwable -> Lec
            java.net.ProtocolException r12 = new java.net.ProtocolException     // Catch: java.lang.Throwable -> Lec
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lec
            r13.<init>()     // Catch: java.lang.Throwable -> Lec
            java.lang.String r0 = "Too many follow-up requests: "
            java.lang.StringBuilder r13 = r13.append(r0)     // Catch: java.lang.Throwable -> Lec
            java.lang.StringBuilder r13 = r13.append(r8)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> Lec
            r12.<init>(r13)     // Catch: java.lang.Throwable -> Lec
            throw r12     // Catch: java.lang.Throwable -> Lec
        Lc0:
            r6 = move-exception
            boolean r9 = r12.recover(r6, r1, r0)     // Catch: java.lang.Throwable -> Lec
            okhttp3.EventListener r10 = r1.getEventListener$okhttp()     // Catch: java.lang.Throwable -> Lec
            r11 = r1
            okhttp3.Call r11 = (okhttp3.Call) r11     // Catch: java.lang.Throwable -> Lec
            r10.retryDecision(r11, r6, r9)     // Catch: java.lang.Throwable -> Lec
            if (r9 == 0) goto Ldd
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> Lec
            java.util.List r2 = kotlin.collections.CollectionsKt.plus(r2, r6)     // Catch: java.lang.Throwable -> Lec
            r1.exitNetworkInterceptorExchange$okhttp(r5)
            r6 = r3
            goto L19
        Ldd:
            java.lang.Exception r6 = (java.lang.Exception) r6     // Catch: java.lang.Throwable -> Lec
            java.lang.Throwable r12 = okhttp3.internal._UtilCommonKt.withSuppressed(r6, r2)     // Catch: java.lang.Throwable -> Lec
            throw r12     // Catch: java.lang.Throwable -> Lec
        Le4:
            java.io.IOException r12 = new java.io.IOException     // Catch: java.lang.Throwable -> Lec
            java.lang.String r13 = "Canceled"
            r12.<init>(r13)     // Catch: java.lang.Throwable -> Lec
            throw r12     // Catch: java.lang.Throwable -> Lec
        Lec:
            r12 = move-exception
            r3 = r5
        Lee:
            r1.exitNetworkInterceptorExchange$okhttp(r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.RetryAndFollowUpInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    private final boolean recover(IOException iOException, RealCall realCall, Request request) {
        boolean z = iOException instanceof ConnectionShutdownException;
        boolean z2 = !z;
        if (this.client.retryOnConnectionFailure()) {
            return (z || !requestIsOneShot(iOException, request)) && isRecoverable(iOException, z2) && realCall.retryAfterFailure();
        }
        return false;
    }

    private final boolean requestIsOneShot(IOException iOException, Request request) {
        RequestBody body = request.body();
        return (body != null && body.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    private final boolean isRecoverable(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final Request followUpRequest(Response response, Exchange exchange) throws IOException {
        RealConnection connection$okhttp;
        Route route = (exchange == null || (connection$okhttp = exchange.getConnection$okhttp()) == null) ? null : connection$okhttp.route();
        int code = response.code();
        String method = response.request().method();
        if (code != 307 && code != 308) {
            if (code != 401) {
                if (code == 421) {
                    RequestBody body = response.request().body();
                    if ((body == null || !body.isOneShot()) && exchange != null && exchange.isCoalescedConnection$okhttp()) {
                        exchange.getConnection$okhttp().noCoalescedConnections$okhttp();
                        return response.request();
                    }
                    return null;
                } else if (code == 503) {
                    Response priorResponse = response.priorResponse();
                    if ((priorResponse == null || priorResponse.code() != 503) && retryAfter(response, Integer.MAX_VALUE) == 0) {
                        return response.request();
                    }
                    return null;
                } else if (code == 407) {
                    Intrinsics.checkNotNull(route);
                    if (route.proxy().type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    return this.client.proxyAuthenticator().authenticate(route, response);
                } else if (code == 408) {
                    if (this.client.retryOnConnectionFailure()) {
                        RequestBody body2 = response.request().body();
                        if (body2 == null || !body2.isOneShot()) {
                            Response priorResponse2 = response.priorResponse();
                            if ((priorResponse2 == null || priorResponse2.code() != 408) && retryAfter(response, 0) <= 0) {
                                return response.request();
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                } else {
                    switch (code) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                }
            } else {
                return this.client.authenticator().authenticate(route, response);
            }
        }
        return buildRedirectRequest(response, method);
    }

    private final Request buildRedirectRequest(Response response, String str) {
        String header$default;
        HttpUrl resolve;
        if (!this.client.followRedirects() || (header$default = Response.header$default(response, "Location", null, 2, null)) == null || (resolve = response.request().url().resolve(header$default)) == null) {
            return null;
        }
        if (Intrinsics.areEqual(resolve.scheme(), response.request().url().scheme()) || this.client.followSslRedirects()) {
            Request.Builder newBuilder = response.request().newBuilder();
            if (HttpMethod.permitsRequestBody(str)) {
                int code = response.code();
                boolean z = HttpMethod.INSTANCE.redirectsWithBody(str) || code == 308 || code == 307;
                if (HttpMethod.INSTANCE.redirectsToGet(str) && code != 308 && code != 307) {
                    newBuilder.method(UtilsKt.HTTP_METHOD_GET, null);
                } else {
                    newBuilder.method(str, z ? response.request().body() : null);
                }
                if (!z) {
                    newBuilder.removeHeader(com.google.common.net.HttpHeaders.TRANSFER_ENCODING);
                    newBuilder.removeHeader(com.google.common.net.HttpHeaders.CONTENT_LENGTH);
                    newBuilder.removeHeader("Content-Type");
                }
            }
            if (!_UtilJvmKt.canReuseConnectionFor(response.request().url(), resolve)) {
                newBuilder.removeHeader(com.google.common.net.HttpHeaders.AUTHORIZATION);
            }
            return newBuilder.url(resolve).build();
        }
        return null;
    }

    private final int retryAfter(Response response, int i) {
        String header$default = Response.header$default(response, com.google.common.net.HttpHeaders.RETRY_AFTER, null, 2, null);
        if (header$default == null) {
            return i;
        }
        if (new Regex("\\d+").matches(header$default)) {
            Integer valueOf = Integer.valueOf(header$default);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            return valueOf.intValue();
        }
        return Integer.MAX_VALUE;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokhttp3/internal/http/RetryAndFollowUpInterceptor$Companion;", "", "<init>", "()V", "MAX_FOLLOW_UPS", "", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
