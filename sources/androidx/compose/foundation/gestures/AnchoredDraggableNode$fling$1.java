package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode", f = "AnchoredDraggable.kt", i = {1}, l = {459, 462}, m = "fling", n = {"leftoverVelocity"}, s = {"L$0"}, v = 1)
final class AnchoredDraggableNode$fling$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final AnchoredDraggableNode<T> this$0;

    AnchoredDraggableNode$fling$1(AnchoredDraggableNode<T> anchoredDraggableNode, Continuation<? super AnchoredDraggableNode$fling$1> continuation) {
        super(continuation);
        this.this$0 = anchoredDraggableNode;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object fling;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fling = this.this$0.fling(0.0f, this);
        return fling;
    }
}
