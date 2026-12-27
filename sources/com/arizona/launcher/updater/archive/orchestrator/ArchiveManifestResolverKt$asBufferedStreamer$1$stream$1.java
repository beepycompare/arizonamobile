package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolverKt$asBufferedStreamer$1", f = "ArchiveManifestResolver.kt", i = {0, 0}, l = {476}, m = "stream", n = {"request", "consumer"}, nl = {477}, s = {"L$0", "L$1"}, v = 2)
final class ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ArchiveManifestResolverKt$asBufferedStreamer$1 this$0;

    ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1(ArchiveManifestResolverKt$asBufferedStreamer$1 archiveManifestResolverKt$asBufferedStreamer$1, Continuation<? super ArchiveManifestResolverKt$asBufferedStreamer$1$stream$1> continuation) {
        super(continuation);
        this.this$0 = archiveManifestResolverKt$asBufferedStreamer$1;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.stream(null, null, this);
    }
}
