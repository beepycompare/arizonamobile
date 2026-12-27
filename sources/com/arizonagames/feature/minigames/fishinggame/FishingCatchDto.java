package com.arizonagames.feature.minigames.fishinggame;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0080\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006*"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;", "", "type", "", "name", "itemId", "", "rarity", "trophy", "", "newSpecies", "special", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getName", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRarity", "getTrophy", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNewSpecies", "getSpecial", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/fishinggame/FishingCatchDto;", "equals", "other", "hashCode", "toString", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingCatchDto {
    private final String description;
    private final Integer itemId;
    private final String name;
    private final Boolean newSpecies;
    private final String rarity;
    private final Boolean special;
    private final Boolean trophy;
    private final String type;

    public FishingCatchDto() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static FishingCatchDto copy$default(FishingCatchDto fishingCatchDto, String str, String str2, Integer num, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fishingCatchDto.type;
        }
        if ((i & 2) != 0) {
            str2 = fishingCatchDto.name;
        }
        if ((i & 4) != 0) {
            num = fishingCatchDto.itemId;
        }
        if ((i & 8) != 0) {
            str3 = fishingCatchDto.rarity;
        }
        if ((i & 16) != 0) {
            bool = fishingCatchDto.trophy;
        }
        if ((i & 32) != 0) {
            bool2 = fishingCatchDto.newSpecies;
        }
        if ((i & 64) != 0) {
            bool3 = fishingCatchDto.special;
        }
        if ((i & 128) != 0) {
            str4 = fishingCatchDto.description;
        }
        Boolean bool4 = bool3;
        String str5 = str4;
        Boolean bool5 = bool;
        Boolean bool6 = bool2;
        return fishingCatchDto.copy(str, str2, num, str3, bool5, bool6, bool4, str5);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.name;
    }

    public final Integer component3() {
        return this.itemId;
    }

    public final String component4() {
        return this.rarity;
    }

    public final Boolean component5() {
        return this.trophy;
    }

    public final Boolean component6() {
        return this.newSpecies;
    }

    public final Boolean component7() {
        return this.special;
    }

    public final String component8() {
        return this.description;
    }

    public final FishingCatchDto copy(String str, String str2, Integer num, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4) {
        return new FishingCatchDto(str, str2, num, str3, bool, bool2, bool3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishingCatchDto) {
            FishingCatchDto fishingCatchDto = (FishingCatchDto) obj;
            return Intrinsics.areEqual(this.type, fishingCatchDto.type) && Intrinsics.areEqual(this.name, fishingCatchDto.name) && Intrinsics.areEqual(this.itemId, fishingCatchDto.itemId) && Intrinsics.areEqual(this.rarity, fishingCatchDto.rarity) && Intrinsics.areEqual(this.trophy, fishingCatchDto.trophy) && Intrinsics.areEqual(this.newSpecies, fishingCatchDto.newSpecies) && Intrinsics.areEqual(this.special, fishingCatchDto.special) && Intrinsics.areEqual(this.description, fishingCatchDto.description);
        }
        return false;
    }

    public int hashCode() {
        String str = this.type;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.itemId;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.rarity;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.trophy;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.newSpecies;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.special;
        int hashCode7 = (hashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.description;
        return hashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.type;
        String str2 = this.name;
        Integer num = this.itemId;
        String str3 = this.rarity;
        Boolean bool = this.trophy;
        Boolean bool2 = this.newSpecies;
        Boolean bool3 = this.special;
        return "FishingCatchDto(type=" + str + ", name=" + str2 + ", itemId=" + num + ", rarity=" + str3 + ", trophy=" + bool + ", newSpecies=" + bool2 + ", special=" + bool3 + ", description=" + this.description + ")";
    }

    public FishingCatchDto(String str, String str2, Integer num, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4) {
        this.type = str;
        this.name = str2;
        this.itemId = num;
        this.rarity = str3;
        this.trophy = bool;
        this.newSpecies = bool2;
        this.special = bool3;
        this.description = str4;
    }

    public FishingCatchDto(String str, String str2, Integer num, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : str4);
    }

    public final String getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final String getRarity() {
        return this.rarity;
    }

    public final Boolean getTrophy() {
        return this.trophy;
    }

    public final Boolean getNewSpecies() {
        return this.newSpecies;
    }

    public final Boolean getSpecial() {
        return this.special;
    }

    public final String getDescription() {
        return this.description;
    }
}
