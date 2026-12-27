package ru.mrlargha.commonui.elements.settingsMenu.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0000¨\u0006\u0005"}, d2 = {"visibleSettingPositions", "", "", "settings", "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class SettingItemModelKt {
    public static final List<Integer> visibleSettingPositions(List<SettingItemModel> settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        ArrayList arrayList = new ArrayList();
        for (Integer num : CollectionsKt.getIndices(settings)) {
            if (settings.get(num.intValue()).getVisible()) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }
}
