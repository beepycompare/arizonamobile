package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateTransactionLock", f = "ArchiveUpdateTransactionLock.kt", i = {0, 0, 1, 1}, l = {22, 14}, m = "withLock", n = {"action", "$this$withLock_u24default$iv", "action", "$this$withLock_u24default$iv"}, nl = {23, 24}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class ArchiveUpdateTransactionLock$withLock$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ArchiveUpdateTransactionLock this$0;

    ArchiveUpdateTransactionLock$withLock$1(ArchiveUpdateTransactionLock archiveUpdateTransactionLock, Continuation<? super ArchiveUpdateTransactionLock$withLock$1> continuation) {
        super(continuation);
        this.this$0 = archiveUpdateTransactionLock;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.withLock(null, this);
    }
}
