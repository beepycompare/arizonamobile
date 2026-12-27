package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyGridDslKt$items$8 implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {
    final T[] $items;
    final Function2<LazyGridItemSpanScope, T, GridItemSpan> $span;

    public LazyGridDslKt$items$8(Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> function2, T[] tArr) {
        this.$span = function2;
        this.$items = tArr;
    }

    @Override
    public GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
        return GridItemSpan.m1191boximpl(m1201invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
    }

    public final long m1201invoke_orMbw(LazyGridItemSpanScope lazyGridItemSpanScope, int i) {
        return this.$span.invoke(lazyGridItemSpanScope, this.$items[i]).m1198unboximpl();
    }
}
