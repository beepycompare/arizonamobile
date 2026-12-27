package coil3.compose;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
@DebugMetadata(c = "coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1", f = "LocalAsyncImagePreviewHandler.kt", i = {0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE}, m = "handle", n = {"request"}, s = {"L$0"})
public final class LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1 this$0;

    public LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1(LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1 localAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1, Continuation<? super LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1$handle$1> continuation) {
        super(continuation);
        this.this$0 = localAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handle(null, null, this);
    }
}
