package androidx.compose.foundation.lazy.staggeredgrid;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class LazyStaggeredGridDslKt$items$3 implements Function1<Integer, Object> {
    final Function1<T, Object> $contentType;
    final List<T> $items;

    public LazyStaggeredGridDslKt$items$3(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
        this.$contentType = function1;
        this.$items = list;
    }

    @Override
    public Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(this.$items.get(i));
    }
}
