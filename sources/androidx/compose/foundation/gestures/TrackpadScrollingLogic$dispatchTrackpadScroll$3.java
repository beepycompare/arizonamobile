package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.TrackpadScrollingLogic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/NestedScrollScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3", f = "TrackpadScrollingLogic.kt", i = {0}, l = {178}, m = "invokeSuspend", n = {"$this$userScroll"}, s = {"L$0"}, v = 1)
final class TrackpadScrollingLogic$dispatchTrackpadScroll$3 extends SuspendLambda implements Function2<NestedScrollScope, Continuation<? super Unit>, Object> {
    final Ref.ObjectRef<TrackpadScrollingLogic.TrackpadScrollDelta> $targetScrollDelta;
    final ScrollingLogic $this_dispatchTrackpadScroll;
    private Object L$0;
    Object L$1;
    int label;
    final TrackpadScrollingLogic this$0;

    TrackpadScrollingLogic$dispatchTrackpadScroll$3(TrackpadScrollingLogic trackpadScrollingLogic, ScrollingLogic scrollingLogic, Ref.ObjectRef<TrackpadScrollingLogic.TrackpadScrollDelta> objectRef, Continuation<? super TrackpadScrollingLogic$dispatchTrackpadScroll$3> continuation) {
        super(2, continuation);
        this.this$0 = trackpadScrollingLogic;
        this.$this_dispatchTrackpadScroll = scrollingLogic;
        this.$targetScrollDelta = objectRef;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackpadScrollingLogic$dispatchTrackpadScroll$3 trackpadScrollingLogic$dispatchTrackpadScroll$3 = new TrackpadScrollingLogic$dispatchTrackpadScroll$3(this.this$0, this.$this_dispatchTrackpadScroll, this.$targetScrollDelta, continuation);
        trackpadScrollingLogic$dispatchTrackpadScroll$3.L$0 = obj;
        return trackpadScrollingLogic$dispatchTrackpadScroll$3;
    }

    @Override
    public final Object invoke(NestedScrollScope nestedScrollScope, Continuation<? super Unit> continuation) {
        return ((TrackpadScrollingLogic$dispatchTrackpadScroll$3) create(nestedScrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r6.L$0
            androidx.compose.foundation.gestures.NestedScrollScope r3 = (androidx.compose.foundation.gestures.NestedScrollScope) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.foundation.gestures.NestedScrollScope r7 = (androidx.compose.foundation.gestures.NestedScrollScope) r7
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r1 = r6.this$0
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r6.$this_dispatchTrackpadScroll
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            T r4 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r4 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r4
            long r4 = r4.m643getValueF1C5BW0()
            long r4 = r3.m619reverseIfNeededMKHz9U(r4)
            float r3 = r3.m623toSingleAxisDeltaFromAnglek4lQ0M(r4)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$dispatchTrackpadScroll(r1, r7, r3)
            r3 = r7
        L40:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r7 = r6.$targetScrollDelta
            T r7 = r7.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r7
            boolean r7 = r7.isEnd()
            if (r7 != 0) goto La8
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r1 = r6.$targetScrollDelta
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlinx.coroutines.channels.Channel r7 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r7)
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r3
            r6.L$1 = r1
            r6.label = r2
            java.lang.Object r7 = androidx.compose.foundation.gestures.NonTouchScrollingLogicKt.busyReceive(r7, r4)
            if (r7 != r0) goto L64
            return r0
        L64:
            r1.element = r7
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r1 = r6.$targetScrollDelta
            T r1 = r1.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r1 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r1
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$trackVelocity(r7, r1)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            kotlinx.coroutines.channels.Channel r1 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r7)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$sumOrNull(r7, r1)
            if (r7 == 0) goto L8e
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r1 = r6.this$0
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$trackVelocity(r1, r7)
            T r1 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r1 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r1
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r7 = r1.plus(r7)
            r4.element = r7
        L8e:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r7 = r6.this$0
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r6.$this_dispatchTrackpadScroll
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta> r4 = r6.$targetScrollDelta
            T r4 = r4.element
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r4 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r4
            long r4 = r4.m643getValueF1C5BW0()
            long r4 = r1.m619reverseIfNeededMKHz9U(r4)
            float r1 = r1.m623toSingleAxisDeltaFromAnglek4lQ0M(r4)
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$dispatchTrackpadScroll(r7, r3, r1)
            goto L40
        La8:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
