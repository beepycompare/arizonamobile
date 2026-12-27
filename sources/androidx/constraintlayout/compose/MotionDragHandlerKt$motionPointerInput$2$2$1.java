package androidx.constraintlayout.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.input.pointer.util.VelocityTrackerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.constraintlayout.compose.MotionDragHandlerKt$motionPointerInput$2$2$1", f = "MotionDragHandler.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class MotionDragHandlerKt$motionPointerInput$2$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final Channel<MotionDragState> $dragChannel;
    final TransitionHandler $swipeHandler;
    private Object L$0;
    int label;

    MotionDragHandlerKt$motionPointerInput$2$2$1(TransitionHandler transitionHandler, Channel<MotionDragState> channel, Continuation<? super MotionDragHandlerKt$motionPointerInput$2$2$1> continuation) {
        super(2, continuation);
        this.$swipeHandler = transitionHandler;
        this.$dragChannel = channel;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionDragHandlerKt$motionPointerInput$2$2$1 motionDragHandlerKt$motionPointerInput$2$2$1 = new MotionDragHandlerKt$motionPointerInput$2$2$1(this.$swipeHandler, this.$dragChannel, continuation);
        motionDragHandlerKt$motionPointerInput$2$2$1.L$0 = obj;
        return motionDragHandlerKt$motionPointerInput$2$2$1;
    }

    @Override
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((MotionDragHandlerKt$motionPointerInput$2$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object detectDragGesturesWhenNeeded;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final VelocityTracker velocityTracker = new VelocityTracker();
            final TransitionHandler transitionHandler = this.$swipeHandler;
            final Channel<MotionDragState> channel = this.$dragChannel;
            final Channel<MotionDragState> channel2 = this.$dragChannel;
            final Channel<MotionDragState> channel3 = this.$dragChannel;
            this.label = 1;
            detectDragGesturesWhenNeeded = MotionDragHandlerKt.detectDragGesturesWhenNeeded(pointerInputScope, new Function1<Offset, Boolean>() {
                {
                    super(1);
                }

                @Override
                public Boolean invoke(Offset offset) {
                    return m8563invokek4lQ0M(offset.m5113unboximpl());
                }

                public final Boolean m8563invokek4lQ0M(long j) {
                    return Boolean.valueOf(TransitionHandler.this.m8629onAcceptFirstDownForOnSwipek4lQ0M(j));
                }
            }, new Function1<Offset, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(Offset offset) {
                    m8564invokek4lQ0M(offset.m5113unboximpl());
                    return Unit.INSTANCE;
                }

                public final void m8564invokek4lQ0M(long j) {
                    VelocityTracker.this.resetTracking();
                }
            }, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    channel.mo9057trySendJP2dKIU(MotionDragState.Companion.m8573onDragEndTH1AsA0(velocityTracker.m6792calculateVelocity9UxMQ8M()));
                }
            }, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    channel2.mo9057trySendJP2dKIU(MotionDragState.Companion.m8573onDragEndTH1AsA0(velocityTracker.m6792calculateVelocity9UxMQ8M()));
                }
            }, new Function2<PointerInputChange, Offset, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(PointerInputChange pointerInputChange, Offset offset) {
                    m8565invokeUv8p0NA(pointerInputChange, offset.m5113unboximpl());
                    return Unit.INSTANCE;
                }

                public final void m8565invokeUv8p0NA(PointerInputChange pointerInputChange, long j) {
                    VelocityTrackerKt.addPointerInputChange(VelocityTracker.this, pointerInputChange);
                    channel3.mo9057trySendJP2dKIU(MotionDragState.Companion.m8572onDragk4lQ0M(j));
                }
            }, this);
            if (detectDragGesturesWhenNeeded == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
