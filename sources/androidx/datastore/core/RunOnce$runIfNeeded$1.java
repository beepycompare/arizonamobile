package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", i = {0, 1}, l = {566, 517}, m = "runIfNeeded", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"}, v = 1)
final class RunOnce$runIfNeeded$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final RunOnce this$0;

    RunOnce$runIfNeeded$1(RunOnce runOnce, Continuation<? super RunOnce$runIfNeeded$1> continuation) {
        super(continuation);
        this.this$0 = runOnce;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.runIfNeeded(this);
    }
}
