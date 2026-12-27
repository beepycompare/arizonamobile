package com.arkivanov.decompose.router.items;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class ItemsNavigatorExtKt$setActiveItems$$inlined$setActiveItems$1<C> implements Function2<Items<C>, Items<C>, Unit> {
    public final void invoke(Items<C> newItems, Items<C> oldItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        Intrinsics.checkNotNullParameter(oldItems, "oldItems");
    }

    @Override
    public Unit invoke(Object obj, Object obj2) {
        invoke((Items) ((Items) obj), (Items) ((Items) obj2));
        return Unit.INSTANCE;
    }
}
