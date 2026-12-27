package ru.mrlargha.commonui.elements.inventory.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class InventoryScreen$mainInventoryAdapter$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    InventoryScreen$mainInventoryAdapter$4(Object obj) {
        super(1, obj, InventoryScreen.class, "handleMainInventoryDragPageEdge", "handleMainInventoryDragPageEdge(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((InventoryScreen) this.receiver).handleMainInventoryDragPageEdge(i);
    }
}
