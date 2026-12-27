package ru.mrlargha.commonui.elements.settingsMenu;

import com.arizona.launcher.UpdateActivity;
import com.miami.game.core.settings.SettingsMenuDefaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingItemModel;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingType;
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¨\u0006\b"}, d2 = {"fsr1DisplaySettings", "", "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;", "raw", UpdateActivity.UPDATE_MODE, "", "scaleIndex", "sharpnessIndex", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class Fsr1MenuStateKt {
    public static final List<SettingItemModel> fsr1DisplaySettings(List<SettingItemModel> raw, int i, int i2, int i3) {
        SettingItemModel copy$default;
        Intrinsics.checkNotNullParameter(raw, "raw");
        int i4 = 0;
        boolean z = SettingsMenuDefaults.INSTANCE.normalizeVideoFsr1(i) != 0;
        List<SettingItemModel> list = raw;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SettingItemModel settingItemModel = (SettingItemModel) obj;
            if (i4 == i3) {
                copy$default = SettingItemModel.copy$default(settingItemModel, null, null, false, z, false, 23, null);
            } else if (i4 != i2) {
                copy$default = SettingItemModel.copy$default(settingItemModel, null, null, false, false, false, 31, null);
            } else if (z) {
                SettingType type = settingItemModel.getType();
                Intrinsics.checkNotNull(type, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.settingsMenu.model.SettingType.SettingSlider");
                copy$default = SettingItemModel.copy$default(settingItemModel, null, SettingType.SettingSlider.copy$default((SettingType.SettingSlider) type, SettingsMenuDefaults.INSTANCE.fsr1RenderScalePercent(i), 0.0f, 0.0f, 0, 14, null), false, false, false, 25, null);
            } else {
                copy$default = SettingItemModel.copy$default(settingItemModel, null, null, false, false, false, 31, null);
            }
            arrayList.add(copy$default);
            i4 = i5;
        }
        return arrayList;
    }
}
