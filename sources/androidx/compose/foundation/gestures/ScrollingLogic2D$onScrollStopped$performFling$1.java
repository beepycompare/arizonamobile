package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D$onScrollStopped$performFling$1", f = "Scrollable2D.kt", i = {0, 1, 1, 2, 2}, l = {383, 386, 389}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"}, v = 1)
final class ScrollingLogic2D$onScrollStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    long J$0;
    long J$1;
    int label;
    final ScrollingLogic2D this$0;

    ScrollingLogic2D$onScrollStopped$performFling$1(ScrollingLogic2D scrollingLogic2D, Continuation<? super ScrollingLogic2D$onScrollStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic2D;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic2D$onScrollStopped$performFling$1 scrollingLogic2D$onScrollStopped$performFling$1 = new ScrollingLogic2D$onScrollStopped$performFling$1(this.this$0, continuation);
        scrollingLogic2D$onScrollStopped$performFling$1.J$0 = ((Velocity) obj).m8407unboximpl();
        return scrollingLogic2D$onScrollStopped$performFling$1;
    }

    @Override
    public Object invoke(Velocity velocity, Continuation<? super Velocity> continuation) {
        return m632invokesFctU(velocity.m8407unboximpl(), continuation);
    }

    public final Object m632invokesFctU(long j, Continuation<? super Velocity> continuation) {
        return ((ScrollingLogic2D$onScrollStopped$performFling$1) create(Velocity.m8389boximpl(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 == r4) goto L26
            if (r2 != r3) goto L1e
            long r1 = r0.J$1
            long r3 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r18)
            r0 = r18
            goto L93
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L26:
            long r4 = r0.J$1
            long r6 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r18)
            r15 = r6
            r7 = r4
            r5 = r15
            r2 = r18
            goto L71
        L33:
            long r5 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r18
            goto L55
        L3b:
            kotlin.ResultKt.throwOnFailure(r18)
            long r6 = r0.J$0
            androidx.compose.foundation.gestures.ScrollingLogic2D r2 = r0.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = androidx.compose.foundation.gestures.ScrollingLogic2D.access$getNestedScrollDispatcher$p(r2)
            r8 = r0
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r0.J$0 = r6
            r0.label = r5
            java.lang.Object r2 = r2.m6537dispatchPreFlingQWom1Mo(r6, r8)
            if (r2 != r1) goto L54
            goto L90
        L54:
            r5 = r6
        L55:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r7 = r2.m8407unboximpl()
            long r7 = androidx.compose.ui.unit.Velocity.m8401minusAH228Gc(r5, r7)
            androidx.compose.foundation.gestures.ScrollingLogic2D r2 = r0.this$0
            r9 = r0
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r0.J$0 = r5
            r0.J$1 = r7
            r0.label = r4
            java.lang.Object r2 = r2.mo591doFlingAnimationQWom1Mo(r7, r9)
            if (r2 != r1) goto L71
            goto L90
        L71:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r12 = r2.m8407unboximpl()
            androidx.compose.foundation.gestures.ScrollingLogic2D r2 = r0.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r9 = androidx.compose.foundation.gestures.ScrollingLogic2D.access$getNestedScrollDispatcher$p(r2)
            long r10 = androidx.compose.ui.unit.Velocity.m8401minusAH228Gc(r7, r12)
            r14 = r0
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r0.J$0 = r5
            r0.J$1 = r12
            r0.label = r3
            java.lang.Object r0 = r9.m6535dispatchPostFlingRZ2iAVY(r10, r12, r14)
            if (r0 != r1) goto L91
        L90:
            return r1
        L91:
            r3 = r5
            r1 = r12
        L93:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r5 = r0.m8407unboximpl()
            long r0 = androidx.compose.ui.unit.Velocity.m8401minusAH228Gc(r1, r5)
            long r0 = androidx.compose.ui.unit.Velocity.m8401minusAH228Gc(r3, r0)
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m8389boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic2D$onScrollStopped$performFling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
