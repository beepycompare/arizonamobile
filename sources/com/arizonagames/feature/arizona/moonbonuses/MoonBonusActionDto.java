package com.arizonagames.feature.arizona.moonbonuses;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusActionDto;", "", "version", "", "action", "", "type", "<init>", "(ILjava/lang/String;I)V", "getVersion", "()I", "getAction", "()Ljava/lang/String;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusActionDto {
    private final String action;
    private final int type;
    private final int version;

    public static MoonBonusActionDto copy$default(MoonBonusActionDto moonBonusActionDto, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = moonBonusActionDto.version;
        }
        if ((i3 & 2) != 0) {
            str = moonBonusActionDto.action;
        }
        if ((i3 & 4) != 0) {
            i2 = moonBonusActionDto.type;
        }
        return moonBonusActionDto.copy(i, str, i2);
    }

    public final int component1() {
        return this.version;
    }

    public final String component2() {
        return this.action;
    }

    public final int component3() {
        return this.type;
    }

    public final MoonBonusActionDto copy(int i, String action, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new MoonBonusActionDto(i, action, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MoonBonusActionDto) {
            MoonBonusActionDto moonBonusActionDto = (MoonBonusActionDto) obj;
            return this.version == moonBonusActionDto.version && Intrinsics.areEqual(this.action, moonBonusActionDto.action) && this.type == moonBonusActionDto.type;
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.version) * 31) + this.action.hashCode()) * 31) + Integer.hashCode(this.type);
    }

    public String toString() {
        int i = this.version;
        String str = this.action;
        return "MoonBonusActionDto(version=" + i + ", action=" + str + ", type=" + this.type + ")";
    }

    public MoonBonusActionDto(int i, String action, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.version = i;
        this.action = action;
        this.type = i2;
    }

    public MoonBonusActionDto(int i, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, str, i2);
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getAction() {
        return this.action;
    }

    public final int getType() {
        return this.type;
    }
}
