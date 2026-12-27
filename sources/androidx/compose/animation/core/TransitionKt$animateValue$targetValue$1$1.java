package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class TransitionKt$animateValue$targetValue$1$1<S> implements Function0<S> {
    final Transition<S> $this_animateValue;

    public TransitionKt$animateValue$targetValue$1$1(Transition<S> transition) {
        this.$this_animateValue = transition;
    }

    @Override
    public final S invoke() {
        return this.$this_animateValue.getTargetState();
    }
}
