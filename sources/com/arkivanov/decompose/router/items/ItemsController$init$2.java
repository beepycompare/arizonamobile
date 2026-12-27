package com.arkivanov.decompose.router.items;

import com.arkivanov.decompose.router.items.ItemsController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class ItemsController$init$2<C> extends FunctionReferenceImpl implements Function1<ItemsController.NavEvent<C>, Unit> {
    ItemsController$init$2(Object obj) {
        super(1, obj, ItemsController.class, "onEvent", "onEvent(Lcom/arkivanov/decompose/router/items/ItemsController$NavEvent;)V", 0);
    }

    @Override
    public Unit invoke(Object obj) {
        invoke((ItemsController.NavEvent) ((ItemsController.NavEvent) obj));
        return Unit.INSTANCE;
    }

    public final void invoke(ItemsController.NavEvent<C> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ItemsController) this.receiver).onEvent(p0);
    }
}
