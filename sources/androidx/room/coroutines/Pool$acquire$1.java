package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", i = {}, l = {253}, m = "acquire", n = {}, s = {})
final class Pool$acquire$1 extends ContinuationImpl {
    int label;
    Object result;
    final Pool this$0;

    Pool$acquire$1(Pool pool, Continuation<? super Pool$acquire$1> continuation) {
        super(continuation);
        this.this$0 = pool;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.acquire(this);
    }
}
