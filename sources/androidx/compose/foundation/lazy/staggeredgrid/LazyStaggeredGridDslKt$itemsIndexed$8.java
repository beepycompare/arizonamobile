package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$itemsIndexed$8 implements Function1<Integer, Object> {
    final Function2<Integer, T, Object> $contentType;
    final T[] $items;

    public LazyStaggeredGridDslKt$itemsIndexed$8(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
        this.$contentType = function2;
        this.$items = tArr;
    }

    @Override
    public Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(Integer.valueOf(i), this.$items[i]);
    }
}
