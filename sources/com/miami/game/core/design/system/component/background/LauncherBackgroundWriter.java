package com.miami.game.core.design.system.component.background;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import coil3.util.UtilsKt;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010+\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020,J\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020,H\u0082@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020,H\u0082@¢\u0006\u0002\u00102J,\u00104\u001a\u00020\u00152\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0005062\u0006\u00107\u001a\u0002002\u0006\u00108\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00109J\"\u0010:\u001a\u00020,2\b\u0010;\u001a\u0004\u0018\u0001002\b\u0010<\u001a\u0004\u0018\u00010=H\u0082@¢\u0006\u0002\u0010>J\b\u0010?\u001a\u000200H\u0002J\n\u0010@\u001a\u0004\u0018\u000100H\u0002J\n\u0010A\u001a\u0004\u0018\u000100H\u0002J\u0018\u0010B\u001a\u0002002\u0006\u0010C\u001a\u0002002\u0006\u00108\u001a\u00020\u0005H\u0002J\u0010\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u000200H\u0002J\b\u0010F\u001a\u00020,H\u0002J\b\u0010G\u001a\u00020,H\u0002J\n\u0010H\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010I\u001a\u00020,2\u0006\u0010J\u001a\u000200H\u0002J\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0005062\u0006\u0010L\u001a\u00020\u0005H\u0002J\u0018\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u000200H\u0002J\u0010\u0010P\u001a\u00020\u00152\u0006\u0010;\u001a\u000200H\u0002J\u0018\u0010Q\u001a\u00020,2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0005H\u0002J\u0018\u0010T\u001a\u00020,2\u0006\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u0005H\u0002J\u0010\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\rH\u0002J\u0010\u0010Y\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\rH\u0002J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010;\u001a\u000200H\u0002J\u0010\u0010\\\u001a\u00020\u00052\u0006\u0010;\u001a\u000200H\u0002J\u0010\u0010]\u001a\u00020\u00052\u0006\u0010^\u001a\u00020_H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*Ê\u0001\f\ba\u0012\b\bb\u0012\u0004\b\u0003\u0010\u0002¨\u0006`"}, d2 = {"Lcom/miami/game/core/design/system/component/background/LauncherBackgroundWriter;", "", "<init>", "()V", "TAG", "", "PREFS_NAME", "DIR_NAME", "PREF_CURRENT_FILE_NAME", "PREF_CURRENT_FILE_HASH", "DEFAULT_ASSET_PATH", "DEFAULT_LOCAL_FILE_NAME", "DOWNLOAD_ATTEMPTS", "", "DOWNLOAD_RETRY_DELAY_MS", "", "MAX_BACKGROUND_BYTES", "MAX_BACKGROUND_SIDE_PX", "context", "Landroid/content/Context;", "isArizona", "", "prefs", "Landroid/content/SharedPreferences;", "assetPath", "scope", "Lkotlinx/coroutines/CoroutineScope;", "syncMutex", "Lkotlinx/coroutines/sync/Mutex;", "startJob", "Lkotlinx/coroutines/Job;", "remoteConfigUpdatesJob", "remoteConfigProvider", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "getRemoteConfigProvider", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/miami/game/core/design/system/component/background/LauncherBackgroundState;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setParams", "", TtmlNode.START, "refresh", "currentTargetFile", "Ljava/io/File;", "loadLocal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncRemoteAndStore", "downloadAndValidateWithRetry", "remoteUrls", "", "tmp", "expectedHash", "(Ljava/util/List;Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitNew", UtilsKt.SCHEME_FILE, "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "(Ljava/io/File;Landroidx/compose/ui/graphics/ImageBitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureDir", "resolveLocalFile", "ensureValidDefaultFile", "forceRestoreDefaultFile", "defaultFile", "deleteStaleDownloadedFiles", "keep", "deleteTemporaryFiles", "clearCurrentFile", "calculateAssetHashOrNull", "writeAssetToFileAtomically", TypedValues.AttributesType.S_TARGET, "buildRemoteUrls", "remotePath", "downloadToFile", "urlString", "dest", "isDecodableImage", "persistCurrentFile", "fileName", "fileHash", "logRemoteConfigInfo", "pathKey", "hashKey", "sourceName", "source", "fetchStatusName", "status", "calculateFileHashOrEmpty", "calculateFileHash", "calculateHash", "input", "Ljava/io/InputStream;", "design-system", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LauncherBackgroundWriter {
    public static final int $stable = 0;
    private static final String DEFAULT_ASSET_PATH = "background_home.webp";
    private static final String DEFAULT_LOCAL_FILE_NAME = "background_home.webp";
    private static final String DIR_NAME = "launcher_bg";
    private static final int DOWNLOAD_ATTEMPTS = 3;
    private static final long DOWNLOAD_RETRY_DELAY_MS = 750;
    private static final long MAX_BACKGROUND_BYTES = 20971520;
    private static final int MAX_BACKGROUND_SIDE_PX = 8192;
    private static final String PREFS_NAME = "launcher_bg_prefs";
    private static final String PREF_CURRENT_FILE_HASH = "current_file_hash";
    private static final String PREF_CURRENT_FILE_NAME = "current_file_name";
    private static final String TAG = "LauncherBgWriter";
    private static final MutableStateFlow<LauncherBackgroundState> _state;
    private static Context context;
    private static boolean isArizona;
    private static SharedPreferences prefs;
    private static final FirebaseRemoteConfig remoteConfigProvider;
    private static Job remoteConfigUpdatesJob;
    private static Job startJob;
    private static final StateFlow<LauncherBackgroundState> state;
    public static final LauncherBackgroundWriter INSTANCE = new LauncherBackgroundWriter();
    private static final String assetPath = "background_home.webp";
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final Mutex syncMutex = MutexKt.Mutex$default(false, 1, null);

    private LauncherBackgroundWriter() {
    }

    static {
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfig, "getInstance(...)");
        remoteConfigProvider = firebaseRemoteConfig;
        MutableStateFlow<LauncherBackgroundState> MutableStateFlow = StateFlowKt.MutableStateFlow(new LauncherBackgroundState(0, null, null, 7, null));
        _state = MutableStateFlow;
        state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final FirebaseRemoteConfig getRemoteConfigProvider() {
        return remoteConfigProvider;
    }

    public final StateFlow<LauncherBackgroundState> getState() {
        return state;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void setParams(android.content.Context r8, boolean r9) {
        /*
            r7 = this;
            java.lang.String r0 = "setParams: filesDir="
            java.lang.String r1 = "setParams: packageName="
            java.lang.String r2 = "setParams: isArizona="
            monitor-enter(r7)
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)     // Catch: java.lang.Throwable -> La6
            android.content.Context r8 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> La6
            android.content.Context r3 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.context     // Catch: java.lang.Throwable -> La6
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L27
            if (r3 != 0) goto L1e
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)     // Catch: java.lang.Throwable -> La6
            r3 = r5
        L1e:
            if (r3 != r8) goto L27
            boolean r3 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.isArizona     // Catch: java.lang.Throwable -> La6
            if (r3 == r9) goto L25
            goto L27
        L25:
            r3 = r4
            goto L28
        L27:
            r3 = 1
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> La6
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.context = r8     // Catch: java.lang.Throwable -> La6
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.isArizona = r9     // Catch: java.lang.Throwable -> La6
            java.lang.String r6 = "launcher_bg_prefs"
            android.content.SharedPreferences r8 = r8.getSharedPreferences(r6, r4)     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = "getSharedPreferences(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)     // Catch: java.lang.Throwable -> La6
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.prefs = r8     // Catch: java.lang.Throwable -> La6
            java.lang.String r8 = "LauncherBgWriter"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r4.<init>(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r9 = r4.append(r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> La6
            android.util.Log.d(r8, r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r8 = "LauncherBgWriter"
            android.content.Context r9 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.context     // Catch: java.lang.Throwable -> La6
            if (r9 != 0) goto L5a
            java.lang.String r9 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)     // Catch: java.lang.Throwable -> La6
            r9 = r5
        L5a:
            java.lang.String r9 = r9.getPackageName()     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r2.<init>(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r9 = r2.append(r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> La6
            android.util.Log.d(r8, r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r8 = "LauncherBgWriter"
            android.content.Context r9 = com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.context     // Catch: java.lang.Throwable -> La6
            if (r9 != 0) goto L7a
            java.lang.String r9 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)     // Catch: java.lang.Throwable -> La6
            goto L7b
        L7a:
            r5 = r9
        L7b:
            java.io.File r9 = r5.getFilesDir()     // Catch: java.lang.Throwable -> La6
            java.lang.String r9 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r9 = r1.append(r9)     // Catch: java.lang.Throwable -> La6
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> La6
            android.util.Log.d(r8, r9)     // Catch: java.lang.Throwable -> La6
            if (r3 != 0) goto La1
            java.lang.String r8 = "LauncherBgWriter"
            java.lang.String r9 = "setParams: already initialized with same params, request refresh"
            android.util.Log.d(r8, r9)     // Catch: java.lang.Throwable -> La6
            r7.refresh()     // Catch: java.lang.Throwable -> La6
            monitor-exit(r7)
            return
        La1:
            r7.start()     // Catch: java.lang.Throwable -> La6
            monitor-exit(r7)
            return
        La6:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> La6
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.setParams(android.content.Context, boolean):void");
    }

    public final synchronized void start() {
        Job launch$default;
        Job launch$default2;
        Log.d(TAG, TtmlNode.START);
        Job job = startJob;
        if (job == null || !job.isActive()) {
            job = null;
        }
        CoroutineScope coroutineScope = scope;
        launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LauncherBackgroundWriter$start$initialJob$1(job, null), 3, null);
        startJob = launch$default;
        Job job2 = remoteConfigUpdatesJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        launch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LauncherBackgroundWriter$start$1(launch$default, null), 3, null);
        remoteConfigUpdatesJob = launch$default2;
    }

    public final void refresh() {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new LauncherBackgroundWriter$refresh$1(null), 3, null);
    }

    public final File currentTargetFile() {
        File ensureDir = ensureDir();
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        String string = sharedPreferences.getString(PREF_CURRENT_FILE_NAME, null);
        Log.d(TAG, "currentTargetFile: savedName=" + string);
        String str = string;
        if (str != null && !StringsKt.isBlank(str)) {
            File file = new File(ensureDir, string);
            Log.d(TAG, "currentTargetFile: checking savedFile=" + file.getAbsolutePath() + ", exists=" + file.exists() + ", size=" + file.length());
            if (file.exists() && file.length() > 0) {
                return file;
            }
        }
        File file2 = new File(ensureDir, "background_home.webp");
        Log.d(TAG, "currentTargetFile: fallback defaultFile=" + file2.getAbsolutePath());
        return file2;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadLocal(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r10 = this;
            java.lang.String r0 = "loadLocal: emit file="
            java.lang.String r1 = "loadLocal: emergency fallback emit file="
            boolean r2 = r11 instanceof com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$loadLocal$1
            if (r2 == 0) goto L18
            r2 = r11
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$loadLocal$1 r2 = (com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$loadLocal$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r11 = r2.label
            int r11 = r11 - r4
            r2.label = r11
            goto L1d
        L18:
            com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$loadLocal$1 r2 = new com.miami.game.core.design.system.component.background.LauncherBackgroundWriter$loadLocal$1
            r2.<init>(r10, r11)
        L1d:
            java.lang.Object r11 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 2
            r6 = 1
            r7 = 0
            java.lang.String r8 = "LauncherBgWriter"
            if (r4 == 0) goto L53
            if (r4 == r6) goto L48
            if (r4 != r5) goto L40
            java.lang.Object r10 = r2.L$1
            java.io.File r10 = (java.io.File) r10
            java.lang.Object r10 = r2.L$0
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            goto Lc5
        L3d:
            r10 = move-exception
            goto Lbc
        L40:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L48:
            java.lang.Object r0 = r2.L$0
            java.io.File r0 = (java.io.File) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            goto Lc5
        L51:
            r11 = move-exception
            goto L86
        L53:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r11 = "loadLocal: start"
            android.util.Log.d(r8, r11)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            java.io.File r11 = r10.resolveLocalFile()     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            if (r11 == 0) goto L66
            java.lang.String r4 = r11.getAbsolutePath()     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            goto L67
        L66:
            r4 = r7
        L67:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            java.lang.StringBuilder r0 = r9.append(r4)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            android.util.Log.d(r8, r0)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            r2.L$0 = r0     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            r2.label = r6     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            java.lang.Object r10 = r10.emitNew(r11, r7, r2)     // Catch: java.lang.Throwable -> L51 java.util.concurrent.CancellationException -> Lca
            if (r10 != r3) goto Lc5
            goto Lbb
        L86:
            java.lang.String r0 = "loadLocal: error"
            android.util.Log.e(r8, r0, r11)
            java.io.File r0 = r10.ensureValidDefaultFile()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            if (r0 == 0) goto L96
            java.lang.String r4 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            goto L97
        L96:
            r4 = r7
        L97:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            java.lang.StringBuilder r1 = r6.append(r4)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            android.util.Log.d(r8, r1)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            r2.L$0 = r11     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            r2.L$1 = r11     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            r2.label = r5     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            java.lang.Object r10 = r10.emitNew(r0, r7, r2)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> Lc8
            if (r10 != r3) goto Lc5
        Lbb:
            return r3
        Lbc:
            java.lang.String r11 = "loadLocal: emergency fallback failed"
            int r10 = android.util.Log.e(r8, r11, r10)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
        Lc5:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lc8:
            r10 = move-exception
            throw r10
        Lca:
            r10 = move-exception
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.loadLocal(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncRemoteAndStore(kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.syncRemoteAndStore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadAndValidateWithRetry(java.util.List<java.lang.String> r19, java.io.File r20, java.lang.String r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.downloadAndValidateWithRetry(java.util.List, java.io.File, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object emitNew(File file, ImageBitmap imageBitmap, Continuation<? super Unit> continuation) {
        MutableStateFlow<LauncherBackgroundState> mutableStateFlow = _state;
        int version = mutableStateFlow.getValue().getVersion() + 1;
        Log.d(TAG, "emitNew: version=" + version + ", file=" + (file != null ? file.getAbsolutePath() : null) + ", imageNull=" + (imageBitmap == null));
        return mutableStateFlow.emit(new LauncherBackgroundState(version, file, imageBitmap), continuation);
    }

    private final File ensureDir() {
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        File file = new File(context2.getFilesDir(), DIR_NAME);
        if (!file.exists()) {
            Log.d(TAG, "ensureDir: create dir=" + file.getAbsolutePath() + ", result=" + file.mkdirs());
            return file;
        }
        Log.d(TAG, "ensureDir: dir exists=" + file.getAbsolutePath());
        return file;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.io.File resolveLocalFile() {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.design.system.component.background.LauncherBackgroundWriter.resolveLocalFile():java.io.File");
    }

    private final File ensureValidDefaultFile() {
        File file = new File(ensureDir(), "background_home.webp");
        String calculateAssetHashOrNull = calculateAssetHashOrNull();
        if (calculateAssetHashOrNull == null) {
            boolean z = file.exists() && file.length() > 0 && isDecodableImage(file);
            Log.w(TAG, "ensureValidDefaultFile: asset=" + assetPath + " is absent, existingIsValid=" + z);
            if (z) {
                return file;
            }
            return null;
        } else if (!file.exists() || file.length() <= 0 || !isDecodableImage(file) || !Intrinsics.areEqual(calculateFileHashOrEmpty(file), calculateAssetHashOrNull)) {
            Log.d(TAG, "ensureValidDefaultFile: restore changed or invalid bundled asset");
            return forceRestoreDefaultFile(file, calculateAssetHashOrNull);
        } else {
            Log.d(TAG, "ensureValidDefaultFile: current default file matches bundled asset");
            return file;
        }
    }

    private final File forceRestoreDefaultFile(File file, String str) {
        Log.d(TAG, "forceRestoreDefaultFile: start file=" + file.getAbsolutePath());
        writeAssetToFileAtomically(file);
        String calculateFileHashOrEmpty = calculateFileHashOrEmpty(file);
        if (!file.exists() || file.length() <= 0 || !isDecodableImage(file) || !Intrinsics.areEqual(calculateFileHashOrEmpty, str)) {
            throw new IllegalStateException("Restored default background is not decodable".toString());
        }
        Log.d(TAG, "forceRestoreDefaultFile: restored file=" + file.getAbsolutePath());
        return file;
    }

    private final void deleteStaleDownloadedFiles(File file) {
        File[] listFiles = ensureDir().listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (!Intrinsics.areEqual(file2, file) && !Intrinsics.areEqual(file2.getName(), "background_home.webp")) {
                Log.d(TAG, "deleteStaleDownloadedFiles: file=" + file2.getAbsolutePath() + ", deleted=" + file2.delete());
            }
        }
    }

    private final void deleteTemporaryFiles() {
        File[] listFiles = ensureDir().listFiles();
        if (listFiles != null) {
            ArrayList<File> arrayList = new ArrayList();
            for (File file : listFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, ".tmp", false, 2, (Object) null)) {
                    arrayList.add(file);
                }
            }
            for (File file2 : arrayList) {
                Log.d(TAG, "deleteTemporaryFiles: file=" + file2.getAbsolutePath() + ", deleted=" + file2.delete());
            }
        }
    }

    private final void clearCurrentFile() {
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        Log.d(TAG, "clearCurrentFile: saved=" + sharedPreferences.edit().remove(PREF_CURRENT_FILE_NAME).remove(PREF_CURRENT_FILE_HASH).commit());
    }

    private final String calculateAssetHashOrNull() {
        try {
            Context context2 = context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            InputStream open = context2.getAssets().open(assetPath);
            String calculateHash = calculateHash(open);
            CloseableKt.closeFinally(open, null);
            return calculateHash;
        } catch (Throwable th) {
            Log.w(TAG, "calculateAssetHashOrNull: cannot open asset=" + assetPath + ": " + th.getMessage());
            return null;
        }
    }

    private final void writeAssetToFileAtomically(File file) {
        Log.d(TAG, "writeAssetToFileAtomically: target=" + file.getAbsolutePath());
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        if (file2.exists()) {
            Log.d(TAG, "writeAssetToFileAtomically: delete old tmp result=" + file2.delete());
        }
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        InputStream open = context2.getAssets().open(assetPath);
        try {
            InputStream inputStream = open;
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            Intrinsics.checkNotNull(inputStream);
            ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
            CloseableKt.closeFinally(fileOutputStream, null);
            CloseableKt.closeFinally(open, null);
            Log.d(TAG, "writeAssetToFileAtomically: tmp written exists=" + file2.exists() + ", size=" + file2.length());
            if (file.exists()) {
                Log.d(TAG, "writeAssetToFileAtomically: delete old target result=" + file.delete());
            }
            boolean renameTo = file2.renameTo(file);
            Log.d(TAG, "writeAssetToFileAtomically: rename tmp->target result=" + renameTo);
            if (renameTo) {
                return;
            }
            file2.delete();
            throw new IllegalStateException("Failed to rename asset temp file".toString());
        } finally {
        }
    }

    private final List<String> buildRemoteUrls(String str) {
        if (StringsKt.startsWith(str, "http://", true) || StringsKt.startsWith(str, "https://", true)) {
            return CollectionsKt.listOf(str);
        }
        List projectResourceUrls$default = FirebaseConfigHelper.getProjectResourceUrls$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(projectResourceUrls$default, 10));
        Iterator it = projectResourceUrls$default.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()) + StringsKt.removePrefix(str, (CharSequence) "/"));
        }
        return CollectionsKt.distinct(arrayList);
    }

    private final void downloadToFile(String str, File file) {
        Log.d(TAG, "downloadToFile: url=" + str);
        Log.d(TAG, "downloadToFile: dest=" + file.getAbsolutePath());
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        URLConnection openConnection = new URL(str).openConnection();
        Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestMethod(coil3.network.internal.UtilsKt.HTTP_METHOD_GET);
        try {
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            String contentType = httpURLConnection.getContentType();
            long contentLengthLong = httpURLConnection.getContentLengthLong();
            Log.d(TAG, "downloadToFile: responseCode=" + responseCode + ", contentType=" + contentType + ", contentLength=" + contentLengthLong);
            if (200 > responseCode || responseCode >= 300) {
                throw new IllegalStateException(("HTTP " + responseCode).toString());
            }
            if (contentLengthLong > MAX_BACKGROUND_BYTES) {
                throw new IllegalStateException(("Background is too large: " + contentLengthLong + " bytes").toString());
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            InputStream inputStream2 = inputStream;
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileOutputStream fileOutputStream2 = fileOutputStream;
            byte[] bArr = new byte[8192];
            long j = 0;
            while (true) {
                int read = inputStream2.read(bArr);
                if (read <= 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    boolean exists = file.exists();
                    Log.d(TAG, "downloadToFile: finished destExists=" + exists + ", destSize=" + file.length());
                    return;
                }
                j += read;
                if (j > MAX_BACKGROUND_BYTES) {
                    throw new IllegalStateException("Background exceeded 20971520 bytes".toString());
                }
                fileOutputStream2.write(bArr, 0, read);
            }
        } finally {
            httpURLConnection.disconnect();
        }
    }

    private final boolean isDecodableImage(File file) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i2 = options.outWidth;
        z = (1 > i2 || i2 >= 8193 || 1 > (i = options.outHeight) || i >= 8193) ? false : false;
        Log.d(TAG, "isDecodableImage: file=" + file.getAbsolutePath() + ", outWidth=" + options.outWidth + ", outHeight=" + options.outHeight + ", result=" + z);
        return z;
    }

    private final void persistCurrentFile(String str, String str2) {
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefs");
            sharedPreferences = null;
        }
        boolean commit = sharedPreferences.edit().putString(PREF_CURRENT_FILE_NAME, str).putString(PREF_CURRENT_FILE_HASH, str2).commit();
        Log.d(TAG, "persistCurrentFile: fileName=" + str + ", hash=[" + str2 + "], saved=" + commit);
        if (!commit) {
            throw new IllegalStateException("Failed to persist launcher background selection".toString());
        }
    }

    private final void logRemoteConfigInfo(String str, String str2) {
        FirebaseRemoteConfigInfo info = remoteConfigProvider.getInfo();
        Intrinsics.checkNotNullExpressionValue(info, "getInfo(...)");
        String fetchStatusName = fetchStatusName(info.getLastFetchStatus());
        long fetchTimeMillis = info.getFetchTimeMillis();
        Log.d(TAG, "remoteConfig: pathKey=" + str + ", hashKey=" + str2 + ", lastFetchStatus=" + fetchStatusName + ", fetchTimeMillis=" + fetchTimeMillis + ", minimumFetchIntervalSeconds=" + info.getConfigSettings().getMinimumFetchIntervalInSeconds());
    }

    private final String sourceName(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return "remote";
                }
                return "unknown(" + i + ")";
            }
            return "default";
        }
        return "static";
    }

    private final String fetchStatusName(int i) {
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return "throttled";
                    }
                    return "unknown(" + i + ")";
                }
                return FishCuttingProtocol.RESULT_FAILURE;
            }
            return "no_fetch_yet";
        }
        return "success";
    }

    private final String calculateFileHashOrEmpty(File file) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            LauncherBackgroundWriter launcherBackgroundWriter = this;
            m9987constructorimpl = Result.m9987constructorimpl(calculateFileHash(file));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m9990exceptionOrNullimpl = Result.m9990exceptionOrNullimpl(m9987constructorimpl);
        if (m9990exceptionOrNullimpl != null) {
            Log.e(TAG, "calculateFileHashOrEmpty: failed for " + file.getAbsolutePath(), m9990exceptionOrNullimpl);
        }
        if (Result.m9993isFailureimpl(m9987constructorimpl)) {
            m9987constructorimpl = "";
        }
        return (String) m9987constructorimpl;
    }

    private final String calculateFileHash(File file) {
        if (!file.exists() || file.length() <= 0) {
            throw new IllegalStateException(("Cannot hash missing or empty file: " + file.getAbsolutePath()).toString());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            String calculateHash = calculateHash(fileInputStream);
            CloseableKt.closeFinally(fileInputStream, null);
            return calculateHash;
        } finally {
        }
    }

    private final String calculateHash(InputStream inputStream) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                messageDigest.update(bArr, 0, read);
            } else {
                byte[] digest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return LauncherBackgroundWriter.calculateHash$lambda$0(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            }
        }
    }

    static final CharSequence calculateHash$lambda$0(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
