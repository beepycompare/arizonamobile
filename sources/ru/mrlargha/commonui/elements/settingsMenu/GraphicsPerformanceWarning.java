package ru.mrlargha.commonui.elements.settingsMenu;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.arizona.launcher.UpdateServiceContract;
import com.miami.game.core.settings.SettingsMenuDefaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.settingsMenu.model.SettingType;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lru/mrlargha/commonui/elements/settingsMenu/GraphicsPerformanceWarning;", "", "<init>", "()V", "HEAVY_FAR_CLIP", "", "HEAVY_ANISOTROPY", "isHeavy", "", "position", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingType;", "anisotropyLevels", "", "defaultValue", UpdateServiceContract.BundleKey.CURRENT, "valueLabel", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GraphicsPerformanceWarning {
    private static final int HEAVY_ANISOTROPY = 8;
    private static final int HEAVY_FAR_CLIP = 60;
    public static final GraphicsPerformanceWarning INSTANCE = new GraphicsPerformanceWarning();

    private GraphicsPerformanceWarning() {
    }

    public final boolean isHeavy(int i, SettingType type, List<Integer> anisotropyLevels) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(anisotropyLevels, "anisotropyLevels");
        if (type instanceof SettingType.SettingSlider) {
            return i == 6 && ((SettingType.SettingSlider) type).getValue() >= 60;
        }
        if (type instanceof SettingType.SettingTextSwitcher) {
            int indexSelect = ((SettingType.SettingTextSwitcher) type).getIndexSelect();
            if (i != 0) {
                if (i == 1) {
                    return indexSelect >= 4;
                } else if (i == 2) {
                    return indexSelect >= 3;
                } else if (i != 4) {
                    return i != 5 ? i != 9 ? i != 12 ? i != 14 ? i == 15 && indexSelect >= 3 : indexSelect >= 2 : indexSelect >= 2 : 1 <= indexSelect && indexSelect < 3 : indexSelect >= 3;
                } else {
                    Integer num = (Integer) CollectionsKt.getOrNull(anisotropyLevels, indexSelect);
                    return (num != null ? num.intValue() : 1) >= 8;
                }
            } else if (indexSelect >= 3) {
                return true;
            }
        }
        return false;
    }

    public final SettingType defaultValue(int i, SettingType current, List<Integer> anisotropyLevels) {
        int i2;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(anisotropyLevels, "anisotropyLevels");
        if (current instanceof SettingType.SettingSlider) {
            return SettingType.SettingSlider.copy$default((SettingType.SettingSlider) current, 40, 0.0f, 0.0f, 0, 14, null);
        }
        if (current instanceof SettingType.SettingTextSwitcher) {
            SettingType.SettingTextSwitcher settingTextSwitcher = (SettingType.SettingTextSwitcher) current;
            if (i != 0) {
                i2 = 0;
                if (i != 1) {
                    if (i == 2) {
                        i2 = 2;
                    } else if (i == 4) {
                        i2 = SettingsMenuScreen.Companion.anisotropyIndex$CommonUI(anisotropyLevels, 2);
                    } else if (i != 5 && i != 9) {
                        if (i == 12) {
                            i2 = SettingsMenuDefaults.INSTANCE.antiAliasingMode(false, 1);
                        } else if (i != 14 && i != 15) {
                            i2 = settingTextSwitcher.getIndexSelect();
                        }
                    }
                }
            } else {
                i2 = 1;
            }
            return SettingType.SettingTextSwitcher.copy$default(settingTextSwitcher, null, i2, 1, null);
        }
        return current;
    }

    public final String valueLabel(SettingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof SettingType.SettingTextSwitcher) {
            SettingType.SettingTextSwitcher settingTextSwitcher = (SettingType.SettingTextSwitcher) type;
            String str = (String) CollectionsKt.getOrNull(settingTextSwitcher.getValues(), settingTextSwitcher.getIndexSelect());
            return str == null ? "" : str;
        } else if (type instanceof SettingType.SettingSlider) {
            return ((SettingType.SettingSlider) type).getValue() + "%";
        } else {
            return "";
        }
    }
}
