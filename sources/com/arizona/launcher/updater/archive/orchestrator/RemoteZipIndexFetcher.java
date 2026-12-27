package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.download.ArchiveResumableHttpEngine;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeResult;
import com.arizona.launcher.updater.archive.orchestrator.RemoteZipIndexFetchResult;
import com.arizona.launcher.updater.archive.range.RemoteZipIndexParser;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0002J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0018"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetcher;", "", "byteRangeSource", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;", "parser", "Lcom/arizona/launcher/updater/archive/range/RemoteZipIndexParser;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;Lcom/arizona/launcher/updater/archive/range/RemoteZipIndexParser;)V", RemoteConfigComponent.FETCH_FILE_NAME, "Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetchResult;", "packageId", "", "archiveUrl", "archiveSize", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toIndexFailure", "Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetchResult$Failure;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeResult$Failure;", "networkBytes", "addFetched", UpdateServiceContract.BundleKey.CURRENT, "extra", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RemoteZipIndexFetcher {
    @Deprecated
    public static final long ZIP_EOCD_TAIL_BYTES = 65557;
    private final ArchiveByteRangeSource byteRangeSource;
    private final RemoteZipIndexParser parser;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = RemoteZipIndexParser.$stable;

    public RemoteZipIndexFetcher(ArchiveByteRangeSource byteRangeSource, RemoteZipIndexParser parser) {
        Intrinsics.checkNotNullParameter(byteRangeSource, "byteRangeSource");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.byteRangeSource = byteRangeSource;
        this.parser = parser;
    }

    public RemoteZipIndexFetcher(ArchiveByteRangeSource archiveByteRangeSource, RemoteZipIndexParser remoteZipIndexParser, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(archiveByteRangeSource, (i & 2) != 0 ? new RemoteZipIndexParser(null, 1, null) : remoteZipIndexParser);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetch(java.lang.String r35, java.lang.String r36, long r37, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.RemoteZipIndexFetchResult> r39) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.RemoteZipIndexFetcher.fetch(java.lang.String, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static RemoteZipIndexFetchResult.Failure toIndexFailure$default(RemoteZipIndexFetcher remoteZipIndexFetcher, ArchiveByteRangeResult.Failure failure, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return remoteZipIndexFetcher.toIndexFailure(failure, j);
    }

    private final RemoteZipIndexFetchResult.Failure toIndexFailure(ArchiveByteRangeResult.Failure failure, long j) {
        ArchiveManifestResolutionErrorCode archiveManifestResolutionErrorCode;
        if (failure.getCode() == ArchiveByteRangeErrorCode.HTTP_STATUS && CollectionsKt.contains(SetsKt.setOf((Object[]) new Integer[]{200, Integer.valueOf((int) ArchiveResumableHttpEngine.HTTP_PRECONDITION_FAILED), 416}), failure.getHttpStatus())) {
            archiveManifestResolutionErrorCode = ArchiveManifestResolutionErrorCode.REMOTE_REPRESENTATION_CHANGED;
        } else {
            archiveManifestResolutionErrorCode = ArchiveManifestResolutionErrorCode.REMOTE_INDEX_UNAVAILABLE;
        }
        String[] strArr = new String[3];
        strArr[0] = failure.getCode().name();
        Integer httpStatus = failure.getHttpStatus();
        strArr[1] = httpStatus != null ? String.valueOf(httpStatus.intValue()) : null;
        strArr[2] = failure.getDetail();
        return new RemoteZipIndexFetchResult.Failure(archiveManifestResolutionErrorCode, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.PROCESS_POSTFIX_DELIMITER, null, null, 0, null, null, 62, null), j);
    }

    private final long addFetched(long j, long j2) {
        try {
            return Math.addExact(j, j2);
        } catch (ArithmeticException unused) {
            return Long.MAX_VALUE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetcher$Companion;", "", "<init>", "()V", "ZIP_EOCD_TAIL_BYTES", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
