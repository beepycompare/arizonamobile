package com.miami.game.core.connection.resolver;

import android.content.SharedPreferences;
import android.util.Log;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.net.HttpHeaders;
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
import kotlinx.coroutines.Dispatchers;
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
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\u0005J\u000e\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0011J\f\u00101\u001a\u00020\u0013*\u00020\u0013H\u0002J\u0010\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00100\u001a\u00020\u0011J\f\u00103\u001a\u00020\u0005*\u00020\u0013H\u0002J\u0010\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0013H\u0002J\u001a\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001107H\u0086@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00108J\u000e\u0010:\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00108J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\b\u0010<\u001a\u00020*H\u0002J\u0016\u0010=\u001a\u00020*2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\"H\u0002J\u001a\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001107H\u0086@¢\u0006\u0002\u00108J\u0018\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110A2\b\b\u0002\u0010B\u001a\u00020\u0005H\u0002J\u0010\u0010C\u001a\u00020\u00112\b\b\u0002\u0010B\u001a\u00020\u0005J\u0006\u0010D\u001a\u00020EJ\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110A2\b\b\u0002\u0010B\u001a\u00020\u0005J\u0006\u0010G\u001a\u00020\u0011J\u0006\u0010H\u001a\u00020\u0011J\u0006\u0010I\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00110\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\"0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/miami/game/core/connection/resolver/FirebaseConfigHelper;", "", "<init>", "()V", "isDebug", "", "isArizona", "isBrazil", "sharedPref", "Landroid/content/SharedPreferences;", "remoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "remoteConfig$delegate", "Lkotlin/Lazy;", "getRawLink", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lcom/miami/game/core/connection/resolver/FirebaseConfigLinks;", "linkCache", "Ljava/util/concurrent/ConcurrentHashMap;", "hostRegex", "Lkotlin/text/Regex;", "remoteConfigReadyMutex", "Lkotlinx/coroutines/sync/Mutex;", "remoteConfigFetchTaskLock", "remoteConfigFetchTask", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "remoteConfigReady", "remoteConfigListenerRegistered", "_remoteConfigUpdates", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "remoteConfigUpdates", "Lkotlinx/coroutines/flow/SharedFlow;", "getRemoteConfigUpdates", "()Lkotlinx/coroutines/flow/SharedFlow;", "httpClient", "Lokhttp3/OkHttpClient;", "setDebug", "", "debug", "arizona", "sharedPreferences", "brazil", "isServiceAvailable", ImagesContract.URL, "toReserve", "extractHost", "hasReserve", "fetchLink", "primary", "bootstrap", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitRemoteConfigReady", "fetchAndActivateWithRetry", "currentOrStartRemoteConfigFetch", "registerRemoteConfigUpdates", "publishRemoteConfigUpdate", "updatedKeys", "fetchAll", "getResourceUrls", "", "useDebug", "getProjectResourceUrl", "getLauncherResourceGeneration", "", "getProjectResourceUrls", "getServerApiUrl", "getHudPingUrl", "getChannelsState", "connection-resolver"}, k = 1, mv = {2, 4, 0}, xi = 48)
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
    private static final ConcurrentHashMap<FirebaseConfigLinks, String> linkCache = new ConcurrentHashMap<>();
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

    private final String getRawLink(FirebaseConfigLinks firebaseConfigLinks) {
        String string = getRemoteConfig().getString(firebaseConfigLinks.getKey());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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
        Object m9975constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(INSTANCE.toReserve(firebaseConfigLinks));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9982isSuccessimpl(m9975constructorimpl);
    }

    public final String fetchLink(FirebaseConfigLinks firebaseConfigLinks) {
        Object m9975constructorimpl;
        String rawLink = getRawLink(firebaseConfigLinks);
        if (isServiceAvailable(rawLink)) {
            return rawLink;
        }
        try {
            Result.Companion companion = Result.Companion;
            FirebaseConfigHelper firebaseConfigHelper = this;
            m9975constructorimpl = Result.m9975constructorimpl(getRawLink(toReserve(firebaseConfigLinks)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9981isFailureimpl(m9975constructorimpl)) {
            m9975constructorimpl = null;
        }
        String str = (String) m9975constructorimpl;
        if (str != null && isServiceAvailable(str)) {
            Log.w("FirebaseSrvHandler", "fetchLink: primary=" + firebaseConfigLinks.getKey() + " down, fall back to reserve");
            return str;
        }
        Log.w("FirebaseSrvHandler", "fetchLink: primary=" + firebaseConfigLinks.getKey() + " and reserve both unavailable, keep primary");
        return rawLink;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bootstrap(kotlin.coroutines.Continuation<? super java.util.Map<com.miami.game.core.connection.resolver.FirebaseConfigLinks, java.lang.String>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1 r0 = (com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1 r0 = new com.miami.game.core.connection.resolver.FirebaseConfigHelper$bootstrap$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.awaitRemoteConfigReady(r0)
            if (r6 != r1) goto L45
            goto L4d
        L45:
            r0.label = r3
            java.lang.Object r5 = r5.fetchAll(r0)
            if (r5 != r1) goto L4e
        L4d:
            return r1
        L4e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper.bootstrap(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object awaitRemoteConfigReady(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FirebaseConfigHelper$awaitRemoteConfigReady$2(null), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAndActivateWithRetry(kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.connection.resolver.FirebaseConfigHelper.fetchAndActivateWithRetry(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Task<Void> currentOrStartRemoteConfigFetch() {
        final Task<Void> task;
        synchronized (remoteConfigFetchTaskLock) {
            task = remoteConfigFetchTask;
            if (task == null) {
                task = INSTANCE.getRemoteConfig().fetch(0L);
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
        Object m9975constructorimpl;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        String str = linkCache.get(linkType);
        if (str == null) {
            str = INSTANCE.getRawLink(linkType);
        }
        FirebaseConfigHelper firebaseConfigHelper = INSTANCE;
        String rawLink = firebaseConfigHelper.getRawLink(linkType);
        try {
            Result.Companion companion = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(firebaseConfigHelper.getRawLink(firebaseConfigHelper.toReserve(linkType)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9975constructorimpl = Result.m9975constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9981isFailureimpl(m9975constructorimpl)) {
            m9975constructorimpl = null;
        }
        String str2 = (String) m9975constructorimpl;
        if (!Intrinsics.areEqual(str, rawLink) && Intrinsics.areEqual(str, str2)) {
            return "1";
        }
        return "0";
    }
}
