package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ScrollableNode$ensureMouseWheelScrollingLogicInitialized$1 extends AdaptedFunctionReference implements Function2<Velocity, Continuation<? super Unit>, Object>, SuspendFunction {
    ScrollableNode$ensureMouseWheelScrollingLogicInitialized$1(Object obj) {
        super(2, obj, ScrollableNode.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
    }

    @Override
    public Object invoke(Velocity velocity, Continuation<? super Unit> continuation) {
        return m606invokesFctU(velocity.m8407unboximpl(), continuation);
    }

    public final Object m606invokesFctU(long j, Continuation<? super Unit> continuation) {
        Object ensureMouseWheelScrollingLogicInitialized$onWheelScrollStopped;
        ensureMouseWheelScrollingLogicInitialized$onWheelScrollStopped = ScrollableNode.ensureMouseWheelScrollingLogicInitialized$onWheelScrollStopped((ScrollableNode) this.receiver, j, continuation);
        return ensureMouseWheelScrollingLogicInitialized$onWheelScrollStopped;
    }
}
