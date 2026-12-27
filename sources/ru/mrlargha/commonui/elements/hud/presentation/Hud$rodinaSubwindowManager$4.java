package ru.mrlargha.commonui.elements.hud.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class Hud$rodinaSubwindowManager$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    Hud$rodinaSubwindowManager$4(Object obj) {
        super(1, obj, Hud.class, "updateRouletteInfo", "updateRouletteInfo(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((Hud) this.receiver).updateRouletteInfo(i);
    }
}
