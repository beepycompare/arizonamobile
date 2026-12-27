package com.arizona.launcher.updater.apk;

import androidx.media3.extractor.text.ttml.TtmlNode;
import coil3.util.UtilsKt;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.apk.LauncherApkDownloadError;
import com.arizonagames.feature.minigames.cupgame.CupGameProtocol;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 y2\u00020\u0001:\npqrstuvwxyB\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012$\b\u0002\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\u0004\b\u0018\u0010\u0019J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020!2\u0006\u0010\"\u001a\u00020-2\u0006\u0010$\u001a\u00020%H\u0082@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020-H\u0002J.\u00101\u001a\u0002022\u0006\u0010\"\u001a\u00020-2\u0006\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0082@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u00103\u001a\u000200H\u0002J6\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u0002072\u0006\u0010\"\u001a\u00020-2\u0006\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0082@¢\u0006\u0002\u0010=J>\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020@2\u0006\u0010\"\u001a\u00020-2\u0006\u00103\u001a\u0002002\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002J6\u0010C\u001a\u0002022\u0006\u0010?\u001a\u00020@2\u0006\u0010\"\u001a\u00020-2\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002J>\u0010D\u001a\u0002022\u0006\u0010?\u001a\u00020@2\u0006\u0010\"\u001a\u00020-2\u0006\u0010E\u001a\u00020F2\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002JW\u0010G\u001a\u0002022\u0006\u0010?\u001a\u00020@2\u0006\u0010\"\u001a\u00020-2\u0006\u0010H\u001a\u00020\u000f2\b\u0010I\u001a\u0004\u0018\u00010\u000f2\b\u0010J\u001a\u0004\u0018\u00010F2\u0006\u00104\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002¢\u0006\u0002\u0010KJ\u001e\u0010L\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020-2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002J\u0018\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020*2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020QH\u0002J\u0016\u0010R\u001a\u00020\u00142\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0BH\u0002J\u0012\u0010S\u001a\u0004\u0018\u00010-2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010T\u001a\u00020U2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010V\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020-H\u0002J\u0010\u0010W\u001a\u00020\u00142\u0006\u0010N\u001a\u00020*H\u0002J\u0010\u0010X\u001a\u00020\u00142\u0006\u0010N\u001a\u00020*H\u0002J\u0010\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020*H\u0002J\u0010\u0010[\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020*H\u0002J\f\u0010]\u001a\u00020^*\u00020@H\u0002J\u0010\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020aH\u0002J\u000e\u0010b\u001a\u0004\u0018\u00010c*\u00020@H\u0002J\u0016\u0010d\u001a\u0004\u0018\u00010a*\u00020@2\u0006\u0010e\u001a\u00020fH\u0002J\f\u0010g\u001a\u00020U*\u00020hH\u0002J\f\u0010i\u001a\u00020^*\u00020hH\u0002J\u0018\u0010j\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010k\u001a\u00020lH\u0002J\u0018\u0010m\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010n\u001a\u00020oH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b{\u0012\b\b|\u0012\u0004\b\u0003\u0010\u0000¨\u0006z"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader;", "", "baseClient", "Lokhttp3/OkHttpClient;", "retryPolicy", "Lcom/arizona/launcher/updater/apk/LauncherApkRetryPolicy;", "fileOps", "Lcom/arizona/launcher/updater/apk/LauncherApkFileOps;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "allowInsecureLoopback", "", "maxRedirects", "", "maxApkBytes", "", "checkpointBytes", "retryDelay", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onCallCreated", "Lkotlin/Function1;", "Lokhttp3/Call;", "<init>", "(Lokhttp3/OkHttpClient;Lcom/arizona/launcher/updater/apk/LauncherApkRetryPolicy;Lcom/arizona/launcher/updater/apk/LauncherApkFileOps;Lkotlinx/coroutines/CoroutineDispatcher;ZIJJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function2;", "networkPolicy", "Lcom/arizona/launcher/updater/apk/LauncherApkNetworkPolicy;", "client", "resumeStore", "Lcom/arizona/launcher/updater/apk/LauncherApkResumeStore;", "download", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloadResult;", "request", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloadRequest;", "observer", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;", "(Lcom/arizona/launcher/updater/apk/LauncherApkDownloadRequest;Lcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupTemporaryArtifacts", "Lcom/arizona/launcher/updater/apk/LauncherApkCleanupResult;", FirebaseAnalytics.Param.DESTINATION, "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadOwned", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;", "(Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;Lcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preparePartial", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;", "executeAttempt", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "preparation", "attempt", "(Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;ILcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildNetworkRequest", "Lokhttp3/Request;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "executeHop", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome;", "networkRequest", "(Lokhttp3/Request;Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;ILcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeResponse", "response", "Lokhttp3/Response;", "isActive", "Lkotlin/Function0;", "consumeFreshResponse", "consumeResumeResponse", TtmlNode.TAG_METADATA, "Lcom/arizona/launcher/updater/apk/LauncherApkResumeMetadata;", "writeAndCommit", "startOffset", "totalBytes", "resumableMetadata", "(Lokhttp3/Response;Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;JLjava/lang/Long;Lcom/arizona/launcher/updater/apk/LauncherApkResumeMetadata;ILcom/arizona/launcher/updater/apk/LauncherApkDownloadObserver;Lkotlin/jvm/functions/Function0;)Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "verifyCompletedPayload", "saveResumeMetadata", "partialFile", "syncOutput", "output", "Ljava/io/RandomAccessFile;", "ensureTransferActive", "validateRequest", "invalidRequestError", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloadError;", "discardNonResumablePartialQuietly", "discardArtifacts", "discardArtifactsQuietly", "ensureParentDirectory", "parent", "isSymbolicLink", UtilsKt.SCHEME_FILE, "toHttpFailure", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome$Failed;", "invalidResume", "reason", "", "resumeValidator", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ResumeValidator;", "validatorValue", "kind", "Lcom/arizona/launcher/updater/apk/LauncherApkValidatorKind;", "toDownloadError", "Ljava/io/IOException;", "toAttemptFailure", "notifyProgress", "progress", "Lcom/arizona/launcher/updater/apk/LauncherApkProgress;", "notifyRetry", "retry", "Lcom/arizona/launcher/updater/apk/LauncherApkRetry;", "PartialPreparation", "HopOutcome", "AttemptOutcome", "ValidatedRequest", "ResumeValidator", "ParsedContentRange", "PayloadIntegrityException", "LauncherApkStorageException", "LauncherApkNetworkException", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LauncherApkDownloader {
    @Deprecated
    public static final String ACCEPT_ENCODING_IDENTITY = "identity";
    @Deprecated
    public static final String CACHE_CONTROL_NO_CACHE = "no-cache";
    @Deprecated
    public static final long DEFAULT_CHECKPOINT_BYTES = 4194304;
    @Deprecated
    public static final long DEFAULT_MAX_APK_BYTES = 1073741824;
    @Deprecated
    public static final int DEFAULT_MAX_REDIRECTS = 5;
    @Deprecated
    public static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    @Deprecated
    public static final String HEADER_CACHE_CONTROL = "Cache-Control";
    @Deprecated
    public static final String HEADER_CONTENT_ENCODING = "Content-Encoding";
    @Deprecated
    public static final String HEADER_CONTENT_RANGE = "Content-Range";
    @Deprecated
    public static final String HEADER_ETAG = "ETag";
    @Deprecated
    public static final String HEADER_IF_RANGE = "If-Range";
    @Deprecated
    public static final String HEADER_LAST_MODIFIED = "Last-Modified";
    @Deprecated
    public static final String HEADER_LOCATION = "Location";
    @Deprecated
    public static final String HEADER_RANGE = "Range";
    @Deprecated
    public static final int HTTP_OK = 200;
    @Deprecated
    public static final int HTTP_PARTIAL = 206;
    @Deprecated
    public static final int HTTP_RANGE_NOT_SATISFIABLE = 416;
    @Deprecated
    public static final String PARTIAL_SUFFIX = ".part";
    @Deprecated
    public static final int READ_BUFFER_BYTES = 65536;
    private final boolean allowInsecureLoopback;
    private final long checkpointBytes;
    private final OkHttpClient client;
    private final LauncherApkFileOps fileOps;
    private final CoroutineDispatcher ioDispatcher;
    private final long maxApkBytes;
    private final int maxRedirects;
    private final LauncherApkNetworkPolicy networkPolicy;
    private final Function1<Call, Unit> onCallCreated;
    private final LauncherApkResumeStore resumeStore;
    private final Function2<Long, Continuation<? super Unit>, Object> retryDelay;
    private final LauncherApkRetryPolicy retryPolicy;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Set<Integer> REDIRECT_STATUSES = SetsKt.setOf((Object[]) new Integer[]{301, 302, 303, 307, 308});
    private static final Regex SHA256_REGEX = new Regex("[0-9a-fA-F]{64}");
    private static final Regex CONTENT_RANGE_REGEX = new Regex("bytes ([0-9]+)-([0-9]+)/([0-9]+)");
    private static final byte[] APK_ZIP_MAGIC = {80, 75, 3, 4};

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LauncherApkValidatorKind.values().length];
            try {
                iArr[LauncherApkValidatorKind.STRONG_ETAG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LauncherApkValidatorKind.LAST_MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LauncherApkDownloader(OkHttpClient baseClient, LauncherApkRetryPolicy retryPolicy, LauncherApkFileOps fileOps, CoroutineDispatcher ioDispatcher, boolean z, int i, long j, long j2, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> retryDelay, Function1<? super Call, Unit> onCallCreated) {
        Intrinsics.checkNotNullParameter(baseClient, "baseClient");
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        Intrinsics.checkNotNullParameter(fileOps, "fileOps");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(retryDelay, "retryDelay");
        Intrinsics.checkNotNullParameter(onCallCreated, "onCallCreated");
        this.retryPolicy = retryPolicy;
        this.fileOps = fileOps;
        this.ioDispatcher = ioDispatcher;
        this.allowInsecureLoopback = z;
        this.maxRedirects = i;
        this.maxApkBytes = j;
        this.checkpointBytes = j2;
        this.retryDelay = retryDelay;
        this.onCallCreated = onCallCreated;
        LauncherApkNetworkPolicy launcherApkNetworkPolicy = new LauncherApkNetworkPolicy(z);
        this.networkPolicy = launcherApkNetworkPolicy;
        this.client = baseClient.newBuilder().followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).dns(new SafeLauncherApkDns(baseClient.dns(), launcherApkNetworkPolicy, z)).addInterceptor(new LauncherApkNetworkGuardInterceptor(launcherApkNetworkPolicy)).addNetworkInterceptor(new LauncherApkNetworkGuardInterceptor(launcherApkNetworkPolicy)).build();
        this.resumeStore = new FileLauncherApkResumeStore(fileOps);
        if (i < 0) {
            throw new IllegalArgumentException("maxRedirects must not be negative".toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException("maxApkBytes must be positive".toString());
        }
        if (j2 <= 0) {
            throw new IllegalArgumentException("checkpointBytes must be positive".toString());
        }
    }

    public LauncherApkDownloader(OkHttpClient okHttpClient, LauncherApkRetryPolicy launcherApkRetryPolicy, AndroidLauncherApkFileOps androidLauncherApkFileOps, CoroutineDispatcher coroutineDispatcher, boolean z, int i, long j, long j2, Function2 function2, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i2 & 2) != 0 ? new LauncherApkRetryPolicy(0, 0L, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 15, null) : launcherApkRetryPolicy, (i2 & 4) != 0 ? AndroidLauncherApkFileOps.INSTANCE : androidLauncherApkFileOps, (i2 & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 5 : i, (i2 & 64) != 0 ? DEFAULT_MAX_APK_BYTES : j, (i2 & 128) != 0 ? 4194304L : j2, (i2 & 256) != 0 ? new AnonymousClass1(null) : function2, (i2 & 512) != 0 ? new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return LauncherApkDownloader._init_$lambda$0((Call) obj);
            }
        } : function1);
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "delayMs", ""}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizona.launcher.updater.apk.LauncherApkDownloader$1", f = "LauncherApkDownloader.kt", i = {0}, l = {43}, m = "invokeSuspend", n = {"delayMs"}, nl = {-1}, s = {"J$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.J$0 = j;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static final Unit _init_$lambda$0(Call it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static Object download$default(LauncherApkDownloader launcherApkDownloader, LauncherApkDownloadRequest launcherApkDownloadRequest, LauncherApkDownloadObserver launcherApkDownloadObserver, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            launcherApkDownloadObserver = LauncherApkDownloadObserver.Companion.getNone();
        }
        return launcherApkDownloader.download(launcherApkDownloadRequest, launcherApkDownloadObserver, continuation);
    }

    public final Object download(LauncherApkDownloadRequest launcherApkDownloadRequest, LauncherApkDownloadObserver launcherApkDownloadObserver, Continuation<? super LauncherApkDownloadResult> continuation) {
        return BuildersKt.withContext(this.ioDispatcher, new LauncherApkDownloader$download$2(this, launcherApkDownloadRequest, launcherApkDownloadObserver, null), continuation);
    }

    public final Object cleanupTemporaryArtifacts(File file, Continuation<? super LauncherApkCleanupResult> continuation) {
        return BuildersKt.withContext(this.ioDispatcher, new LauncherApkDownloader$cleanupTemporaryArtifacts$2(file, this, null), continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadOwned(com.arizona.launcher.updater.apk.LauncherApkDownloader.ValidatedRequest r23, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver r24, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.apk.LauncherApkDownloadResult> r25) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.apk.LauncherApkDownloader.downloadOwned(com.arizona.launcher.updater.apk.LauncherApkDownloader$ValidatedRequest, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PartialPreparation preparePartial(ValidatedRequest validatedRequest) {
        File parentFile = validatedRequest.getDestination().getParentFile();
        Intrinsics.checkNotNull(parentFile);
        ensureParentDirectory(parentFile);
        File partialFile = validatedRequest.getPartialFile();
        if (partialFile.exists() && isSymbolicLink(partialFile)) {
            discardArtifacts(partialFile);
        }
        LauncherApkResumeMetadata load = this.resumeStore.load(partialFile);
        if (!partialFile.isFile()) {
            this.resumeStore.delete(partialFile);
            return PartialPreparation.Fresh.INSTANCE;
        }
        if (load != null && load.matches(validatedRequest.getSourceUrl().toString(), validatedRequest.getExpectedSizeBytes(), validatedRequest.getExpectedSha256()) && load.getTotalBytes() <= this.maxApkBytes) {
            long totalBytes = load.getTotalBytes();
            Long expectedSizeBytes = validatedRequest.getExpectedSizeBytes();
            if (totalBytes == (expectedSizeBytes != null ? expectedSizeBytes.longValue() : load.getTotalBytes()) && partialFile.length() >= load.getCommittedBytes() && load != null && load.getCommittedBytes() != 0 && load.getCommittedBytes() != load.getTotalBytes()) {
                if (partialFile.length() > load.getCommittedBytes()) {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(partialFile, "rw");
                        RandomAccessFile randomAccessFile2 = randomAccessFile;
                        randomAccessFile2.setLength(load.getCommittedBytes());
                        randomAccessFile2.getFD().sync();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(randomAccessFile, null);
                    } catch (IOException e) {
                        throw new IOException("Unable to roll partial launcher APK back to its checkpoint", e);
                    }
                }
                return new PartialPreparation.Resume(load);
            }
        }
        discardArtifacts(partialFile);
        return PartialPreparation.Fresh.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeAttempt(com.arizona.launcher.updater.apk.LauncherApkDownloader.ValidatedRequest r16, com.arizona.launcher.updater.apk.LauncherApkDownloader.PartialPreparation r17, int r18, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver r19, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.apk.LauncherApkDownloader.AttemptOutcome> r20) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.apk.LauncherApkDownloader.executeAttempt(com.arizona.launcher.updater.apk.LauncherApkDownloader$ValidatedRequest, com.arizona.launcher.updater.apk.LauncherApkDownloader$PartialPreparation, int, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Request buildNetworkRequest(HttpUrl httpUrl, PartialPreparation partialPreparation) {
        Request.Builder header = new Request.Builder().url(httpUrl).get().header("Cache-Control", "no-cache").header("Accept-Encoding", "identity");
        PartialPreparation.Resume resume = partialPreparation instanceof PartialPreparation.Resume ? (PartialPreparation.Resume) partialPreparation : null;
        if (resume != null) {
            header.header("Range", "bytes=" + resume.getMetadata().getCommittedBytes() + "-");
            header.header("If-Range", resume.getMetadata().getValidatorValue());
        }
        return header.build();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeHop(okhttp3.Request r17, final com.arizona.launcher.updater.apk.LauncherApkDownloader.ValidatedRequest r18, final com.arizona.launcher.updater.apk.LauncherApkDownloader.PartialPreparation r19, final int r20, final com.arizona.launcher.updater.apk.LauncherApkDownloadObserver r21, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.apk.LauncherApkDownloader.HopOutcome> r22) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.apk.LauncherApkDownloader.executeHop(okhttp3.Request, com.arizona.launcher.updater.apk.LauncherApkDownloader$ValidatedRequest, com.arizona.launcher.updater.apk.LauncherApkDownloader$PartialPreparation, int, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final HopOutcome consumeResponse(Response response, ValidatedRequest validatedRequest, PartialPreparation partialPreparation, int i, LauncherApkDownloadObserver launcherApkDownloadObserver, Function0<Boolean> function0) {
        AttemptOutcome consumeResumeResponse;
        if (REDIRECT_STATUSES.contains(Integer.valueOf(response.code()))) {
            String header$default = Response.header$default(response, "Location", null, 2, null);
            if (header$default == null) {
                return new HopOutcome.Terminal(new AttemptOutcome.Failed(new LauncherApkDownloadError.RedirectRejected("redirect has no Location header"), false, false));
            }
            return new HopOutcome.Redirect(header$default);
        } else if (!this.networkPolicy.isAllowed(response.request().url())) {
            return new HopOutcome.Terminal(new AttemptOutcome.Failed(new LauncherApkDownloadError.UnsafeUrl(response.request().url().toString()), false, false));
        } else {
            boolean z = response.code() == 200 || response.code() == 206;
            String header$default2 = Response.header$default(response, "Content-Encoding", null, 2, null);
            if (z && header$default2 != null && !StringsKt.equals(header$default2, "identity", true)) {
                return new HopOutcome.Terminal(new AttemptOutcome.Failed(new LauncherApkDownloadError.Integrity("unsupported Content-Encoding: " + header$default2), false, true));
            }
            if (Intrinsics.areEqual(partialPreparation, PartialPreparation.Fresh.INSTANCE)) {
                consumeResumeResponse = consumeFreshResponse(response, validatedRequest, i, launcherApkDownloadObserver, function0);
            } else if (!(partialPreparation instanceof PartialPreparation.Resume)) {
                throw new NoWhenBranchMatchedException();
            } else {
                consumeResumeResponse = consumeResumeResponse(response, validatedRequest, ((PartialPreparation.Resume) partialPreparation).getMetadata(), i, launcherApkDownloadObserver, function0);
            }
            return new HopOutcome.Terminal(consumeResumeResponse);
        }
    }

    private final AttemptOutcome consumeFreshResponse(Response response, ValidatedRequest validatedRequest, int i, LauncherApkDownloadObserver launcherApkDownloadObserver, Function0<Boolean> function0) {
        LauncherApkDownloader launcherApkDownloader;
        if (response.code() != 200) {
            return toHttpFailure(response);
        }
        Long valueOf = Long.valueOf(response.body().contentLength());
        if (valueOf.longValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            launcherApkDownloader = this;
            if (valueOf.longValue() > launcherApkDownloader.maxApkBytes) {
                return new AttemptOutcome.Failed(new LauncherApkDownloadError.Integrity("launcher APK exceeds the configured size limit"), false, true);
            }
        } else {
            launcherApkDownloader = this;
        }
        if (validatedRequest.getExpectedSizeBytes() != null && valueOf != null && !Intrinsics.areEqual(validatedRequest.getExpectedSizeBytes(), valueOf)) {
            return new AttemptOutcome.Failed(new LauncherApkDownloadError.Integrity("launcher APK Content-Length differs from expected size"), true, true);
        }
        Long expectedSizeBytes = validatedRequest.getExpectedSizeBytes();
        Long l = expectedSizeBytes == null ? valueOf : expectedSizeBytes;
        ResumeValidator resumeValidator = resumeValidator(response);
        return launcherApkDownloader.writeAndCommit(response, validatedRequest, 0L, l, (l == null || resumeValidator == null) ? null : new LauncherApkResumeMetadata(validatedRequest.getSourceUrl().toString(), l.longValue(), 0L, resumeValidator.getKind(), resumeValidator.getValue(), validatedRequest.getExpectedSizeBytes(), validatedRequest.getExpectedSha256()), i, launcherApkDownloadObserver, function0);
    }

    private final AttemptOutcome consumeResumeResponse(Response response, ValidatedRequest validatedRequest, LauncherApkResumeMetadata launcherApkResumeMetadata, int i, LauncherApkDownloadObserver launcherApkDownloadObserver, Function0<Boolean> function0) {
        ParsedContentRange parseContentRange;
        if (response.code() == 200) {
            try {
                discardArtifacts(validatedRequest.getPartialFile());
                return consumeFreshResponse(response, validatedRequest, i, launcherApkDownloadObserver, function0);
            } catch (IOException e) {
                return new AttemptOutcome.Failed(new LauncherApkDownloadError.Storage(e), false, false);
            }
        } else if (response.code() == 416) {
            return new AttemptOutcome.Failed(new LauncherApkDownloadError.Integrity("saved APK range was rejected"), true, true);
        } else {
            if (response.code() != 206) {
                return toHttpFailure(response);
            }
            String header$default = Response.header$default(response, "Content-Range", null, 2, null);
            if (header$default == null || (parseContentRange = Companion.parseContentRange(header$default)) == null) {
                return invalidResume("missing or malformed Content-Range");
            }
            if (parseContentRange.getStart() != launcherApkResumeMetadata.getCommittedBytes() || parseContentRange.getEnd() != launcherApkResumeMetadata.getTotalBytes() - 1 || parseContentRange.getTotal() != launcherApkResumeMetadata.getTotalBytes()) {
                return invalidResume("Content-Range does not match the saved APK checkpoint");
            }
            Long valueOf = Long.valueOf(response.body().contentLength());
            Long l = valueOf.longValue() >= 0 ? valueOf : null;
            long totalBytes = launcherApkResumeMetadata.getTotalBytes() - launcherApkResumeMetadata.getCommittedBytes();
            if (l != null && l.longValue() != totalBytes) {
                return invalidResume("partial response length does not match Content-Range");
            }
            if (!Intrinsics.areEqual(validatorValue(response, launcherApkResumeMetadata.getValidatorKind()), launcherApkResumeMetadata.getValidatorValue())) {
                return invalidResume("APK representation validator changed");
            }
            return writeAndCommit(response, validatedRequest, launcherApkResumeMetadata.getCommittedBytes(), Long.valueOf(launcherApkResumeMetadata.getTotalBytes()), launcherApkResumeMetadata, i, launcherApkDownloadObserver, function0);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.arizona.launcher.updater.apk.LauncherApkDownloader.AttemptOutcome writeAndCommit(okhttp3.Response r31, com.arizona.launcher.updater.apk.LauncherApkDownloader.ValidatedRequest r32, long r33, java.lang.Long r35, com.arizona.launcher.updater.apk.LauncherApkResumeMetadata r36, int r37, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver r38, kotlin.jvm.functions.Function0<java.lang.Boolean> r39) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.apk.LauncherApkDownloader.writeAndCommit(okhttp3.Response, com.arizona.launcher.updater.apk.LauncherApkDownloader$ValidatedRequest, long, java.lang.Long, com.arizona.launcher.updater.apk.LauncherApkResumeMetadata, int, com.arizona.launcher.updater.apk.LauncherApkDownloadObserver, kotlin.jvm.functions.Function0):com.arizona.launcher.updater.apk.LauncherApkDownloader$AttemptOutcome");
    }

    private final void verifyCompletedPayload(ValidatedRequest validatedRequest, Function0<Boolean> function0) {
        File partialFile = validatedRequest.getPartialFile();
        ensureTransferActive(function0);
        if (validatedRequest.getExpectedSizeBytes() != null) {
            long length = partialFile.length();
            Long expectedSizeBytes = validatedRequest.getExpectedSizeBytes();
            if (expectedSizeBytes == null || length != expectedSizeBytes.longValue()) {
                throw new PayloadIntegrityException("launcher APK size verification failed");
            }
        }
        byte[] bArr = APK_ZIP_MAGIC;
        byte[] bArr2 = new byte[bArr.length];
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(partialFile, "r");
            try {
                randomAccessFile.readFully(bArr2);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(randomAccessFile, null);
                if (!Arrays.equals(bArr2, bArr)) {
                    throw new PayloadIntegrityException("downloaded payload is not an APK ZIP");
                }
                String expectedSha256 = validatedRequest.getExpectedSha256();
                if (expectedSha256 == null) {
                    return;
                }
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(partialFile);
                    FileInputStream fileInputStream2 = fileInputStream;
                    byte[] bArr3 = new byte[65536];
                    while (true) {
                        ensureTransferActive(function0);
                        int read = fileInputStream2.read(bArr3);
                        if (read < 0) {
                            break;
                        } else if (read > 0) {
                            messageDigest.update(bArr3, 0, read);
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] digest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                    if (!Intrinsics.areEqual(ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                        @Override
                        public final Object invoke(Object obj) {
                            return LauncherApkDownloader.verifyCompletedPayload$lambda$2(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null), expectedSha256)) {
                        throw new PayloadIntegrityException("launcher APK SHA-256 verification failed");
                    }
                } catch (IOException e) {
                    throw new LauncherApkStorageException(new IOException("Unable to hash downloaded launcher APK", e));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(randomAccessFile, th);
                    throw th2;
                }
            }
        } catch (PayloadIntegrityException e2) {
            throw e2;
        } catch (EOFException unused) {
            throw new PayloadIntegrityException("downloaded payload is not an APK ZIP");
        } catch (IOException e3) {
            throw new LauncherApkStorageException(new IOException("Unable to inspect downloaded launcher APK", e3));
        }
    }

    static final CharSequence verifyCompletedPayload$lambda$2(byte b) {
        String num = Integer.toString(b & 255, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        return StringsKt.padStart(num, 2, '0');
    }

    private final void saveResumeMetadata(File file, LauncherApkResumeMetadata launcherApkResumeMetadata) {
        try {
            this.resumeStore.save(file, launcherApkResumeMetadata);
        } catch (IOException e) {
            throw new LauncherApkStorageException(e);
        }
    }

    private final void syncOutput(RandomAccessFile randomAccessFile) {
        try {
            randomAccessFile.getFD().sync();
        } catch (IOException e) {
            throw new LauncherApkStorageException(new IOException("Unable to sync partial launcher APK", e));
        }
    }

    private final void ensureTransferActive(Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            throw new CancellationException("Launcher APK download cancelled");
        }
    }

    public final ValidatedRequest validateRequest(LauncherApkDownloadRequest launcherApkDownloadRequest) {
        String str;
        Boolean m9987constructorimpl;
        String obj;
        HttpUrl parse = HttpUrl.Companion.parse(launcherApkDownloadRequest.getUrl());
        if (parse == null) {
            return null;
        }
        Long expectedSizeBytes = launcherApkDownloadRequest.getExpectedSizeBytes();
        if (expectedSizeBytes != null) {
            long j = this.maxApkBytes;
            long longValue = expectedSizeBytes.longValue();
            if (1 > longValue || longValue > j) {
                return null;
            }
        }
        String expectedSha256 = launcherApkDownloadRequest.getExpectedSha256();
        if (expectedSha256 == null || (obj = StringsKt.trim((CharSequence) expectedSha256).toString()) == null) {
            str = null;
        } else {
            String lowerCase = obj.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = lowerCase;
        }
        if (str == null || SHA256_REGEX.matches(str)) {
            File absoluteFile = launcherApkDownloadRequest.getDestination().getAbsoluteFile();
            try {
                File parentFile = absoluteFile.getParentFile();
                if (parentFile != null) {
                    File canonicalFile = parentFile.getCanonicalFile();
                    if (canonicalFile != null) {
                        File file = new File(canonicalFile, absoluteFile.getName());
                        if (absoluteFile.exists()) {
                            try {
                                Result.Companion companion = Result.Companion;
                                LauncherApkDownloader launcherApkDownloader = this;
                                m9987constructorimpl = Result.m9987constructorimpl(Boolean.valueOf(!Intrinsics.areEqual(absoluteFile.getCanonicalPath(), file.getAbsolutePath())));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                                m9987constructorimpl = true;
                            }
                            if (((Boolean) m9987constructorimpl).booleanValue()) {
                                return null;
                            }
                        }
                        File parentFile2 = file.getParentFile();
                        if (parentFile2 == null) {
                            return null;
                        }
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.isBlank(name) && !file.isDirectory()) {
                            File file2 = new File(parentFile2, file.getName() + PARTIAL_SUFFIX);
                            String path = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            return new ValidatedRequest(parse, file, file2, expectedSizeBytes, str, path);
                        }
                    }
                }
            } catch (IOException unused) {
            }
            return null;
        }
        return null;
    }

    public final LauncherApkDownloadError invalidRequestError(LauncherApkDownloadRequest launcherApkDownloadRequest) {
        String str;
        if (HttpUrl.Companion.parse(launcherApkDownloadRequest.getUrl()) == null) {
            str = "launcher APK URL is invalid";
        } else if (launcherApkDownloadRequest.getExpectedSizeBytes() != null && launcherApkDownloadRequest.getExpectedSizeBytes().longValue() <= 0) {
            str = "expected APK size must be positive";
        } else if (launcherApkDownloadRequest.getExpectedSizeBytes() != null && launcherApkDownloadRequest.getExpectedSizeBytes().longValue() > this.maxApkBytes) {
            str = "expected APK size exceeds the configured limit";
        } else if (launcherApkDownloadRequest.getExpectedSha256() != null && !SHA256_REGEX.matches(StringsKt.trim((CharSequence) launcherApkDownloadRequest.getExpectedSha256()).toString())) {
            str = "expected APK SHA-256 must contain 64 hexadecimal characters";
        } else {
            str = "launcher APK destination is invalid";
        }
        return new LauncherApkDownloadError.InvalidRequest(str);
    }

    public final void discardNonResumablePartialQuietly(ValidatedRequest validatedRequest) {
        LauncherApkResumeMetadata load = this.resumeStore.load(validatedRequest.getPartialFile());
        if (load == null || !load.matches(validatedRequest.getSourceUrl().toString(), validatedRequest.getExpectedSizeBytes(), validatedRequest.getExpectedSha256()) || load.getCommittedBytes() <= 0 || !validatedRequest.getPartialFile().isFile() || validatedRequest.getPartialFile().length() < load.getCommittedBytes()) {
            discardArtifactsQuietly(validatedRequest.getPartialFile());
        }
    }

    private final void discardArtifacts(File file) {
        this.resumeStore.delete(file);
        if (file.exists() && !file.delete()) {
            throw new IOException("Unable to delete partial launcher APK");
        }
    }

    private final void discardArtifactsQuietly(File file) {
        try {
            Result.Companion companion = Result.Companion;
            LauncherApkDownloader launcherApkDownloader = this;
            discardArtifacts(file);
            Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void ensureParentDirectory(File file) {
        if ((!file.exists() && !file.mkdirs()) || !file.isDirectory()) {
            throw new IOException("Unable to create launcher APK destination directory");
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isSymbolicLink(java.io.File r4) {
        /*
            r3 = this;
            r0 = 1
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L36
            com.arizona.launcher.updater.apk.LauncherApkDownloader r3 = (com.arizona.launcher.updater.apk.LauncherApkDownloader) r3     // Catch: java.lang.Throwable -> L36
            java.io.File r3 = r4.getParentFile()     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L2c
            java.io.File r3 = r3.getCanonicalFile()     // Catch: java.lang.Throwable -> L36
            if (r3 != 0) goto L12
            goto L2c
        L12:
            java.lang.String r1 = r4.getCanonicalPath()     // Catch: java.lang.Throwable -> L36
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L36
            java.lang.String r4 = r4.getName()     // Catch: java.lang.Throwable -> L36
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L36
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)     // Catch: java.lang.Throwable -> L36
            if (r3 != 0) goto L2a
            goto L2c
        L2a:
            r3 = 0
            goto L2d
        L2c:
            r3 = r0
        L2d:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r3 = kotlin.Result.m9987constructorimpl(r3)     // Catch: java.lang.Throwable -> L36
            goto L41
        L36:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m9987constructorimpl(r3)
        L41:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            boolean r0 = kotlin.Result.m9993isFailureimpl(r3)
            if (r0 == 0) goto L4c
            r3 = r4
        L4c:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.apk.LauncherApkDownloader.isSymbolicLink(java.io.File):boolean");
    }

    private final AttemptOutcome.Failed toHttpFailure(Response response) {
        int code;
        return new AttemptOutcome.Failed(new LauncherApkDownloadError.HttpStatus(response.code()), response.code() == 408 || response.code() == 425 || response.code() == 429 || (500 <= (code = response.code()) && code < 600), false);
    }

    private final AttemptOutcome.Failed invalidResume(String str) {
        return new AttemptOutcome.Failed(new LauncherApkDownloadError.Integrity(str), true, true);
    }

    private final ResumeValidator resumeValidator(Response response) {
        String str;
        String header$default = Response.header$default(response, "ETag", null, 2, null);
        String obj = header$default != null ? StringsKt.trim((CharSequence) header$default).toString() : null;
        if (obj != null) {
            String str2 = obj;
            if (StringsKt.startsWith$default((CharSequence) str2, '\"', false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str2, '\"', false, 2, (Object) null) && !StringsKt.startsWith(obj, "W/", true)) {
                return new ResumeValidator(LauncherApkValidatorKind.STRONG_ETAG, obj);
            }
        }
        String header$default2 = Response.header$default(response, "Last-Modified", null, 2, null);
        if (header$default2 == null || (str = StringsKt.trim((CharSequence) header$default2).toString()) == null || str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            return new ResumeValidator(LauncherApkValidatorKind.LAST_MODIFIED, str);
        }
        return null;
    }

    private final String validatorValue(Response response, LauncherApkValidatorKind launcherApkValidatorKind) {
        String obj;
        String obj2;
        int i = WhenMappings.$EnumSwitchMapping$0[launcherApkValidatorKind.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String header$default = Response.header$default(response, "Last-Modified", null, 2, null);
            if (header$default == null || (obj2 = StringsKt.trim((CharSequence) header$default).toString()) == null || obj2.length() <= 0) {
                return null;
            }
            return obj2;
        }
        String header$default2 = Response.header$default(response, "ETag", null, 2, null);
        if (header$default2 != null && (obj = StringsKt.trim((CharSequence) header$default2).toString()) != null) {
            String str = obj;
            if (StringsKt.startsWith$default((CharSequence) str, '\"', false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str, '\"', false, 2, (Object) null) && !StringsKt.startsWith(obj, "W/", true)) {
                return obj;
            }
        }
        return null;
    }

    private final LauncherApkDownloadError toDownloadError(IOException iOException) {
        String message;
        if ((iOException instanceof SocketTimeoutException) || ((iOException instanceof InterruptedIOException) && (message = iOException.getMessage()) != null && StringsKt.contains((CharSequence) message, (CharSequence) CupGameProtocol.REASON_TIMEOUT, true))) {
            return new LauncherApkDownloadError.Timeout(iOException);
        }
        return new LauncherApkDownloadError.Network(iOException);
    }

    public final AttemptOutcome.Failed toAttemptFailure(IOException iOException) {
        if (iOException instanceof UnsafeLauncherApkUrlException) {
            return new AttemptOutcome.Failed(new LauncherApkDownloadError.UnsafeUrl(((UnsafeLauncherApkUrlException) iOException).getBlockedUrl()), false, false);
        }
        if (iOException instanceof UnsafeLauncherApkHostException) {
            return new AttemptOutcome.Failed(new LauncherApkDownloadError.UnsafeUrl(((UnsafeLauncherApkHostException) iOException).getBlockedHost()), false, false);
        }
        return new AttemptOutcome.Failed(toDownloadError(iOException), true, false);
    }

    private final void notifyProgress(LauncherApkDownloadObserver launcherApkDownloadObserver, LauncherApkProgress launcherApkProgress) {
        try {
            Result.Companion companion = Result.Companion;
            LauncherApkDownloader launcherApkDownloader = this;
            launcherApkDownloadObserver.onProgress(launcherApkProgress);
            Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notifyRetry(LauncherApkDownloadObserver launcherApkDownloadObserver, LauncherApkRetry launcherApkRetry) {
        try {
            Result.Companion companion = Result.Companion;
            LauncherApkDownloader launcherApkDownloader = this;
            launcherApkDownloadObserver.onRetry(launcherApkRetry);
            Result.m9987constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;", "", "Fresh", "Resume", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation$Fresh;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation$Resume;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface PartialPreparation {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ê\u0001\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation$Fresh;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;", "<init>", "()V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Fresh implements PartialPreparation {
            public static final int $stable = 0;
            public static final Fresh INSTANCE = new Fresh();

            private Fresh() {
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation$Resume;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PartialPreparation;", TtmlNode.TAG_METADATA, "Lcom/arizona/launcher/updater/apk/LauncherApkResumeMetadata;", "<init>", "(Lcom/arizona/launcher/updater/apk/LauncherApkResumeMetadata;)V", "getMetadata", "()Lcom/arizona/launcher/updater/apk/LauncherApkResumeMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Resume implements PartialPreparation {
            public static final int $stable = LauncherApkResumeMetadata.$stable;
            private final LauncherApkResumeMetadata metadata;

            public static Resume copy$default(Resume resume, LauncherApkResumeMetadata launcherApkResumeMetadata, int i, Object obj) {
                if ((i & 1) != 0) {
                    launcherApkResumeMetadata = resume.metadata;
                }
                return resume.copy(launcherApkResumeMetadata);
            }

            public final LauncherApkResumeMetadata component1() {
                return this.metadata;
            }

            public final Resume copy(LauncherApkResumeMetadata metadata) {
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                return new Resume(metadata);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Resume) && Intrinsics.areEqual(this.metadata, ((Resume) obj).metadata);
            }

            public int hashCode() {
                return this.metadata.hashCode();
            }

            public String toString() {
                return "Resume(metadata=" + this.metadata + ")";
            }

            public Resume(LauncherApkResumeMetadata metadata) {
                Intrinsics.checkNotNullParameter(metadata, "metadata");
                this.metadata = metadata;
            }

            public final LauncherApkResumeMetadata getMetadata() {
                return this.metadata;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome;", "", "Redirect", "Terminal", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome$Redirect;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome$Terminal;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface HopOutcome {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome$Redirect;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome;", FirebaseAnalytics.Param.LOCATION, "", "<init>", "(Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Redirect implements HopOutcome {
            public static final int $stable = 0;
            private final String location;

            public static Redirect copy$default(Redirect redirect, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = redirect.location;
                }
                return redirect.copy(str);
            }

            public final String component1() {
                return this.location;
            }

            public final Redirect copy(String location) {
                Intrinsics.checkNotNullParameter(location, "location");
                return new Redirect(location);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Redirect) && Intrinsics.areEqual(this.location, ((Redirect) obj).location);
            }

            public int hashCode() {
                return this.location.hashCode();
            }

            public String toString() {
                return "Redirect(location=" + this.location + ")";
            }

            public Redirect(String location) {
                Intrinsics.checkNotNullParameter(location, "location");
                this.location = location;
            }

            public final String getLocation() {
                return this.location;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome$Terminal;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$HopOutcome;", "outcome", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "<init>", "(Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;)V", "getOutcome", "()Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Terminal implements HopOutcome {
            public static final int $stable = 8;
            private final AttemptOutcome outcome;

            public static Terminal copy$default(Terminal terminal, AttemptOutcome attemptOutcome, int i, Object obj) {
                if ((i & 1) != 0) {
                    attemptOutcome = terminal.outcome;
                }
                return terminal.copy(attemptOutcome);
            }

            public final AttemptOutcome component1() {
                return this.outcome;
            }

            public final Terminal copy(AttemptOutcome outcome) {
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                return new Terminal(outcome);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Terminal) && Intrinsics.areEqual(this.outcome, ((Terminal) obj).outcome);
            }

            public int hashCode() {
                return this.outcome.hashCode();
            }

            public String toString() {
                return "Terminal(outcome=" + this.outcome + ")";
            }

            public Terminal(AttemptOutcome outcome) {
                Intrinsics.checkNotNullParameter(outcome, "outcome");
                this.outcome = outcome;
            }

            public final AttemptOutcome getOutcome() {
                return this.outcome;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "", "Completed", "Failed", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome$Completed;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome$Failed;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface AttemptOutcome {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome$Completed;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "totalBytes", "", "resumedFromBytes", "<init>", "(JJ)V", "getTotalBytes", "()J", "getResumedFromBytes", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Completed implements AttemptOutcome {
            public static final int $stable = 0;
            private final long resumedFromBytes;
            private final long totalBytes;

            public static Completed copy$default(Completed completed, long j, long j2, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = completed.totalBytes;
                }
                if ((i & 2) != 0) {
                    j2 = completed.resumedFromBytes;
                }
                return completed.copy(j, j2);
            }

            public final long component1() {
                return this.totalBytes;
            }

            public final long component2() {
                return this.resumedFromBytes;
            }

            public final Completed copy(long j, long j2) {
                return new Completed(j, j2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Completed) {
                    Completed completed = (Completed) obj;
                    return this.totalBytes == completed.totalBytes && this.resumedFromBytes == completed.resumedFromBytes;
                }
                return false;
            }

            public int hashCode() {
                return (Long.hashCode(this.totalBytes) * 31) + Long.hashCode(this.resumedFromBytes);
            }

            public String toString() {
                long j = this.totalBytes;
                return "Completed(totalBytes=" + j + ", resumedFromBytes=" + this.resumedFromBytes + ")";
            }

            public Completed(long j, long j2) {
                this.totalBytes = j;
                this.resumedFromBytes = j2;
            }

            public final long getTotalBytes() {
                return this.totalBytes;
            }

            public final long getResumedFromBytes() {
                return this.resumedFromBytes;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome$Failed;", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$AttemptOutcome;", "error", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloadError;", "retryable", "", "discardArtifacts", "<init>", "(Lcom/arizona/launcher/updater/apk/LauncherApkDownloadError;ZZ)V", "getError", "()Lcom/arizona/launcher/updater/apk/LauncherApkDownloadError;", "getRetryable", "()Z", "getDiscardArtifacts", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Failed implements AttemptOutcome {
            public static final int $stable = 8;
            private final boolean discardArtifacts;
            private final LauncherApkDownloadError error;
            private final boolean retryable;

            public static Failed copy$default(Failed failed, LauncherApkDownloadError launcherApkDownloadError, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    launcherApkDownloadError = failed.error;
                }
                if ((i & 2) != 0) {
                    z = failed.retryable;
                }
                if ((i & 4) != 0) {
                    z2 = failed.discardArtifacts;
                }
                return failed.copy(launcherApkDownloadError, z, z2);
            }

            public final LauncherApkDownloadError component1() {
                return this.error;
            }

            public final boolean component2() {
                return this.retryable;
            }

            public final boolean component3() {
                return this.discardArtifacts;
            }

            public final Failed copy(LauncherApkDownloadError error, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error, z, z2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Failed) {
                    Failed failed = (Failed) obj;
                    return Intrinsics.areEqual(this.error, failed.error) && this.retryable == failed.retryable && this.discardArtifacts == failed.discardArtifacts;
                }
                return false;
            }

            public int hashCode() {
                return (((this.error.hashCode() * 31) + Boolean.hashCode(this.retryable)) * 31) + Boolean.hashCode(this.discardArtifacts);
            }

            public String toString() {
                LauncherApkDownloadError launcherApkDownloadError = this.error;
                boolean z = this.retryable;
                return "Failed(error=" + launcherApkDownloadError + ", retryable=" + z + ", discardArtifacts=" + this.discardArtifacts + ")";
            }

            public Failed(LauncherApkDownloadError error, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
                this.retryable = z;
                this.discardArtifacts = z2;
            }

            public final LauncherApkDownloadError getError() {
                return this.error;
            }

            public final boolean getRetryable() {
                return this.retryable;
            }

            public final boolean getDiscardArtifacts() {
                return this.discardArtifacts;
            }
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JN\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006'"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;", "", "sourceUrl", "Lokhttp3/HttpUrl;", FirebaseAnalytics.Param.DESTINATION, "Ljava/io/File;", "partialFile", "expectedSizeBytes", "", "expectedSha256", "", "destinationKey", "<init>", "(Lokhttp3/HttpUrl;Ljava/io/File;Ljava/io/File;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getSourceUrl", "()Lokhttp3/HttpUrl;", "getDestination", "()Ljava/io/File;", "getPartialFile", "getExpectedSizeBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExpectedSha256", "()Ljava/lang/String;", "getDestinationKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lokhttp3/HttpUrl;Ljava/io/File;Ljava/io/File;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ValidatedRequest;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ValidatedRequest {
        private final File destination;
        private final String destinationKey;
        private final String expectedSha256;
        private final Long expectedSizeBytes;
        private final File partialFile;
        private final HttpUrl sourceUrl;

        public static ValidatedRequest copy$default(ValidatedRequest validatedRequest, HttpUrl httpUrl, File file, File file2, Long l, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                httpUrl = validatedRequest.sourceUrl;
            }
            if ((i & 2) != 0) {
                file = validatedRequest.destination;
            }
            if ((i & 4) != 0) {
                file2 = validatedRequest.partialFile;
            }
            if ((i & 8) != 0) {
                l = validatedRequest.expectedSizeBytes;
            }
            if ((i & 16) != 0) {
                str = validatedRequest.expectedSha256;
            }
            if ((i & 32) != 0) {
                str2 = validatedRequest.destinationKey;
            }
            String str3 = str;
            String str4 = str2;
            return validatedRequest.copy(httpUrl, file, file2, l, str3, str4);
        }

        public final HttpUrl component1() {
            return this.sourceUrl;
        }

        public final File component2() {
            return this.destination;
        }

        public final File component3() {
            return this.partialFile;
        }

        public final Long component4() {
            return this.expectedSizeBytes;
        }

        public final String component5() {
            return this.expectedSha256;
        }

        public final String component6() {
            return this.destinationKey;
        }

        public final ValidatedRequest copy(HttpUrl sourceUrl, File destination, File partialFile, Long l, String str, String destinationKey) {
            Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(partialFile, "partialFile");
            Intrinsics.checkNotNullParameter(destinationKey, "destinationKey");
            return new ValidatedRequest(sourceUrl, destination, partialFile, l, str, destinationKey);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ValidatedRequest) {
                ValidatedRequest validatedRequest = (ValidatedRequest) obj;
                return Intrinsics.areEqual(this.sourceUrl, validatedRequest.sourceUrl) && Intrinsics.areEqual(this.destination, validatedRequest.destination) && Intrinsics.areEqual(this.partialFile, validatedRequest.partialFile) && Intrinsics.areEqual(this.expectedSizeBytes, validatedRequest.expectedSizeBytes) && Intrinsics.areEqual(this.expectedSha256, validatedRequest.expectedSha256) && Intrinsics.areEqual(this.destinationKey, validatedRequest.destinationKey);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((((this.sourceUrl.hashCode() * 31) + this.destination.hashCode()) * 31) + this.partialFile.hashCode()) * 31;
            Long l = this.expectedSizeBytes;
            int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.expectedSha256;
            return ((hashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.destinationKey.hashCode();
        }

        public String toString() {
            HttpUrl httpUrl = this.sourceUrl;
            File file = this.destination;
            File file2 = this.partialFile;
            Long l = this.expectedSizeBytes;
            String str = this.expectedSha256;
            return "ValidatedRequest(sourceUrl=" + httpUrl + ", destination=" + file + ", partialFile=" + file2 + ", expectedSizeBytes=" + l + ", expectedSha256=" + str + ", destinationKey=" + this.destinationKey + ")";
        }

        public ValidatedRequest(HttpUrl sourceUrl, File destination, File partialFile, Long l, String str, String destinationKey) {
            Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(partialFile, "partialFile");
            Intrinsics.checkNotNullParameter(destinationKey, "destinationKey");
            this.sourceUrl = sourceUrl;
            this.destination = destination;
            this.partialFile = partialFile;
            this.expectedSizeBytes = l;
            this.expectedSha256 = str;
            this.destinationKey = destinationKey;
        }

        public final HttpUrl getSourceUrl() {
            return this.sourceUrl;
        }

        public final File getDestination() {
            return this.destination;
        }

        public final File getPartialFile() {
            return this.partialFile;
        }

        public final Long getExpectedSizeBytes() {
            return this.expectedSizeBytes;
        }

        public final String getExpectedSha256() {
            return this.expectedSha256;
        }

        public final String getDestinationKey() {
            return this.destinationKey;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ResumeValidator;", "", "kind", "Lcom/arizona/launcher/updater/apk/LauncherApkValidatorKind;", "value", "", "<init>", "(Lcom/arizona/launcher/updater/apk/LauncherApkValidatorKind;Ljava/lang/String;)V", "getKind", "()Lcom/arizona/launcher/updater/apk/LauncherApkValidatorKind;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ResumeValidator {
        private final LauncherApkValidatorKind kind;
        private final String value;

        public static ResumeValidator copy$default(ResumeValidator resumeValidator, LauncherApkValidatorKind launcherApkValidatorKind, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                launcherApkValidatorKind = resumeValidator.kind;
            }
            if ((i & 2) != 0) {
                str = resumeValidator.value;
            }
            return resumeValidator.copy(launcherApkValidatorKind, str);
        }

        public final LauncherApkValidatorKind component1() {
            return this.kind;
        }

        public final String component2() {
            return this.value;
        }

        public final ResumeValidator copy(LauncherApkValidatorKind kind, String value) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(value, "value");
            return new ResumeValidator(kind, value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResumeValidator) {
                ResumeValidator resumeValidator = (ResumeValidator) obj;
                return this.kind == resumeValidator.kind && Intrinsics.areEqual(this.value, resumeValidator.value);
            }
            return false;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + this.value.hashCode();
        }

        public String toString() {
            LauncherApkValidatorKind launcherApkValidatorKind = this.kind;
            return "ResumeValidator(kind=" + launcherApkValidatorKind + ", value=" + this.value + ")";
        }

        public ResumeValidator(LauncherApkValidatorKind kind, String value) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(value, "value");
            this.kind = kind;
            this.value = value;
        }

        public final LauncherApkValidatorKind getKind() {
            return this.kind;
        }

        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ParsedContentRange;", "", TtmlNode.START, "", TtmlNode.END, UpdateServiceContract.BundleKey.TOTAL, "<init>", "(JJJ)V", "getStart", "()J", "getEnd", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class ParsedContentRange {
        private final long end;
        private final long start;
        private final long total;

        public static ParsedContentRange copy$default(ParsedContentRange parsedContentRange, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = parsedContentRange.start;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = parsedContentRange.end;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = parsedContentRange.total;
            }
            return parsedContentRange.copy(j4, j5, j3);
        }

        public final long component1() {
            return this.start;
        }

        public final long component2() {
            return this.end;
        }

        public final long component3() {
            return this.total;
        }

        public final ParsedContentRange copy(long j, long j2, long j3) {
            return new ParsedContentRange(j, j2, j3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ParsedContentRange) {
                ParsedContentRange parsedContentRange = (ParsedContentRange) obj;
                return this.start == parsedContentRange.start && this.end == parsedContentRange.end && this.total == parsedContentRange.total;
            }
            return false;
        }

        public int hashCode() {
            return (((Long.hashCode(this.start) * 31) + Long.hashCode(this.end)) * 31) + Long.hashCode(this.total);
        }

        public String toString() {
            long j = this.start;
            long j2 = this.end;
            return "ParsedContentRange(start=" + j + ", end=" + j2 + ", total=" + this.total + ")";
        }

        public ParsedContentRange(long j, long j2, long j3) {
            this.start = j;
            this.end = j2;
            this.total = j3;
        }

        public final long getStart() {
            return this.start;
        }

        public final long getEnd() {
            return this.end;
        }

        public final long getTotal() {
            return this.total;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$PayloadIntegrityException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class PayloadIntegrityException extends IOException {
        public PayloadIntegrityException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$LauncherApkStorageException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "ioCause", "Ljava/io/IOException;", "<init>", "(Ljava/io/IOException;)V", "getIoCause", "()Ljava/io/IOException;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class LauncherApkStorageException extends RuntimeException {
        private final IOException ioCause;

        public final IOException getIoCause() {
            return this.ioCause;
        }

        public LauncherApkStorageException(IOException ioCause) {
            super(ioCause);
            Intrinsics.checkNotNullParameter(ioCause, "ioCause");
            this.ioCause = ioCause;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$LauncherApkNetworkException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "ioCause", "Ljava/io/IOException;", "<init>", "(Ljava/io/IOException;)V", "getIoCause", "()Ljava/io/IOException;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class LauncherApkNetworkException extends RuntimeException {
        private final IOException ioCause;

        public final IOException getIoCause() {
            return this.ioCause;
        }

        public LauncherApkNetworkException(IOException ioCause) {
            super(ioCause);
            Intrinsics.checkNotNullParameter(ioCause, "ioCause");
            this.ioCause = ioCause;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$Companion;", "", "<init>", "()V", "DEFAULT_MAX_REDIRECTS", "", "DEFAULT_MAX_APK_BYTES", "", "DEFAULT_CHECKPOINT_BYTES", "READ_BUFFER_BYTES", "PARTIAL_SUFFIX", "", "HTTP_OK", "HTTP_PARTIAL", "HTTP_RANGE_NOT_SATISFIABLE", "HEADER_ACCEPT_ENCODING", "ACCEPT_ENCODING_IDENTITY", "HEADER_CACHE_CONTROL", "CACHE_CONTROL_NO_CACHE", "HEADER_CONTENT_ENCODING", "HEADER_CONTENT_RANGE", "HEADER_ETAG", "HEADER_IF_RANGE", "HEADER_LAST_MODIFIED", "HEADER_LOCATION", "HEADER_RANGE", "REDIRECT_STATUSES", "", "getREDIRECT_STATUSES", "()Ljava/util/Set;", "SHA256_REGEX", "Lkotlin/text/Regex;", "getSHA256_REGEX", "()Lkotlin/text/Regex;", "CONTENT_RANGE_REGEX", "getCONTENT_RANGE_REGEX", "APK_ZIP_MAGIC", "", "getAPK_ZIP_MAGIC", "()[B", "parseContentRange", "Lcom/arizona/launcher/updater/apk/LauncherApkDownloader$ParsedContentRange;", "value", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<Integer> getREDIRECT_STATUSES() {
            return LauncherApkDownloader.REDIRECT_STATUSES;
        }

        public final Regex getSHA256_REGEX() {
            return LauncherApkDownloader.SHA256_REGEX;
        }

        public final Regex getCONTENT_RANGE_REGEX() {
            return LauncherApkDownloader.CONTENT_RANGE_REGEX;
        }

        public final byte[] getAPK_ZIP_MAGIC() {
            return LauncherApkDownloader.APK_ZIP_MAGIC;
        }

        public final ParsedContentRange parseContentRange(String value) {
            Long longOrNull;
            Intrinsics.checkNotNullParameter(value, "value");
            MatchResult matchEntire = getCONTENT_RANGE_REGEX().matchEntire(StringsKt.trim((CharSequence) value).toString());
            if (matchEntire != null && (longOrNull = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(1))) != null) {
                long longValue = longOrNull.longValue();
                Long longOrNull2 = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(2));
                if (longOrNull2 != null) {
                    long longValue2 = longOrNull2.longValue();
                    Long longOrNull3 = StringsKt.toLongOrNull(matchEntire.getGroupValues().get(3));
                    if (longOrNull3 != null) {
                        long longValue3 = longOrNull3.longValue();
                        if (longValue >= 0 && longValue2 >= longValue && longValue3 > longValue2) {
                            return new ParsedContentRange(longValue, longValue2, longValue3);
                        }
                    }
                }
            }
            return null;
        }
    }
}
