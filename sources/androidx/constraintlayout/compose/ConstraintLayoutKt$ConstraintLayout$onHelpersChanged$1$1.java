package androidx.constraintlayout.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
final class ConstraintLayoutKt$ConstraintLayout$onHelpersChanged$1$1 extends Lambda implements Function0<Unit> {
    final ConstraintSetForInlineDsl $constraintSet;
    final MutableState<Boolean> $remeasureRequesterState;

    public ConstraintLayoutKt$ConstraintLayout$onHelpersChanged$1$1(MutableState<Boolean> mutableState, ConstraintSetForInlineDsl constraintSetForInlineDsl) {
        super(0);
        this.$remeasureRequesterState = mutableState;
        this.$constraintSet = constraintSetForInlineDsl;
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        MutableState<Boolean> mutableState = this.$remeasureRequesterState;
        mutableState.setValue(Boolean.valueOf(!mutableState.getValue().booleanValue()));
        this.$constraintSet.setKnownDirty(true);
    }
}
