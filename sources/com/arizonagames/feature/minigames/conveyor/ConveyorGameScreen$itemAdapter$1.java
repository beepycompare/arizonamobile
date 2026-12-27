package com.arizonagames.feature.minigames.conveyor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ConveyorGameScreen$itemAdapter$1 extends FunctionReferenceImpl implements Function1<ConveyorGameItemModel, Unit> {
    ConveyorGameScreen$itemAdapter$1(Object obj) {
        super(1, obj, ConveyorGameScreen.class, "onItemClick", "onItemClick(Lcom/arizonagames/feature/minigames/conveyor/ConveyorGameItemModel;)V", 0);
    }

    @Override
    public Unit invoke(ConveyorGameItemModel conveyorGameItemModel) {
        invoke2(conveyorGameItemModel);
        return Unit.INSTANCE;
    }

    public final void invoke2(ConveyorGameItemModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ConveyorGameScreen) this.receiver).onItemClick(p0);
    }
}
