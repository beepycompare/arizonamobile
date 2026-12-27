package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.ArchiveUpdateServiceFlow", f = "ArchiveUpdateServiceFlow.kt", i = {0, 0}, l = {358}, m = "completeSuccessfully", n = {"archiveManifest", "operationToken"}, nl = {359}, s = {"L$0", "J$0"}, v = 2)
final class ArchiveUpdateServiceFlow$completeSuccessfully$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    Object result;
    final ArchiveUpdateServiceFlow this$0;

    ArchiveUpdateServiceFlow$completeSuccessfully$1(ArchiveUpdateServiceFlow archiveUpdateServiceFlow, Continuation<? super ArchiveUpdateServiceFlow$completeSuccessfully$1> continuation) {
        super(continuation);
        this.this$0 = archiveUpdateServiceFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object completeSuccessfully;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        completeSuccessfully = this.this$0.completeSuccessfully(0L, this);
        return completeSuccessfully;
    }
}
