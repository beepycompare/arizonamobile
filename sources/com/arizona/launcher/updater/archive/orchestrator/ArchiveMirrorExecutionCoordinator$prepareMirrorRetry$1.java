package com.arizona.launcher.updater.archive.orchestrator;

import androidx.media3.extractor.ts.TsExtractor;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator", f = "ArchiveMirrorExecutionCoordinator.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {123, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m = "prepareMirrorRetry", n = {"plan", FishCuttingProtocol.RESULT_FAILURE, "failedServer", "plan", FishCuttingProtocol.RESULT_FAILURE, "failedServer", "remainingBytes"}, nl = {124, -1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0"}, v = 2)
final class ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final ArchiveMirrorExecutionCoordinator this$0;

    ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1(ArchiveMirrorExecutionCoordinator archiveMirrorExecutionCoordinator, Continuation<? super ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1> continuation) {
        super(continuation);
        this.this$0 = archiveMirrorExecutionCoordinator;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object prepareMirrorRetry;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        prepareMirrorRetry = this.this$0.prepareMirrorRetry(null, null, null, this);
        return prepareMirrorRetry;
    }
}
