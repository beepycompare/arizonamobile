package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1", f = "TrackpadScrollingLogic.kt", i = {0, 1}, l = {99, 99}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
final class TrackpadScrollingLogic$startReceivingEvents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final TrackpadScrollingLogic this$0;

    TrackpadScrollingLogic$startReceivingEvents$1(TrackpadScrollingLogic trackpadScrollingLogic, Continuation<? super TrackpadScrollingLogic$startReceivingEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = trackpadScrollingLogic;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackpadScrollingLogic$startReceivingEvents$1 trackpadScrollingLogic$startReceivingEvents$1 = new TrackpadScrollingLogic$startReceivingEvents$1(this.this$0, continuation);
        trackpadScrollingLogic$startReceivingEvents$1.L$0 = obj;
        return trackpadScrollingLogic$startReceivingEvents$1;
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TrackpadScrollingLogic$startReceivingEvents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L32
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L30
            r10 = r1
            goto L39
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L20:
            java.lang.Object r1 = r9.L$2
            androidx.compose.foundation.gestures.ScrollingLogic r1 = (androidx.compose.foundation.gestures.ScrollingLogic) r1
            java.lang.Object r5 = r9.L$1
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r5 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic) r5
            java.lang.Object r6 = r9.L$0
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L30
            goto L64
        L30:
            r10 = move-exception
            goto L80
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
        L39:
            kotlin.coroutines.CoroutineContext r1 = r10.getCoroutineContext()     // Catch: java.lang.Throwable -> L30
            boolean r1 = kotlinx.coroutines.JobKt.isActive(r1)     // Catch: java.lang.Throwable -> L30
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r5 = r9.this$0
            if (r1 == 0) goto L7a
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r5.getScrollingLogic()     // Catch: java.lang.Throwable -> L30
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r6 = r9.this$0     // Catch: java.lang.Throwable -> L30
            kotlinx.coroutines.channels.Channel r6 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$getChannel$p(r6)     // Catch: java.lang.Throwable -> L30
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Throwable -> L30
            r9.L$0 = r10     // Catch: java.lang.Throwable -> L30
            r9.L$1 = r5     // Catch: java.lang.Throwable -> L30
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L30
            r9.label = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r6 = r6.receive(r7)     // Catch: java.lang.Throwable -> L30
            if (r6 != r0) goto L61
            goto L77
        L61:
            r8 = r6
            r6 = r10
            r10 = r8
        L64:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic$TrackpadScrollDelta r10 = (androidx.compose.foundation.gestures.TrackpadScrollingLogic.TrackpadScrollDelta) r10     // Catch: java.lang.Throwable -> L30
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Throwable -> L30
            r9.L$0 = r6     // Catch: java.lang.Throwable -> L30
            r9.L$1 = r4     // Catch: java.lang.Throwable -> L30
            r9.L$2 = r4     // Catch: java.lang.Throwable -> L30
            r9.label = r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$dispatchTrackpadScroll(r5, r1, r10, r7)     // Catch: java.lang.Throwable -> L30
            if (r10 != r0) goto L78
        L77:
            return r0
        L78:
            r10 = r6
            goto L39
        L7a:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$setReceivingPanEventsJob$p(r5, r4)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L80:
            androidx.compose.foundation.gestures.TrackpadScrollingLogic r9 = r9.this$0
            androidx.compose.foundation.gestures.TrackpadScrollingLogic.access$setReceivingPanEventsJob$p(r9, r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
