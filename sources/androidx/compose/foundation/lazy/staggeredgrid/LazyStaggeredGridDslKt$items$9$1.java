package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$items$9$1 implements Function1<Integer, StaggeredGridItemSpan> {
    final T[] $items;
    final Function1<T, StaggeredGridItemSpan> $span;

    public LazyStaggeredGridDslKt$items$9$1(Function1<? super T, StaggeredGridItemSpan> function1, T[] tArr) {
        this.$span = function1;
        this.$items = tArr;
    }

    public final StaggeredGridItemSpan invoke(int i) {
        return this.$span.invoke(this.$items[i]);
    }

    @Override
    public StaggeredGridItemSpan invoke(Integer num) {
        return invoke(num.intValue());
    }
}
