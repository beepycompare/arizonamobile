package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LogicKt", f = "Logic.kt", i = {0, 0}, l = {107}, m = "none", n = {"$this$none", "predicate"}, s = {"L$0", "L$1"}, v = 1)
final class FlowKt__LogicKt$none$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    FlowKt__LogicKt$none$1(Continuation<? super FlowKt__LogicKt$none$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt.none(null, null, this);
    }
}
