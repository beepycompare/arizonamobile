package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.OkHttpArchiveByteRangeSource", f = "ArchiveManifestResolver.kt", i = {0, 0, 0, 0, 0, 0}, l = {519}, m = "stream", n = {"request", "consumer", "bodyStarted", "wrappedConsumer", "bodyHasStarted", "rangeLength"}, nl = {518}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0"}, v = 2)
final class OkHttpArchiveByteRangeSource$stream$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final OkHttpArchiveByteRangeSource this$0;

    OkHttpArchiveByteRangeSource$stream$1(OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource, Continuation<? super OkHttpArchiveByteRangeSource$stream$1> continuation) {
        super(continuation);
        this.this$0 = okHttpArchiveByteRangeSource;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.stream(null, null, this);
    }
}
