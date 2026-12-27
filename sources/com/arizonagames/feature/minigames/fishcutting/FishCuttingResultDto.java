package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingResultDto;", "", "accepted", "", "jars", "", "roe", "", "quality", "clean", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getAccepted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJars", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRoe", "()Ljava/lang/String;", "getQuality", "getClean", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingResultDto;", "equals", "other", "hashCode", "toString", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingResultDto {
    private final Boolean accepted;
    private final Boolean clean;
    private final Integer jars;
    private final Integer quality;
    private final String roe;

    public FishCuttingResultDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static FishCuttingResultDto copy$default(FishCuttingResultDto fishCuttingResultDto, Boolean bool, Integer num, String str, Integer num2, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = fishCuttingResultDto.accepted;
        }
        if ((i & 2) != 0) {
            num = fishCuttingResultDto.jars;
        }
        if ((i & 4) != 0) {
            str = fishCuttingResultDto.roe;
        }
        if ((i & 8) != 0) {
            num2 = fishCuttingResultDto.quality;
        }
        if ((i & 16) != 0) {
            bool2 = fishCuttingResultDto.clean;
        }
        Boolean bool3 = bool2;
        String str2 = str;
        return fishCuttingResultDto.copy(bool, num, str2, num2, bool3);
    }

    public final Boolean component1() {
        return this.accepted;
    }

    public final Integer component2() {
        return this.jars;
    }

    public final String component3() {
        return this.roe;
    }

    public final Integer component4() {
        return this.quality;
    }

    public final Boolean component5() {
        return this.clean;
    }

    public final FishCuttingResultDto copy(Boolean bool, Integer num, String str, Integer num2, Boolean bool2) {
        return new FishCuttingResultDto(bool, num, str, num2, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishCuttingResultDto) {
            FishCuttingResultDto fishCuttingResultDto = (FishCuttingResultDto) obj;
            return Intrinsics.areEqual(this.accepted, fishCuttingResultDto.accepted) && Intrinsics.areEqual(this.jars, fishCuttingResultDto.jars) && Intrinsics.areEqual(this.roe, fishCuttingResultDto.roe) && Intrinsics.areEqual(this.quality, fishCuttingResultDto.quality) && Intrinsics.areEqual(this.clean, fishCuttingResultDto.clean);
        }
        return false;
    }

    public int hashCode() {
        Boolean bool = this.accepted;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.jars;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.roe;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.quality;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.clean;
        return hashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        Boolean bool = this.accepted;
        Integer num = this.jars;
        String str = this.roe;
        Integer num2 = this.quality;
        return "FishCuttingResultDto(accepted=" + bool + ", jars=" + num + ", roe=" + str + ", quality=" + num2 + ", clean=" + this.clean + ")";
    }

    public FishCuttingResultDto(Boolean bool, Integer num, String str, Integer num2, Boolean bool2) {
        this.accepted = bool;
        this.jars = num;
        this.roe = str;
        this.quality = num2;
        this.clean = bool2;
    }

    public FishCuttingResultDto(Boolean bool, Integer num, String str, Integer num2, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool2);
    }

    public final Boolean getAccepted() {
        return this.accepted;
    }

    public final Integer getJars() {
        return this.jars;
    }

    public final String getRoe() {
        return this.roe;
    }

    public final Integer getQuality() {
        return this.quality;
    }

    public final Boolean getClean() {
        return this.clean;
    }
}
