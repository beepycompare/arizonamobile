package androidx.compose.foundation.lazy.staggeredgrid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$items$4$1 implements Function1<Integer, StaggeredGridItemSpan> {
    final List<T> $items;
    final Function1<T, StaggeredGridItemSpan> $span;

    public LazyStaggeredGridDslKt$items$4$1(Function1<? super T, StaggeredGridItemSpan> function1, List<? extends T> list) {
        this.$span = function1;
        this.$items = list;
    }

    public final StaggeredGridItemSpan invoke(int i) {
        return this.$span.invoke(this.$items.get(i));
    }

    @Override
    public StaggeredGridItemSpan invoke(Integer num) {
        return invoke(num.intValue());
    }
}
