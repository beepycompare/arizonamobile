package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {551, 2189}, m = "waitForComposition", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"}, v = 1)
final class SeekableTransitionState$waitForComposition$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SeekableTransitionState<S> this$0;

    SeekableTransitionState$waitForComposition$1(SeekableTransitionState<S> seekableTransitionState, Continuation<? super SeekableTransitionState$waitForComposition$1> continuation) {
        super(continuation);
        this.this$0 = seekableTransitionState;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object waitForComposition;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        waitForComposition = this.this$0.waitForComposition(this);
        return waitForComposition;
    }
}
