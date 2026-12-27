package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.ArchiveUpdateServiceFlow", f = "ArchiveUpdateServiceFlow.kt", i = {0, 0, 0, 0, 0}, l = {332}, m = "executeArchiveUpdate", n = {"plan", "server", "plannedArchiveDownloadBytesByPackage", "updater", "operationToken"}, nl = {344}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
final class ArchiveUpdateServiceFlow$executeArchiveUpdate$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final ArchiveUpdateServiceFlow this$0;

    ArchiveUpdateServiceFlow$executeArchiveUpdate$1(ArchiveUpdateServiceFlow archiveUpdateServiceFlow, Continuation<? super ArchiveUpdateServiceFlow$executeArchiveUpdate$1> continuation) {
        super(continuation);
        this.this$0 = archiveUpdateServiceFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object executeArchiveUpdate;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        executeArchiveUpdate = this.this$0.executeArchiveUpdate(null, null, 0L, null, this);
        return executeArchiveUpdate;
    }
}
