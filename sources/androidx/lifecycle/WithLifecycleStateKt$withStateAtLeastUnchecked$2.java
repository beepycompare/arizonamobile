package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class WithLifecycleStateKt$withStateAtLeastUnchecked$2<R> implements Function0<R> {
    final Function0<R> $block;

    public WithLifecycleStateKt$withStateAtLeastUnchecked$2(Function0<? extends R> function0) {
        this.$block = function0;
    }

    @Override
    public final R invoke() {
        return this.$block.invoke();
    }
}
