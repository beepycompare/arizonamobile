package com.miami.game.core.connection.resolver;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.net.HttpHeaders;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J(\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\u0005J\u000e\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0013J\f\u00108\u001a\u00020\u0012*\u00020\u0012H\u0002J\u0010\u00109\u001a\u0004\u0018\u00010\u00132\u0006\u00107\u001a\u00020\u0013J\f\u0010:\u001a\u00020\u0005*\u00020\u0012H\u0002J\u0010\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u0012H\u0002J\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130>H\u0086@¢\u0006\u0002\u0010?J\u0006\u0010@\u001a\u00020\u0017J\u000e\u0010A\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010?J\u000e\u0010B\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010?J\b\u0010C\u001a\u00020DH\u0002J\u001e\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020D2\u0006\u0010G\u001a\u00020HH\u0082@¢\u0006\u0002\u0010IJ\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010F\u001a\u00020DH\u0002J\b\u0010K\u001a\u00020\u0017H\u0002J\u0016\u0010L\u001a\u00020\u00172\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00130*H\u0002J\u001a\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130>H\u0086@¢\u0006\u0002\u0010?J\u0018\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00130P2\b\b\u0002\u0010Q\u001a\u00020\u0005H\u0002J\u0010\u0010R\u001a\u00020\u00132\b\b\u0002\u0010Q\u001a\u00020\u0005J\u0006\u0010S\u001a\u00020DJ\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130P2\b\b\u0002\u0010Q\u001a\u00020\u0005J\u0006\u0010U\u001a\u00020\u0013J\u0006\u0010V\u001a\u00020\u0013J\u0006\u0010W\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0019\u001aB\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00050\u0005 \u001b* \u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130*0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130*0,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/miami/game/core/connection/resolver/FirebaseConfigHelper;", "", "<init>", "()V", "isDebug", "", "isArizona", "isBrazil", "sharedPref", "Landroid/content/SharedPreferences;", "remoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "remoteConfig$delegate", "Lkotlin/Lazy;", "rawLinks", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/miami/game/core/connection/resolver/FirebaseConfigLinks;", "", "getRawLink", "type", "forgetRawLinks", "", "linkCache", "unreachableLinks", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "scope", "Lkotlinx/coroutines/CoroutineScope;", "hostRegex", "Lkotlin/text/Regex;", "remoteConfigReadyMutex", "Lkotlinx/coroutines/sync/Mutex;", "remoteConfigFetchTaskLock", "remoteConfigFetchTask", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "remoteConfigReady", "remoteConfigListenerRegistered", "_remoteConfigUpdates", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "remoteConfigUpdates", "Lkotlinx/coroutines/flow/SharedFlow;", "getRemoteConfigUpdates", "()Lkotlinx/coroutines/flow/SharedFlow;", "httpClient", "Lokhttp3/OkHttpClient;", "setDebug", "debug", "arizona", "sharedPreferences", "brazil", "isServiceAvailable", ImagesContract.URL, "toReserve", "extractHost", "hasReserve", "fetchLink", "primary", "bootstrap", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAllHostsUnreachable", "refreshStaleAddresses", "awaitRemoteConfigReady", "startupIntervalSeconds", "", "fetchAndActivateWithRetry", "minimumIntervalSeconds", "attempts", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOrStartRemoteConfigFetch", "registerRemoteConfigUpdates", "publishRemoteConfigUpdate", "updatedKeys", "fetchAll", "getResourceUrls", "", "useDebug", "getProjectResourceUrl", "getLauncherResourceGeneration", "getProjectResourceUrls", "getServerApiUrl", "getHudPingUrl", "getChannelsState", "connection-resolver"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FirebaseConfigHelper {
    private static final MutableSharedFlow<Set<String>> _remoteConfigUpdates;
    private static final OkHttpClient httpClient;
    private static boolean isArizona;
    private static boolean isBrazil;
    private static boolean isDebug;
    private static volatile Task<Void> remoteConfigFetchTask;
    private static volatile boolean remoteConfigListenerRegistered;
    private static volatile boolean remoteConfigReady;
    private static final SharedFlow<Set<String>> remoteConfigUpdates;
    private static SharedPreferences sharedPref;
    public static final FirebaseConfigHelper INSTANCE = new FirebaseConfigHelper();
    private static final Lazy remoteConfig$delegate = LazyKt.lazy(new Function0() {
        @Override
        public final Object invoke() {
            FirebaseRemoteConfig firebaseRemoteConfig;
            firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
            return firebaseRemoteConfig;
        }
    });
    private static volatile ConcurrentHashMap<FirebaseConfigLinks, String> rawLinks = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<FirebaseConfigLinks, String> linkCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap.KeySetView<FirebaseConfigLinks, Boolean> unreachableLinks = ConcurrentHashMap.newKeySet();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final Regex hostRegex = new Regex("^[a-zA-Z][a-zA-Z0-9+.-]*://([^/:]+)");
    private static final Mutex remoteConfigReadyMutex = MutexKt.Mutex$default(false, 1, null);
    private static final Object remoteConfigFetchTaskLock = new Object();

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FirebaseConfigLinks.values().length];
            try {
                iArr[FirebaseConfigLinks.MAIN_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirebaseConfigLinks.SERVER_API.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirebaseConfigLinks.MAIN_SOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FirebaseConfigLinks.MAIN_HUD_PING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FirebaseConfigHelper() {
    }

    static {
        MutableSharedFlow<Set<String>> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 1, BufferOverflow.DROP_OLDEST);
        _remoteConfigUpdates = MutableSharedFlow;
        remoteConfigUpdates = FlowKt.asSharedFlow(MutableSharedFlow);
        httpClient = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).writeTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).protocols(CollectionsKt.listOf(Protocol.HTTP_1_1)).build();
    }

    public final FirebaseRemoteConfig getRemoteConfig() {
        Object value = remoteConfig$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FirebaseRemoteConfig) value;
    }

    public final String getRawLink(FirebaseConfigLinks firebaseConfigLinks) {
        ConcurrentHashMap<FirebaseConfigLinks, String> concurrentHashMap = rawLinks;
        String str = concurrentHashMap.get(firebaseConfigLinks);
        if (str == null) {
            String string = getRemoteConfig().getString(firebaseConfigLinks.getKey());
            Intrinsics.checkNotNull(string);
            if (!StringsKt.isBlank(string)) {
                concurrentHashMap.put(firebaseConfigLinks, string);
            }
            Intrinsics.checkNotNullExpressionValue(string, "also(...)");
            return string;
        }
        return str;
    }

    private final void forgetRawLinks() {
        rawLinks = new ConcurrentHashMap<>();
    }

    public final SharedFlow<Set<String>> getRemoteConfigUpdates() {
        return remoteConfigUpdates;
    }

    public static void setDebug$default(FirebaseConfigHelper firebaseConfigHelper, boolean z, boolean z2, SharedPreferences sharedPreferences, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        firebaseConfigHelper.setDebug(z, z2, sharedPreferences, z3);
    }

    public final void setDebug(boolean z, boolean z2, SharedPreferences sharedPreferences, boolean z3) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        isDebug = z;
        isArizona = z2;
        isBrazil = z3;
        sharedPref = sharedPreferences;
    }

    public final boolean isServiceAvailable(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String extractHost = extractHost(url);
        String str = extractHost;
        if (str == null || StringsKt.isBlank(str)) {
            Log.w("FirebaseSrvHandler", "isServiceAvailable: cannot extract host from url=" + url);
            return false;
        }
        try {
            try {
                Response execute = httpClient.newCall(new Request.Builder().url("https://" + extractHost + "/ping.json").header(HttpHeaders.USER_AGENT, "Arizona Mobile").get().build()).execute();
                Response response = execute;
                if (response.isSuccessful()) {
                    ResponseBody body = response.body();
                    String string = body != null ? body.string() : null;
                    String str2 = string;
                    if (str2 != null && str2.length() != 0) {
                        try {
                            String optString = new JSONObject(string).optString("hash");
                            boolean areEqual = Intrinsics.areEqual(optString, "5aa4731d5d84e09e2f7e7141e560104f");
                            if (areEqual) {
                                Log.d("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " OK");
                            } else {
                                Log.w("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " hash mismatch got=" + optString);
                            }
                            CloseableKt.closeFinally(execute, null);
                            return areEqual;
                        } catch (JSONException e) {
                            Log.w("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " bad json: " + e.getMessage());
                            CloseableKt.closeFinally(execute, null);
                            return false;
                        }
                    }
                    Log.w("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " empty body");
                } else {
                    Log.w("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " non-2xx code=" + response.code());
                }
                CloseableKt.closeFinally(execute, null);
                return false;
            } catch (Exception e2) {
                Log.w("FirebaseSrvHandler", "isServiceAvailable: " + extractHost + " " + e2.getClass().getSimpleName() + ": " + e2.getMessage());
                return false;
            }
        } catch (Exception e3) {
            Log.w("FirebaseSrvHandler", "isServiceAvailable: cannot build request for host=" + extractHost + ": " + e3.getMessage());
            return false;
        }
    }

    private final FirebaseConfigLinks toReserve(FirebaseConfigLinks firebaseConfigLinks) {
        int i = WhenMappings.$EnumSwitchMapping$0[firebaseConfigLinks.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return FirebaseConfigLinks.RESERVE_HUD_PING;
                    }
                    throw new IllegalArgumentException("There is no backup link for " + firebaseConfigLinks + " channel.");
                }
                return FirebaseConfigLinks.RESERVE_SOUND;
            }
            return FirebaseConfigLinks.RESERVE_SERVER_API;
        }
        return FirebaseConfigLinks.RESERVE_RESOURCE;
    }

    public final String extractHost(String url) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(url, "url");
        MatchResult find$default = Regex.find$default(hostRegex, url, 0, 2, null);
        if (find$default == null || (groupValues = find$default.getGroupValues()) == null) {
            return null;
        }
        return groupValues.get(1);
    }

    public final boolean hasReserve(FirebaseConfigLinks firebaseConfigLinks) {
        Object mNconstructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(INSTANCE.toReserve(firebaseConfigLinks));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
        }
        return Result.mNisSuccessimpl(mNconstructorimpl);
    }

    public final String fetchLink(FirebaseConfigLinks firebaseConfigLinks) {
        Object mNconstructorimpl;
        String rawLink = getRawLink(firebaseConfigLinks);
        unreachableLinks.remove(firebaseConfigLinks);
        if (isServiceAvailable(rawLink)) {
            return rawLink;
        }
        try {
            Result.Companion companion = Result.Companion;
            FirebaseConfigHelper firebaseConfigHelper = this;
            mNconstructorimpl = Result.mNconstructorimpl(getRawLink(toReserve(firebaseConfigLinks)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
        }
        if (Result.mNisFailureimpl(mNconstructorimpl)) {
            mNconstructorimpl = null;
        }
        String str = (String) mNconstructorimpl;
        if (str != null && isServiceAvailable(str)) {
            Log.w("FirebaseSrvHandler", "fetchLink: primary=" + firebaseConfigLinks.getKey() + " down, fall back to reserve");
            return str;
        }
        Log.w("FirebaseSrvHandler", "fetchLink: primary=" + firebaseConfigLinks.getKey() + " and reserve both unavailable, keep primary");
        unreachableLinks.add(firebaseConfigLinks);
        return rawLink;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bootstrap(kotlin.coroutines.Continuation<? super java.util.Map<com.miami.game.core.connection.resolver.FirebaseConfigLinks, java.lang.String>> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1
            if (r0 == 0) goto L14
            r0 = r8
            com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1 r0 = (com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1 r0 = new com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4f
            if (r2 == r6) goto L4b
            if (r2 == r5) goto L47
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.L$0
            java.util.Map r7 = (java.util.Map) r7
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            java.lang.Object r2 = r0.L$0
            java.util.Map r2 = (java.util.Map) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto La3
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L64
        L4b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L4f:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.label = r6
            java.lang.Object r8 = r7.awaitRemoteConfigReady(r0)
            if (r8 != r1) goto L5b
            goto Lb9
        L5b:
            r0.label = r5
            java.lang.Object r8 = r7.fetchAll(r0)
            if (r8 != r1) goto L64
            goto Lb9
        L64:
            r2 = r8
            java.util.Map r2 = (java.util.Map) r2
            java.util.concurrent.ConcurrentHashMap$KeySetView<com.miami.game.core.connection.resolver.FirebaseConfigLinks, java.lang.Boolean> r8 = com.miami.game.core.connection.resolver.FirebaseConfigHelper.unreachableLinks
            java.lang.String r5 = "unreachableLinks"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r5)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r5 = r8 instanceof java.util.Collection
            if (r5 == 0) goto L7e
            r5 = r8
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L7e
            return r2
        L7e:
            java.util.Iterator r8 = r8.iterator()
        L82:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto Lbb
            java.lang.Object r5 = r8.next()
            com.miami.game.core.connection.resolver.FirebaseConfigLinks r5 = (com.miami.game.core.connection.resolver.FirebaseConfigLinks) r5
            java.util.Set r6 = com.miami.game.core.connection.resolver.FirebaseServerHandlerKt.access$getVITAL_LINKS$p()
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L82
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r8 = r7.refreshStaleAddresses(r0)
            if (r8 != r1) goto La3
            goto Lb9
        La3:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lbb
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = r7.fetchAll(r0)
            if (r7 != r1) goto Lba
        Lb9:
            return r1
        Lba:
            return r7
        Lbb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper.bootstrap(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onAllHostsUnreachable() {
        BuildersKt.launch$default(scope, null, null, new FirebaseConfigHelper$onAllHostsUnreachable$1(null), 3, null);
    }

    public final Object refreshStaleAddresses(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FirebaseConfigHelper$refreshStaleAddresses$2(null), continuation);
    }

    public final Object awaitRemoteConfigReady(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FirebaseConfigHelper$awaitRemoteConfigReady$2(null), continuation);
    }

    public final long startupIntervalSeconds() {
        long j;
        try {
            Context applicationContext = FirebaseApp.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            j = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).lastUpdateTime;
        } catch (Throwable th) {
            Log.w("FirebaseSrvHandler", "startupIntervalSeconds: app update time is unknown: " + th.getMessage());
            j = 0;
        }
        long fetchTimeMillis = getRemoteConfig().getInfo().getFetchTimeMillis();
        long startupIntervalSeconds = RemoteConfigFetchPolicy.INSTANCE.startupIntervalSeconds(fetchTimeMillis, j, System.currentTimeMillis());
        Log.d("FirebaseSrvHandler", "startupIntervalSeconds: " + startupIntervalSeconds + ", lastFetchMillis=" + fetchTimeMillis);
        return startupIntervalSeconds;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAndActivateWithRetry(long r12, int r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper.fetchAndActivateWithRetry(long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void fetchAndActivateWithRetry$lambda$0$0(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.forgetRawLinks();
    }

    private final Task<Void> currentOrStartRemoteConfigFetch(long j) {
        final Task<Void> task;
        synchronized (remoteConfigFetchTaskLock) {
            task = remoteConfigFetchTask;
            if (task == null) {
                task = INSTANCE.getRemoteConfig().fetch(j);
                remoteConfigFetchTask = task;
                task.addOnCompleteListener(new OnCompleteListener() {
                    @Override
                    public final void onComplete(Task task2) {
                        FirebaseConfigHelper.currentOrStartRemoteConfigFetch$lambda$0$0$0(Task.this, task2);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(task, "also(...)");
            }
        }
        return task;
    }

    public static final void currentOrStartRemoteConfigFetch$lambda$0$0$0(Task task, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        synchronized (remoteConfigFetchTaskLock) {
            if (remoteConfigFetchTask == task) {
                remoteConfigFetchTask = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void registerRemoteConfigUpdates() {
        if (remoteConfigListenerRegistered) {
            return;
        }
        try {
            getRemoteConfig().addOnConfigUpdateListener(new FirebaseConfigHelper$registerRemoteConfigUpdates$1());
            remoteConfigListenerRegistered = true;
        } catch (Throwable th) {
            remoteConfigListenerRegistered = false;
            Log.w("FirebaseSrvHandler", "remoteConfigUpdate: listener registration failed: " + th.getMessage());
        }
    }

    public final void publishRemoteConfigUpdate(Set<String> set) {
        forgetRawLinks();
        Log.d("FirebaseSrvHandler", "remoteConfigUpdate: activated keys=" + set);
        _remoteConfigUpdates.tryEmit(set);
    }

    public final Object fetchAll(Continuation<? super Map<FirebaseConfigLinks, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FirebaseConfigHelper$fetchAll$2(null), continuation);
    }

    static List getResourceUrls$default(FirebaseConfigHelper firebaseConfigHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return firebaseConfigHelper.getResourceUrls(z);
    }

    private final List<String> getResourceUrls(boolean z) {
        SharedPreferences sharedPreferences = sharedPref;
        int i = sharedPreferences != null ? sharedPreferences.getInt("server_id", 1) : 1;
        if (isDebug && z && isArizona && i == 0) {
            return CollectionsKt.listOf("https://staging-cdn.azresources.cloud/");
        }
        String[] strArr = {linkCache.get(FirebaseConfigLinks.MAIN_RESOURCE), getRawLink(FirebaseConfigLinks.MAIN_RESOURCE), getRawLink(FirebaseConfigLinks.RESERVE_RESOURCE)};
        ArrayList arrayList = new ArrayList();
        for (Object obj : CollectionsKt.listOfNotNull((Object[]) strArr)) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList);
    }

    public static String getProjectResourceUrl$default(FirebaseConfigHelper firebaseConfigHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return firebaseConfigHelper.getProjectResourceUrl(z);
    }

    public final String getProjectResourceUrl(boolean z) {
        String str = (String) CollectionsKt.firstOrNull((List<? extends Object>) getProjectResourceUrls(z));
        return str == null ? "" : str;
    }

    public final long getLauncherResourceGeneration() {
        String str;
        if (isArizona) {
            str = isBrazil ? "launcher_resource_generation_brazil" : "launcher_resource_generation_arizona";
        } else {
            str = "launcher_resource_generation_rodina";
        }
        try {
            String string = getRemoteConfig().getString(str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) string).toString());
            if (longOrNull != null) {
                if (longOrNull.longValue() < 0) {
                    longOrNull = null;
                }
                if (longOrNull != null) {
                    return longOrNull.longValue();
                }
            }
            return 0L;
        } catch (Throwable th) {
            Log.w("FirebaseSrvHandler", "getLauncherResourceGeneration: " + th.getMessage());
            return 0L;
        }
    }

    public static List getProjectResourceUrls$default(FirebaseConfigHelper firebaseConfigHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return firebaseConfigHelper.getProjectResourceUrls(z);
    }

    public final List<String> getProjectResourceUrls(boolean z) {
        String str;
        if (isArizona) {
            str = isBrazil ? "projects/brazil-rp/" : "projects/arizona-rp/";
        } else {
            str = "projects/rodina-rp/";
        }
        List<String> resourceUrls = getResourceUrls(z);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(resourceUrls, 10));
        Iterator<T> it = resourceUrls.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trimEnd((String) it.next(), '/') + "/" + str);
        }
        return arrayList;
    }

    public final String getServerApiUrl() {
        String str = linkCache.get(FirebaseConfigLinks.SERVER_API);
        return str == null ? getRawLink(FirebaseConfigLinks.SERVER_API) : str;
    }

    public final String getHudPingUrl() {
        String str = linkCache.get(FirebaseConfigLinks.MAIN_HUD_PING);
        return str == null ? getRawLink(FirebaseConfigLinks.MAIN_HUD_PING) : str;
    }

    public final String getChannelsState() {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new FirebaseConfigLinks[]{FirebaseConfigLinks.MAIN_RESOURCE, FirebaseConfigLinks.MAIN_SOUND, FirebaseConfigLinks.SERVER_API}), StringUtils.COMMA, null, null, 0, null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return FirebaseConfigHelper.getChannelsState$lambda$0((FirebaseConfigLinks) obj);
            }
        }, 30, null);
    }

    static final CharSequence getChannelsState$lambda$0(FirebaseConfigLinks linkType) {
        Object mNconstructorimpl;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        String str = linkCache.get(linkType);
        if (str == null) {
            str = INSTANCE.getRawLink(linkType);
        }
        FirebaseConfigHelper firebaseConfigHelper = INSTANCE;
        String rawLink = firebaseConfigHelper.getRawLink(linkType);
        try {
            Result.Companion companion = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(firebaseConfigHelper.getRawLink(firebaseConfigHelper.toReserve(linkType)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            mNconstructorimpl = Result.mNconstructorimpl(ResultKt.createFailure(th));
        }
        if (Result.mNisFailureimpl(mNconstructorimpl)) {
            mNconstructorimpl = null;
        }
        String str2 = (String) mNconstructorimpl;
        if (!Intrinsics.areEqual(str, rawLink) && Intrinsics.areEqual(str, str2)) {
            return "1";
        }
        return "0";
    }
}
