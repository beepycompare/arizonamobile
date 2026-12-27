package com.arizona.launcher;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.extractor.text.ttml.TtmlNode;
import coil3.SingletonImageLoader;
import coil3.memory.MemoryCache;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.LogLevel;
import com.arizona.game.diagnostics.ProcessRestartActivity;
import com.arizona.launcher.overlay.BuildInfoOverlay;
import com.arizona.launcher.util.DebugGameFilesAccess;
import com.arizona.launcher.util.FlavorUtilKt;
import com.arizona.launcher.util.ProjectLocale;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.remoteconfig.RemoteConfigKt;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.miami.game.core.connection.resolver.R;
import dagger.hilt.android.HiltAndroidApp;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.HiddenUiMemory;
import ru.mrlargha.commonui.utils.Picasso;
import timber.log.Timber;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0010Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizona/launcher/ArizonaApplication;", "Landroid/app/Application;", "<init>", "()V", "isUiInitialized", "", "attachBaseContext", "", TtmlNode.RUBY_BASE, "Landroid/content/Context;", "onCreate", "onTrimMemory", FirebaseAnalytics.Param.LEVEL, "", "adjustInitialize", "app", "Ldagger/hilt/android/HiltAndroidApp;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
@HiltAndroidApp
public final class ArizonaApplication extends Hilt_ArizonaApplication {
    public static final int $stable = 8;
    private boolean isUiInitialized;

    @Override
    protected void attachBaseContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(ProjectLocale.wrap(base));
    }

    @Override
    public void onCreate() {
        ProjectLocale.applyDefault();
        super.onCreate();
        ArizonaApplication arizonaApplication = this;
        if (ProcessRestartActivity.Companion.isRestartProcess(arizonaApplication)) {
            return;
        }
        if (DebugGameFilesAccess.INSTANCE.isEnabled()) {
            DebugGameFilesAccess.INSTANCE.install(this);
        }
        registerActivityLifecycleCallbacks(new BuildInfoOverlay());
        FirebaseConfigHelper firebaseConfigHelper = FirebaseConfigHelper.INSTANCE;
        boolean isArizona = FlavorUtilKt.isArizona();
        SharedPreferences sharedPreferences = getSharedPreferences("flavorType", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        firebaseConfigHelper.setDebug(false, isArizona, sharedPreferences, FlavorUtilKt.isBrazil());
        Picasso.Companion.initPicasso(arizonaApplication);
        this.isUiInitialized = true;
        FirebaseApp.initializeApp(arizonaApplication);
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseCrashlytics, "getInstance(...)");
        if (!firebaseCrashlytics.isCrashlyticsCollectionEnabled()) {
            firebaseCrashlytics.deleteUnsentReports();
        }
        String str = FlavorUtilKt.isArizona() ? ArizonaApplicationKt.ARIZONA_API_KEY : ArizonaApplicationKt.RODINA_API_KEY;
        RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE).setDefaultsAsync(R.xml.remote_config_defaults);
        AppMetricaConfig build = AppMetricaConfig.newConfigBuilder(str).withLocationTracking(true).withCrashReporting(false).withNativeCrashReporting(false).withLogs().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        AppMetrica.activate(arizonaApplication, build);
        Timber.Forest.plant(new Timber.DebugTree());
        LogcatHelper companion = LogcatHelper.Companion.getInstance(arizonaApplication);
        if (companion != null) {
            companion.start();
        }
        adjustInitialize();
    }

    @Override
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i < 20 || !this.isUiInitialized) {
            return;
        }
        ArizonaApplication arizonaApplication = this;
        HiddenUiMemory.INSTANCE.release(arizonaApplication);
        MemoryCache memoryCache = SingletonImageLoader.get(arizonaApplication).getMemoryCache();
        if (memoryCache != null) {
            memoryCache.clear();
        }
    }

    private final void adjustInitialize() {
        AdjustConfig adjustConfig = new AdjustConfig(this, FlavorUtilKt.isArizona() ? ArizonaApplicationKt.ADJUST_ARIZONA_API_KEY : ArizonaApplicationKt.ADJUST_RODINA_API_KEY, AdjustConfig.ENVIRONMENT_PRODUCTION);
        adjustConfig.setLogLevel(LogLevel.VERBOSE);
        Adjust.initSdk(adjustConfig);
    }
}
