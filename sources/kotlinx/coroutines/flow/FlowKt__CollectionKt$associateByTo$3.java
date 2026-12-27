package kotlinx.coroutines.flow;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", i = {0, 0, 0, 0, 0}, l = {162}, m = "associateByTo", n = {"$this$associateByTo", FirebaseAnalytics.Param.DESTINATION, "keySelector", "valueTransform", "$i$f$associateByTo"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
final class FlowKt__CollectionKt$associateByTo$3<T, K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    FlowKt__CollectionKt$associateByTo$3(Continuation<? super FlowKt__CollectionKt$associateByTo$3> continuation) {
        super(continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__CollectionKt.associateByTo(null, null, null, null, this);
    }
}
