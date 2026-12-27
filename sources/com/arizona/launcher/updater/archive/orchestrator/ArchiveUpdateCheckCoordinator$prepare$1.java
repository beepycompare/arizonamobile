package com.arizona.launcher.updater.archive.orchestrator;

import androidx.media3.container.MdtaMetadataEntry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator", f = "ArchiveUpdateCheckCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {61, 72}, m = "prepare", n = {"response", "selectedGpu", "serverBaseUrl", "bootstrapPrefetcher", "allowCleanBootstrap", "metadataAuditValidatedForFinalization", "response", "selectedGpu", "serverBaseUrl", "bootstrapPrefetcher", "stage", "allowCleanBootstrap", "metadataAuditValidatedForFinalization"}, nl = {60, MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1"}, v = 2)
final class ArchiveUpdateCheckCoordinator$prepare$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    boolean Z$1;
    int label;
    Object result;
    final ArchiveUpdateCheckCoordinator this$0;

    ArchiveUpdateCheckCoordinator$prepare$1(ArchiveUpdateCheckCoordinator archiveUpdateCheckCoordinator, Continuation<? super ArchiveUpdateCheckCoordinator$prepare$1> continuation) {
        super(continuation);
        this.this$0 = archiveUpdateCheckCoordinator;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.prepare(null, null, null, false, null, false, this);
    }
}
