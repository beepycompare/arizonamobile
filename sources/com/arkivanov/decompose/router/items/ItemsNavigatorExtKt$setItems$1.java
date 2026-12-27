package com.arkivanov.decompose.router.items;

import com.arkivanov.decompose.router.items.Items;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class ItemsNavigatorExtKt$setItems$1<C> implements Function1<Items<C>, Items<C>> {
    final Function1<List<? extends C>, List<C>> $items;

    public ItemsNavigatorExtKt$setItems$1(Function1<? super List<? extends C>, ? extends List<? extends C>> function1) {
        this.$items = function1;
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((Items) ((Items) obj));
    }

    public final Items<C> invoke(Items<C> oldItems) {
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
        List<C> invoke = this.$items.invoke(oldItems.getItems());
        Map<C, ? extends Items.ActiveLifecycleState> mutableMap = MapsKt.toMutableMap(oldItems.getActiveItems());
        mutableMap.keySet().retainAll(CollectionsKt.toSet(invoke));
        Unit unit = Unit.INSTANCE;
        return oldItems.copy(invoke, mutableMap);
    }
}
