package com.arizona.launcher.updater.archive.orchestrator;

import android.content.Context;
import androidx.compose.runtime.ComposerKt;
import com.arizona.launcher.DownloadRetryConfig;
import com.arizona.launcher.DownloadRetryPolicy;
import com.arizona.launcher.updater.archive.download.AndroidArchiveNetworkMonitor;
import com.arizona.launcher.updater.archive.download.ArchiveDownloadRequest;
import com.arizona.launcher.updater.archive.download.ArchivePackageDownloadResult;
import com.arizona.launcher.updater.archive.download.ArchivePackageDownloader;
import com.arizona.launcher.updater.archive.download.FileArchiveDownloadResumeStore;
import com.arizona.launcher.updater.archive.io.AndroidArchiveDirectoryCreator;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveBootstrapPrefetcher;", "", "downloadRoot", "Ljava/io/File;", "allowInsecureLoopback", "", "download", "Lkotlin/Function2;", "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadRequest;", "Lkotlin/coroutines/Continuation;", "Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloadResult;", "<init>", "(Ljava/io/File;ZLkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "prefetch", "", "packages", "", "Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;", "serverBaseUrl", "", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveBootstrapPrefetcher {
    private final boolean allowInsecureLoopback;
    private final Function2<ArchiveDownloadRequest, Continuation<? super ArchivePackageDownloadResult>, Object> download;
    private final File downloadRoot;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ArchiveBootstrapPrefetcher(File downloadRoot, boolean z, Function2<? super ArchiveDownloadRequest, ? super Continuation<? super ArchivePackageDownloadResult>, ? extends Object> download) {
        Intrinsics.checkNotNullParameter(downloadRoot, "downloadRoot");
        Intrinsics.checkNotNullParameter(download, "download");
        this.downloadRoot = downloadRoot;
        this.allowInsecureLoopback = z;
        this.download = download;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prefetch(java.util.List<com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor> r22, java.lang.String r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveBootstrapPrefetcher.prefetch(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveBootstrapPrefetcher$Companion;", "", "<init>", "()V", "forAndroid", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveBootstrapPrefetcher;", "context", "Landroid/content/Context;", "retryEnabled", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ArchiveBootstrapPrefetcher forAndroid(Context context, boolean z) {
            File downloadRoot;
            Intrinsics.checkNotNullParameter(context, "context");
            ArchiveUpdaterStorageRoots resolve = ArchiveDownloadRootResolver.Companion.getProcess().resolve(context, ArchiveUpdaterStorageScope.BASE);
            if (resolve == null || (downloadRoot = resolve.getDownloadRoot()) == null) {
                return null;
            }
            return new ArchiveBootstrapPrefetcher(downloadRoot, false, new ArchiveBootstrapPrefetcher$Companion$forAndroid$1(new ArchivePackageDownloader(new DownloadRetryPolicy(new DownloadRetryConfig(z, 0, 0L, 0L, 14, null), null, 2, null), new AndroidArchiveNetworkMonitor(context), 0L, null, false, FileArchiveDownloadResumeStore.Companion.forAndroid(), null, 0L, AndroidArchiveDirectoryCreator.INSTANCE, ComposerKt.providerMapsKey, null)));
        }
    }
}
