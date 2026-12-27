package com.arkivanov.decompose.router.pages;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class PagesNavigatorExtKt$setItems$1<C> implements Function1<Pages<? extends C>, Pages<? extends C>> {
    final Function1<List<? extends C>, List<C>> $items;

    public PagesNavigatorExtKt$setItems$1(Function1<? super List<? extends C>, ? extends List<? extends C>> function1) {
        this.$items = function1;
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((Pages) ((Pages) obj));
    }

    public final Pages<C> invoke(Pages<? extends C> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<C> invoke = this.$items.invoke(it.getItems());
        List<C> list = invoke;
        return (Pages<? extends C>) it.copy(invoke, !list.isEmpty() ? RangesKt.coerceIn(it.getSelectedIndex(), (ClosedRange<Integer>) CollectionsKt.getIndices(list)) : -1);
    }
}
