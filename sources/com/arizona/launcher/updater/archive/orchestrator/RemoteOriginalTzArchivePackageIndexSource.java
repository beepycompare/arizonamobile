package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata;
import com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata;
import com.arizona.launcher.updater.archive.range.RemoteZipEntry;
import com.arizona.launcher.updater.archive.range.RemoteZipIndexParser;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0013"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/RemoteOriginalTzArchivePackageIndexSource;", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexSource;", "byteRangeSource", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;", "parser", "Lcom/arizona/launcher/updater/archive/range/RemoteZipIndexParser;", "allowInsecureLoopback", "", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;Lcom/arizona/launcher/updater/archive/range/RemoteZipIndexParser;Z)V", "fetcher", "Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetcher;", "read", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexResult;", "packageDescriptor", "Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;", "serverBaseUrl", "", "(Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RemoteOriginalTzArchivePackageIndexSource implements OriginalTzArchivePackageIndexSource {
    public static final int $stable = RemoteZipIndexFetcher.$stable;
    private final boolean allowInsecureLoopback;
    private final ArchiveByteRangeSource byteRangeSource;
    private final RemoteZipIndexFetcher fetcher;

    public RemoteOriginalTzArchivePackageIndexSource(ArchiveByteRangeSource byteRangeSource, RemoteZipIndexParser parser, boolean z) {
        Intrinsics.checkNotNullParameter(byteRangeSource, "byteRangeSource");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.byteRangeSource = byteRangeSource;
        this.allowInsecureLoopback = z;
        this.fetcher = new RemoteZipIndexFetcher(byteRangeSource, parser);
    }

    public RemoteOriginalTzArchivePackageIndexSource(ArchiveByteRangeSource archiveByteRangeSource, RemoteZipIndexParser remoteZipIndexParser, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(archiveByteRangeSource, (i & 2) != 0 ? new RemoteZipIndexParser(null, 1, null) : remoteZipIndexParser, (i & 4) != 0 ? false : z);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object read(com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor r13, java.lang.String r14, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult> r15) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.RemoteOriginalTzArchivePackageIndexSource.read(com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final boolean read$lambda$0(RemoteZipEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isDirectory();
    }

    static final ArchiveEntryMetadata read$lambda$1(RemoteZipEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new ArchiveEntryMetadata(entry.getPath(), entry.getSize(), entry.getCrc32());
    }

    public static final boolean read$lambda$2$1(RemoteZipEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return entry.isDirectory();
    }

    public static final ArchiveResolvedZipFileMetadata read$lambda$2$2(RemoteZipEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new ArchiveResolvedZipFileMetadata(entry.getPath(), entry.getSize(), entry.getCrc32(), entry.getCompressedSize(), entry.getLocalHeaderOffset());
    }
}
