package ru.mrlargha.commonui.utils.ui;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.net.HttpHeaders;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.mrlargha.commonui.utils.TokenManagerKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\tJE\u0010\u0013\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\u001bJA\u0010\u001c\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001eJC\u0010\u001f\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u001a2\u0006\u0010$\u001a\u00020\u001aH\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "", "targetActivity", "Landroid/content/Context;", "backendID", "", "<init>", "(Landroid/content/Context;I)V", "Landroid/app/Activity;", "(Landroid/app/Activity;I)V", "onError", "Lkotlin/Function0;", "", "handler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "create", ExifInterface.GPS_DIRECTION_TRUE, NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "useDebug", "", "baseUrl", "", "(Ljava/lang/Class;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "createExplicitSession", "environmentServerId", "(Ljava/lang/Class;ZLjava/lang/String;Ljava/lang/Integer;)Ljava/lang/Object;", "createService", "client", "Lokhttp3/OkHttpClient;", "(Ljava/lang/Class;Lokhttp3/OkHttpClient;ZLjava/lang/String;I)Ljava/lang/Object;", "normalizeBaseUrl", "raw", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaRetrofit {
    @Deprecated
    public static final long CALL_TIMEOUT_SECONDS = 80;
    @Deprecated
    public static final long CONNECT_TIMEOUT_SECONDS = 10;
    @Deprecated
    public static final int MAX_REQUESTS_PER_HOST = 32;
    @Deprecated
    public static final long READ_TIMEOUT_SECONDS = 30;
    @Deprecated
    public static final String SERVER_PORT_HEADER = "X-Server-Port";
    @Deprecated
    public static final long WRITE_TIMEOUT_SECONDS = 15;
    @Deprecated
    public static Context appContext;
    private final CoroutineExceptionHandler handler;
    private Function0<Unit> onError;
    private final CoroutineScope scope;
    private static final Companion Companion = new Companion(null);
    private static final Lazy<OkHttpClient> httpClient$delegate = LazyKt.lazy(new Function0() {
        @Override
        public final Object invoke() {
            OkHttpClient buildHttpClient;
            buildHttpClient = ArizonaRetrofit.Companion.buildHttpClient(true);
            return buildHttpClient;
        }
    });
    private static final Lazy<OkHttpClient> explicitHttpClient$delegate = LazyKt.lazy(new Function0() {
        @Override
        public final Object invoke() {
            OkHttpClient buildHttpClient;
            buildHttpClient = ArizonaRetrofit.Companion.buildHttpClient(false);
            return buildHttpClient;
        }
    });

    public ArizonaRetrofit(Context targetActivity, int i) {
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Companion companion = Companion;
        Context applicationContext = targetActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.setAppContext(applicationContext);
        this.onError = new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        ArizonaRetrofit$special$$inlined$CoroutineExceptionHandler$1 arizonaRetrofit$special$$inlined$CoroutineExceptionHandler$1 = new ArizonaRetrofit$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, targetActivity, i, this);
        this.handler = arizonaRetrofit$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob((Job) null)).plus(arizonaRetrofit$special$$inlined$CoroutineExceptionHandler$1));
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001f"}, d2 = {"Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit$Companion;", "", "<init>", "()V", "CONNECT_TIMEOUT_SECONDS", "", "READ_TIMEOUT_SECONDS", "WRITE_TIMEOUT_SECONDS", "CALL_TIMEOUT_SECONDS", "MAX_REQUESTS_PER_HOST", "", "SERVER_PORT_HEADER", "", "appContext", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "setAppContext", "(Landroid/content/Context;)V", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "explicitHttpClient", "getExplicitHttpClient", "explicitHttpClient$delegate", "buildHttpClient", "includeDefaultRequestEnrichment", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context getAppContext() {
            Context context = ArizonaRetrofit.appContext;
            if (context != null) {
                return context;
            }
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            return null;
        }

        public final void setAppContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            ArizonaRetrofit.appContext = context;
        }

        public final OkHttpClient getHttpClient() {
            return (OkHttpClient) ArizonaRetrofit.httpClient$delegate.getValue();
        }

        public final OkHttpClient getExplicitHttpClient() {
            return (OkHttpClient) ArizonaRetrofit.explicitHttpClient$delegate.getValue();
        }

        public final OkHttpClient buildHttpClient(boolean z) {
            HttpLoggingInterceptor.Level level;
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
            httpLoggingInterceptor.redactHeader(HttpHeaders.AUTHORIZATION);
            if (ru.mrlargha.commonui.utils.UtilsKt.isDebug()) {
                level = HttpLoggingInterceptor.Level.BODY;
            } else {
                level = HttpLoggingInterceptor.Level.HEADERS;
            }
            httpLoggingInterceptor.level(level);
            Dispatcher dispatcher = new Dispatcher();
            dispatcher.setMaxRequestsPerHost(32);
            OkHttpClient.Builder callTimeout = new OkHttpClient.Builder().dispatcher(dispatcher).connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).callTimeout(80L, TimeUnit.SECONDS);
            if (z) {
                callTimeout.addInterceptor(new Interceptor() {
                    @Override
                    public final Response intercept(Interceptor.Chain chain) {
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        return chain.proceed(chain.request().newBuilder().addHeader(HttpHeaders.AUTHORIZATION, TokenManagerKt.getToken()).addHeader(HttpHeaders.USER_AGENT, "Arizona Mobile: " + ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()).build());
                    }
                });
            }
            callTimeout.addInterceptor(new Interceptor() {
                @Override
                public final Response intercept(Interceptor.Chain chain) {
                    Integer num;
                    Request build;
                    ArizonaRetrofit.Companion companion;
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    if (ru.mrlargha.commonui.utils.UtilsKt.isDebug()) {
                        companion = ArizonaRetrofit.Companion;
                        num = ru.mrlargha.commonui.utils.UtilsKt.getGameServerPort(companion.getAppContext());
                    } else {
                        num = null;
                    }
                    if (num == null) {
                        build = chain.request();
                    } else {
                        build = chain.request().newBuilder().header(ArizonaRetrofit.SERVER_PORT_HEADER, String.valueOf(num.intValue())).build();
                    }
                    return chain.proceed(build);
                }
            });
            callTimeout.addInterceptor(httpLoggingInterceptor);
            if (z) {
                callTimeout.addInterceptor(new DefaultQueryInterceptor());
            }
            return callTimeout.build();
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArizonaRetrofit(android.app.Activity r2, int r3) {
        /*
            r1 = this;
            java.lang.String r0 = "targetActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.ui.ArizonaRetrofit.<init>(android.app.Activity, int):void");
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public static Object create$default(ArizonaRetrofit arizonaRetrofit, Class cls, boolean z, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            function0 = new Function0() {
                @Override
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        return arizonaRetrofit.create(cls, z, str, function0);
    }

    public final <T> T create(Class<T> service, boolean z, String str, Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.onError = onError;
        return (T) createService(service, Companion.getHttpClient(), z, str, TokenManagerKt.getServerId());
    }

    public static Object createExplicitSession$default(ArizonaRetrofit arizonaRetrofit, Class cls, boolean z, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        return arizonaRetrofit.createExplicitSession(cls, z, str, num);
    }

    public final <T> T createExplicitSession(Class<T> service, boolean z, String str, Integer num) {
        Intrinsics.checkNotNullParameter(service, "service");
        return (T) createService(service, Companion.getExplicitHttpClient(), z, str, num != null ? num.intValue() : TokenManagerKt.getServerId());
    }

    private final <T> T createService(Class<T> cls, OkHttpClient okHttpClient, boolean z, String str, int i) {
        String normalizeBaseUrl;
        if (ru.mrlargha.commonui.utils.UtilsKt.isDebug() && z && i == 0) {
            normalizeBaseUrl = "https://dev-api.arizona.games/";
        } else {
            normalizeBaseUrl = normalizeBaseUrl(FirebaseConfigHelper.INSTANCE.getServerApiUrl());
            if (normalizeBaseUrl == null) {
                normalizeBaseUrl = "https://server-api.arizona.games/";
            }
        }
        Retrofit.Builder builder = new Retrofit.Builder();
        if (str == null) {
            str = normalizeBaseUrl;
        }
        return (T) builder.baseUrl(str).client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build().create(cls);
    }

    private final String normalizeBaseUrl(String str) {
        String obj = StringsKt.trim((CharSequence) str).toString();
        if ((StringsKt.startsWith$default(obj, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(obj, "https://", false, 2, (Object) null)) && StringsKt.endsWith$default(obj, "/", false, 2, (Object) null)) {
            return obj;
        }
        return null;
    }
}
