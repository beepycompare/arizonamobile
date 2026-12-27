package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver", f = "ArchiveManifestResolver.kt", i = {0, 0, 0, 0, 0}, l = {163}, m = "resolveOriginalTz", n = {"descriptor", "serverBaseUrl", "loadedState", "outcome", "startedAt"}, nl = {164}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
final class ArchiveManifestResolver$resolveOriginalTz$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final ArchiveManifestResolver this$0;

    ArchiveManifestResolver$resolveOriginalTz$1(ArchiveManifestResolver archiveManifestResolver, Continuation<? super ArchiveManifestResolver$resolveOriginalTz$1> continuation) {
        super(continuation);
        this.this$0 = archiveManifestResolver;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object resolveOriginalTz;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        resolveOriginalTz = this.this$0.resolveOriginalTz(null, null, null, this);
        return resolveOriginalTz;
    }
}
