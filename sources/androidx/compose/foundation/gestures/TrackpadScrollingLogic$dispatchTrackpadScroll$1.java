package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic", f = "TrackpadScrollingLogic.kt", i = {}, l = {173, 190}, m = "dispatchTrackpadScroll", n = {}, s = {}, v = 1)
final class TrackpadScrollingLogic$dispatchTrackpadScroll$1 extends ContinuationImpl {
    int label;
    Object result;
    final TrackpadScrollingLogic this$0;

    TrackpadScrollingLogic$dispatchTrackpadScroll$1(TrackpadScrollingLogic trackpadScrollingLogic, Continuation<? super TrackpadScrollingLogic$dispatchTrackpadScroll$1> continuation) {
        super(continuation);
        this.this$0 = trackpadScrollingLogic;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object dispatchTrackpadScroll;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        dispatchTrackpadScroll = this.this$0.dispatchTrackpadScroll(null, null, this);
        return dispatchTrackpadScroll;
    }
}
