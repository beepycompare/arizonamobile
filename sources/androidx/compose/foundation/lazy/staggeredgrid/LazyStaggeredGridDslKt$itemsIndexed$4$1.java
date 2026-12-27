package androidx.compose.foundation.lazy.staggeredgrid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$itemsIndexed$4$1 implements Function1<Integer, StaggeredGridItemSpan> {
    final List<T> $items;
    final Function2<Integer, T, StaggeredGridItemSpan> $span;

    public LazyStaggeredGridDslKt$itemsIndexed$4$1(Function2<? super Integer, ? super T, StaggeredGridItemSpan> function2, List<? extends T> list) {
        this.$span = function2;
        this.$items = list;
    }

    public final StaggeredGridItemSpan invoke(int i) {
        return this.$span.invoke(Integer.valueOf(i), this.$items.get(i));
    }

    @Override
    public StaggeredGridItemSpan invoke(Integer num) {
        return invoke(num.intValue());
    }
}
