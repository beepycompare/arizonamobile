package com.arizona.launcher.updater.archive.download;

import com.arizona.launcher.DownloadFailureClassifier;
import com.arizona.launcher.DownloadFailureDetails;
import com.arizona.launcher.DownloadFailureKind;
import com.arizona.launcher.DownloadRetryPolicy;
import com.arizona.launcher.updater.archive.download.ArchiveDownloadListener;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator;
import com.arizona.launcher.updater.archive.io.JvmArchiveDirectoryCreator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.stats.CodePackage;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ2\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u000b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020$0#H\u0082@¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0012\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000¨\u0006."}, d2 = {"Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloader;", "", "retryPolicy", "Lcom/arizona/launcher/DownloadRetryPolicy;", "networkMonitor", "Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;", "networkReconnectTimeoutMs", "", "blockingTaskDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "allowInsecureLoopback", "", "resumeStore", "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadResumeStore;", "httpClient", "Lokhttp3/OkHttpClient;", "forceEveryBytes", "directoryCreator", "Lcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;", "<init>", "(Lcom/arizona/launcher/DownloadRetryPolicy;Lcom/arizona/launcher/updater/archive/download/ArchiveNetworkMonitor;JLkotlinx/coroutines/CoroutineDispatcher;ZLcom/arizona/launcher/updater/archive/download/ArchiveDownloadResumeStore;Lokhttp3/OkHttpClient;JLcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;)V", "client", "engine", "Lcom/arizona/launcher/updater/archive/download/ArchiveResumableHttpEngine;", "download", "Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloadResult;", "request", "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadRequest;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadListener;", "(Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadRequest;Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAttempt", "Lcom/arizona/launcher/updater/archive/download/ArchiveResumableHttpEngine$AttemptResult;", "allowInvalidResumeReset", "progress", "Lkotlin/Function1;", "", "(Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadRequest;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "classifyFailure", "Lcom/arizona/launcher/DownloadFailureDetails;", "attempt", "Lcom/arizona/launcher/updater/archive/download/ArchiveResumableHttpEngine$AttemptResult$Failed;", "hasSecurityCause", "cause", "", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchivePackageDownloader {
    @Deprecated
    public static final long BUSY_RETRY_DELAY_MS = 500;
    @Deprecated
    public static final long DEFAULT_FORCE_EVERY_BYTES = 262144;
    @Deprecated
    public static final int MAX_BUSY_RETRIES = 3;
    @Deprecated
    public static final int MAX_CAUSE_DEPTH = 8;
    @Deprecated
    public static final long MAX_UNSIGNED_CRC32 = 4294967295L;
    private final boolean allowInsecureLoopback;
    private final CoroutineDispatcher blockingTaskDispatcher;
    private final OkHttpClient client;
    private final ArchiveDirectoryCreator directoryCreator;
    private final ArchiveResumableHttpEngine engine;
    private final ArchiveNetworkMonitor networkMonitor;
    private final long networkReconnectTimeoutMs;
    private final ArchiveDownloadResumeStore resumeStore;
    private final DownloadRetryPolicy retryPolicy;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ArchivePackageDownloader(DownloadRetryPolicy retryPolicy, ArchiveNetworkMonitor networkMonitor, long j, CoroutineDispatcher blockingTaskDispatcher, boolean z, ArchiveDownloadResumeStore resumeStore, OkHttpClient httpClient, long j2, ArchiveDirectoryCreator directoryCreator) {
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(blockingTaskDispatcher, "blockingTaskDispatcher");
        Intrinsics.checkNotNullParameter(resumeStore, "resumeStore");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(directoryCreator, "directoryCreator");
        this.retryPolicy = retryPolicy;
        this.networkMonitor = networkMonitor;
        this.networkReconnectTimeoutMs = j;
        this.blockingTaskDispatcher = blockingTaskDispatcher;
        this.allowInsecureLoopback = z;
        this.resumeStore = resumeStore;
        this.directoryCreator = directoryCreator;
        OkHttpClient build = httpClient.newBuilder().followRedirects(false).followSslRedirects(false).callTimeout(0L, TimeUnit.MILLISECONDS).dns(new SafeArchiveDns(httpClient.dns(), z)).build();
        this.client = build;
        this.engine = new ArchiveResumableHttpEngine(build, resumeStore, z, j2, 0L, directoryCreator, 16, null);
    }

    public ArchivePackageDownloader(DownloadRetryPolicy downloadRetryPolicy, ArchiveNetworkMonitor archiveNetworkMonitor, long j, CoroutineDispatcher coroutineDispatcher, boolean z, ArchiveDownloadResumeStore archiveDownloadResumeStore, OkHttpClient okHttpClient, long j2, ArchiveDirectoryCreator archiveDirectoryCreator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(downloadRetryPolicy, archiveNetworkMonitor, (i & 4) != 0 ? 30000L : j, (i & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher, (i & 16) != 0 ? false : z, (i & 32) != 0 ? new FileArchiveDownloadResumeStore(null, null, 3, null) : archiveDownloadResumeStore, (i & 64) != 0 ? Companion.defaultHttpClient() : okHttpClient, (i & 128) != 0 ? 262144L : j2, (i & 256) != 0 ? JvmArchiveDirectoryCreator.INSTANCE : archiveDirectoryCreator);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object download(com.arizona.launcher.updater.archive.download.ArchiveDownloadRequest r24, com.arizona.launcher.updater.archive.download.ArchiveDownloadListener r25, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.download.ArchivePackageDownloadResult> r26) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.download.ArchivePackageDownloader.download(com.arizona.launcher.updater.archive.download.ArchiveDownloadRequest, com.arizona.launcher.updater.archive.download.ArchiveDownloadListener, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object download$default(ArchivePackageDownloader archivePackageDownloader, ArchiveDownloadRequest archiveDownloadRequest, ArchiveDownloadListener archiveDownloadListener, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            archiveDownloadListener = ArchiveDownloadListener.None.INSTANCE;
        }
        return archivePackageDownloader.download(archiveDownloadRequest, archiveDownloadListener, continuation);
    }

    static final Unit download$lambda$0(Ref.LongRef longRef, ArchiveDownloadListener archiveDownloadListener, ArchiveDownloadRequest archiveDownloadRequest, long j) {
        longRef.element = Math.max(longRef.element, j);
        archiveDownloadListener.onProgress(archiveDownloadRequest.getPackageId(), RangesKt.coerceAtMost(longRef.element, archiveDownloadRequest.getExpectedSize()), archiveDownloadRequest.getExpectedSize());
        return Unit.INSTANCE;
    }

    public final Object runAttempt(final ArchiveDownloadRequest archiveDownloadRequest, final boolean z, final Function1<? super Long, Unit> function1, Continuation<? super ArchiveResumableHttpEngine.AttemptResult> continuation) {
        final ArchiveOwnedDownloadSession archiveOwnedDownloadSession = new ArchiveOwnedDownloadSession();
        return ArchivePackageDownloaderKt.runDrainedOwnedBlockingTask(this.blockingTaskDispatcher, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ArchivePackageDownloader.runAttempt$lambda$0(ArchivePackageDownloader.this, archiveDownloadRequest, archiveOwnedDownloadSession, z, function1, (Function0) obj);
            }
        }, new Function0() {
            @Override
            public final Object invoke() {
                return ArchivePackageDownloader.runAttempt$lambda$1(ArchiveOwnedDownloadSession.this);
            }
        }, continuation);
    }

    static final ArchiveResumableHttpEngine.AttemptResult runAttempt$lambda$0(ArchivePackageDownloader archivePackageDownloader, ArchiveDownloadRequest archiveDownloadRequest, ArchiveOwnedDownloadSession archiveOwnedDownloadSession, boolean z, Function1 function1, Function0 ensureActiveAtTaskStart) {
        Intrinsics.checkNotNullParameter(ensureActiveAtTaskStart, "ensureActiveAtTaskStart");
        return archivePackageDownloader.engine.executeAttempt(archiveDownloadRequest, archiveOwnedDownloadSession, z, ensureActiveAtTaskStart, function1);
    }

    static final Unit runAttempt$lambda$1(ArchiveOwnedDownloadSession archiveOwnedDownloadSession) {
        archiveOwnedDownloadSession.cancel();
        return Unit.INSTANCE;
    }

    private final DownloadFailureDetails classifyFailure(ArchiveResumableHttpEngine.AttemptResult.Failed failed) {
        if (failed.getStorageFailure()) {
            return new DownloadFailureDetails("STORAGE", null, null, 6, null);
        }
        if (hasSecurityCause(failed.getCause())) {
            return new DownloadFailureDetails(CodePackage.SECURITY, null, null, 6, null);
        }
        Integer httpStatus = failed.getHttpStatus();
        if (httpStatus == null) {
            Exception cause = failed.getCause();
            ArchiveHttpResponseException archiveHttpResponseException = cause instanceof ArchiveHttpResponseException ? (ArchiveHttpResponseException) cause : null;
            httpStatus = archiveHttpResponseException != null ? Integer.valueOf(archiveHttpResponseException.getCode()) : null;
        }
        if (httpStatus != null) {
            return new DownloadFailureDetails("HTTP_" + httpStatus, httpStatus, DownloadFailureKind.HTTP);
        }
        return DownloadFailureClassifier.INSTANCE.classify(failed.getCause());
    }

    private final boolean hasSecurityCause(Throwable th) {
        for (int i = 0; i < 8 && th != null; i++) {
            if ((th instanceof ArchiveSecurityException) || (th instanceof ArchiveUnsafeHostException)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloader$Companion;", "", "<init>", "()V", "MAX_BUSY_RETRIES", "", "BUSY_RETRY_DELAY_MS", "", "MAX_UNSIGNED_CRC32", "DEFAULT_FORCE_EVERY_BYTES", "MAX_CAUSE_DEPTH", "defaultHttpClient", "Lokhttp3/OkHttpClient;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OkHttpClient defaultHttpClient() {
            return new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(60L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).retryOnConnectionFailure(true).build();
        }
    }
}
