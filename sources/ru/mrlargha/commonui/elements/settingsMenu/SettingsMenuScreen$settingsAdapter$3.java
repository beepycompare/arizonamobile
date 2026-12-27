package ru.mrlargha.commonui.elements.settingsMenu;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsMenuScreen$settingsAdapter$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    SettingsMenuScreen$settingsAdapter$3(Object obj) {
        super(1, obj, SettingsMenuScreen.class, "onClickLink", "onClickLink(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((SettingsMenuScreen) this.receiver).onClickLink(i);
    }
}
