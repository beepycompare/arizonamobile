package kotlinx.coroutines.flow;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LogicKt", f = "Logic.kt", i = {0, 0, 0, 0, 0, 0}, l = {119}, m = TtmlNode.COMBINE_ALL, n = {"$this$all", "predicate", "foundCounterExample", "$this$collectWhile$iv", "collector$iv", "$i$f$collectWhile"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
final class FlowKt__LogicKt$all$1<T> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;

    FlowKt__LogicKt$all$1(Continuation<? super FlowKt__LogicKt$all$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt.all(null, null, this);
    }
}
