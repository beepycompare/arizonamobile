package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D", f = "Scrollable2D.kt", i = {0}, l = {439}, m = "doFlingAnimation-QWom1Mo", n = {"result"}, s = {"L$0"}, v = 1)
final class ScrollingLogic2D$doFlingAnimation$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final ScrollingLogic2D this$0;

    ScrollingLogic2D$doFlingAnimation$1(ScrollingLogic2D scrollingLogic2D, Continuation<? super ScrollingLogic2D$doFlingAnimation$1> continuation) {
        super(continuation);
        this.this$0 = scrollingLogic2D;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo591doFlingAnimationQWom1Mo(0L, this);
    }
}
