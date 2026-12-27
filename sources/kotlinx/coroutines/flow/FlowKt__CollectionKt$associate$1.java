package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", i = {0, 0, 0, 0, 0, 0}, l = {365}, m = "associate", n = {"$this$associate", "transform", "$this$associateTo$iv", "destination$iv", "$i$f$associate", "$i$f$associateTo"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 1)
final class FlowKt__CollectionKt$associate$1<T, K, V> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    FlowKt__CollectionKt$associate$1(Continuation<? super FlowKt__CollectionKt$associate$1> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__CollectionKt.associate(null, null, this);
    }
}
