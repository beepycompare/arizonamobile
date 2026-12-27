package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.SubscribedStateFlow", f = "Share.kt", i = {0}, l = {465}, m = "collect", n = {"collector"}, s = {"L$0"}, v = 1)
final class SubscribedStateFlow$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SubscribedStateFlow<T> this$0;

    SubscribedStateFlow$collect$1(SubscribedStateFlow<T> subscribedStateFlow, Continuation<? super SubscribedStateFlow$collect$1> continuation) {
        super(continuation);
        this.this$0 = subscribedStateFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
