package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"androidx/compose/material3/EnterAlwaysScrollBehavior$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnterAlwaysScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    final EnterAlwaysScrollBehavior this$0;

    EnterAlwaysScrollBehavior$nestedScrollConnection$1(EnterAlwaysScrollBehavior enterAlwaysScrollBehavior) {
        this.this$0 = enterAlwaysScrollBehavior;
    }

    @Override
    public long mo1150onPreScrollOzD1aCk(long j, int i) {
        if (this.this$0.getCanScroll().invoke().booleanValue()) {
            float heightOffset = this.this$0.getState().getHeightOffset();
            TopAppBarState state = this.this$0.getState();
            state.setHeightOffset(state.getHeightOffset() + Float.intBitsToFloat((int) (4294967295L & j)));
            if (!this.this$0.getReverseLayout() && heightOffset != this.this$0.getState().getHeightOffset()) {
                return Offset.m5097copydBAh8RU$default(j, 0.0f, 0.0f, 2, null);
            }
            return Offset.Companion.m5119getZeroF1C5BW0();
        }
        return Offset.Companion.m5119getZeroF1C5BW0();
    }

    @Override
    public long mo603onPostScrollDzOQY0M(long j, long j2, int i) {
        if (this.this$0.getCanScroll().invoke().booleanValue()) {
            TopAppBarState state = this.this$0.getState();
            int i2 = (int) (j & 4294967295L);
            state.setContentOffset(state.getContentOffset() + Float.intBitsToFloat(i2));
            if (!this.this$0.getReverseLayout()) {
                TopAppBarState state2 = this.this$0.getState();
                state2.setHeightOffset(state2.getHeightOffset() + Float.intBitsToFloat(i2));
            }
            return Offset.Companion.m5119getZeroF1C5BW0();
        }
        return Offset.Companion.m5119getZeroF1C5BW0();
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo602onPostFlingRZ2iAVY(long r7, long r9, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = (androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = new androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r0.<init>(r6, r11)
        L19:
            r11 = r0
            java.lang.Object r0 = r11.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            long r6 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r0)
            goto Lae
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            long r9 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r0)
            goto L86
        L3f:
            kotlin.ResultKt.throwOnFailure(r0)
            float r0 = androidx.compose.ui.unit.Velocity.m8399getYimpl(r9)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7b
            androidx.compose.material3.EnterAlwaysScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            float r0 = r0.getHeightOffset()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L5a
            goto L72
        L5a:
            androidx.compose.material3.EnterAlwaysScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            float r0 = r0.getHeightOffset()
            androidx.compose.material3.EnterAlwaysScrollBehavior r5 = r6.this$0
            androidx.compose.material3.TopAppBarState r5 = r5.getState()
            float r5 = r5.getHeightOffsetLimit()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L7b
        L72:
            androidx.compose.material3.EnterAlwaysScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            r0.setContentOffset(r2)
        L7b:
            r11.J$0 = r9
            r11.label = r4
            java.lang.Object r0 = super.mo602onPostFlingRZ2iAVY(r7, r9, r11)
            if (r0 != r1) goto L86
            goto Lac
        L86:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r7 = r0.m8407unboximpl()
            androidx.compose.material3.EnterAlwaysScrollBehavior r0 = r6.this$0
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            float r9 = androidx.compose.ui.unit.Velocity.m8399getYimpl(r9)
            androidx.compose.material3.EnterAlwaysScrollBehavior r10 = r6.this$0
            androidx.compose.animation.core.DecayAnimationSpec r10 = r10.getFlingAnimationSpec()
            androidx.compose.material3.EnterAlwaysScrollBehavior r6 = r6.this$0
            androidx.compose.animation.core.AnimationSpec r6 = r6.getSnapAnimationSpec()
            r11.J$0 = r7
            r11.label = r3
            java.lang.Object r0 = androidx.compose.material3.AppBarKt.access$settleAppBar(r0, r9, r10, r6, r11)
            if (r0 != r1) goto Lad
        Lac:
            return r1
        Lad:
            r6 = r7
        Lae:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r8 = r0.m8407unboximpl()
            long r6 = androidx.compose.ui.unit.Velocity.m8402plusAH228Gc(r6, r8)
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.m8389boximpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.EnterAlwaysScrollBehavior$nestedScrollConnection$1.mo602onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
