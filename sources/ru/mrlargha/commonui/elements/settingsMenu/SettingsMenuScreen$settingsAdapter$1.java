package ru.mrlargha.commonui.elements.settingsMenu;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingItemModel;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsMenuScreen$settingsAdapter$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, SettingItemModel, Unit> {
    SettingsMenuScreen$settingsAdapter$1(Object obj) {
        super(3, obj, SettingsMenuScreen.class, "onSettingUpdated", "onSettingUpdated(IILru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;)V", 0);
    }

    @Override
    public Unit invoke(Integer num, Integer num2, SettingItemModel settingItemModel) {
        invoke(num.intValue(), num2.intValue(), settingItemModel);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, SettingItemModel p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((SettingsMenuScreen) this.receiver).onSettingUpdated(i, i2, p2);
    }
}
