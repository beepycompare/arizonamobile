package com.arizona.launcher.updater.archive.orchestrator;

import android.util.Log;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.download.ArchiveRemoteNetworkPolicy;
import com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult;
import java.net.URI;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002\u001a\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u001a\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0002\u001a\"\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, d2 = {"asBufferedStreamer", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeStreamer;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;", "indexFailure", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexResult$Failure;", "code", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolutionErrorCode;", UpdateServiceContract.BundleKey.DETAIL, "", "logResolver", "", "message", "logResolverError", "elapsedMs", "", "startedAtNs", "indexHost", "serverBaseUrl", "packageUrl", "resolveArchiveUrl", "allowInsecureLoopback", "", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ArchiveManifestResolverKt {
    public static final ArchiveByteRangeStreamer asBufferedStreamer(ArchiveByteRangeSource archiveByteRangeSource) {
        Intrinsics.checkNotNullParameter(archiveByteRangeSource, "<this>");
        return new ArchiveManifestResolverKt$asBufferedStreamer$1(archiveByteRangeSource);
    }

    public static final OriginalTzArchivePackageIndexResult.Failure indexFailure(ArchiveManifestResolutionErrorCode archiveManifestResolutionErrorCode, String str) {
        return new OriginalTzArchivePackageIndexResult.Failure(archiveManifestResolutionErrorCode, str);
    }

    public static final void logResolver(String str) {
        try {
            Log.i("ArchiveManifestResolver", str);
        } catch (Throwable unused) {
        }
    }

    public static final void logResolverError(String str) {
        try {
            Log.e("ArchiveManifestResolver", str);
        } catch (Throwable unused) {
        }
    }

    public static final long elapsedMs(long j) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j);
    }

    public static final String indexHost(String str, String str2) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(str2);
            if (!uri.isAbsolute()) {
                if (!StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
                    str = str + "/";
                }
                uri = new URI(str).resolve(uri);
            }
            m9987constructorimpl = Result.m9987constructorimpl(uri.getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        String str3 = Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        if (StringsKt.isBlank(str4)) {
            str4 = "unknown";
        }
        return str4;
    }

    public static final String resolveArchiveUrl(String str, String str2, boolean z) {
        Object m9987constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            URI uri = new URI(str2);
            if (!StringsKt.endsWith$default((CharSequence) str, '/', false, 2, (Object) null)) {
                str = str + "/";
            }
            if (!uri.isAbsolute()) {
                uri = new URI(str).resolve(uri);
            }
            String uri2 = uri.toString();
            ArchiveRemoteNetworkPolicy archiveRemoteNetworkPolicy = ArchiveRemoteNetworkPolicy.INSTANCE;
            Intrinsics.checkNotNull(uri2);
            if (!archiveRemoteNetworkPolicy.isAllowedUrl(uri2, z)) {
                uri2 = null;
            }
            m9987constructorimpl = Result.m9987constructorimpl(uri2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
    }
}
