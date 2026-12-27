package ru.mrlargha.commonui.elements.settingsMenu.model;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006!"}, d2 = {"Lru/mrlargha/commonui/elements/settingsMenu/model/SettingItemModel;", "", "name", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lru/mrlargha/commonui/elements/settingsMenu/model/SettingType;", "enabled", "", "visible", "performanceMark", "<init>", "(Ljava/lang/String;Lru/mrlargha/commonui/elements/settingsMenu/model/SettingType;ZZZ)V", "getName", "()Ljava/lang/String;", "getType", "()Lru/mrlargha/commonui/elements/settingsMenu/model/SettingType;", "setType", "(Lru/mrlargha/commonui/elements/settingsMenu/model/SettingType;)V", "getEnabled", "()Z", "getVisible", "getPerformanceMark", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SettingItemModel {
    private final boolean enabled;
    private final String name;
    private final boolean performanceMark;
    private SettingType type;
    private final boolean visible;

    public static SettingItemModel copy$default(SettingItemModel settingItemModel, String str, SettingType settingType, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = settingItemModel.name;
        }
        if ((i & 2) != 0) {
            settingType = settingItemModel.type;
        }
        if ((i & 4) != 0) {
            z = settingItemModel.enabled;
        }
        if ((i & 8) != 0) {
            z2 = settingItemModel.visible;
        }
        if ((i & 16) != 0) {
            z3 = settingItemModel.performanceMark;
        }
        boolean z4 = z3;
        boolean z5 = z;
        return settingItemModel.copy(str, settingType, z5, z2, z4);
    }

    public final String component1() {
        return this.name;
    }

    public final SettingType component2() {
        return this.type;
    }

    public final boolean component3() {
        return this.enabled;
    }

    public final boolean component4() {
        return this.visible;
    }

    public final boolean component5() {
        return this.performanceMark;
    }

    public final SettingItemModel copy(String name, SettingType type, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SettingItemModel(name, type, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SettingItemModel) {
            SettingItemModel settingItemModel = (SettingItemModel) obj;
            return Intrinsics.areEqual(this.name, settingItemModel.name) && Intrinsics.areEqual(this.type, settingItemModel.type) && this.enabled == settingItemModel.enabled && this.visible == settingItemModel.visible && this.performanceMark == settingItemModel.performanceMark;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.visible)) * 31) + Boolean.hashCode(this.performanceMark);
    }

    public String toString() {
        String str = this.name;
        SettingType settingType = this.type;
        boolean z = this.enabled;
        boolean z2 = this.visible;
        return "SettingItemModel(name=" + str + ", type=" + settingType + ", enabled=" + z + ", visible=" + z2 + ", performanceMark=" + this.performanceMark + ")";
    }

    public SettingItemModel(String name, SettingType type, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.name = name;
        this.type = type;
        this.enabled = z;
        this.visible = z2;
        this.performanceMark = z3;
    }

    public SettingItemModel(String str, SettingType settingType, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "unknown setting" : str, settingType, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? false : z3);
    }

    public final String getName() {
        return this.name;
    }

    public final SettingType getType() {
        return this.type;
    }

    public final void setType(SettingType settingType) {
        Intrinsics.checkNotNullParameter(settingType, "<set-?>");
        this.type = settingType;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean getPerformanceMark() {
        return this.performanceMark;
    }
}
