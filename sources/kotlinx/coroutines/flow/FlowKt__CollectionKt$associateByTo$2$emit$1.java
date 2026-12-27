package kotlinx.coroutines.flow;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$2", f = "Collection.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m = "emit", n = {"element"}, s = {"L$0"}, v = 1)
public final class FlowKt__CollectionKt$associateByTo$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final FlowKt__CollectionKt$associateByTo$2<T> this$0;

    public FlowKt__CollectionKt$associateByTo$2$emit$1(FlowKt__CollectionKt$associateByTo$2<? super T> flowKt__CollectionKt$associateByTo$2, Continuation<? super FlowKt__CollectionKt$associateByTo$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = flowKt__CollectionKt$associateByTo$2;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
