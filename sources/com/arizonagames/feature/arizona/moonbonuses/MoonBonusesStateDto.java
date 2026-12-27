package com.arizonagames.feature.arizona.moonbonuses;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusesStateDto;", "", "bonuses", "", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusDto;", "<init>", "(Ljava/util/List;)V", "getBonuses", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusesStateDto {
    private final List<MoonBonusDto> bonuses;

    public MoonBonusesStateDto() {
        this(null, 1, null);
    }

    public static MoonBonusesStateDto copy$default(MoonBonusesStateDto moonBonusesStateDto, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = moonBonusesStateDto.bonuses;
        }
        return moonBonusesStateDto.copy(list);
    }

    public final List<MoonBonusDto> component1() {
        return this.bonuses;
    }

    public final MoonBonusesStateDto copy(List<MoonBonusDto> list) {
        return new MoonBonusesStateDto(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MoonBonusesStateDto) && Intrinsics.areEqual(this.bonuses, ((MoonBonusesStateDto) obj).bonuses);
    }

    public int hashCode() {
        List<MoonBonusDto> list = this.bonuses;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "MoonBonusesStateDto(bonuses=" + this.bonuses + ")";
    }

    public MoonBonusesStateDto(List<MoonBonusDto> list) {
        this.bonuses = list;
    }

    public MoonBonusesStateDto(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public final List<MoonBonusDto> getBonuses() {
        return this.bonuses;
    }
}
