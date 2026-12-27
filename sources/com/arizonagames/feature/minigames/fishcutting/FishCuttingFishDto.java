package com.arizonagames.feature.minigames.fishcutting;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;", "", "key", "", "itemId", "", "name", "rarity", "roe", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "getRarity", "getRoe", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/arizonagames/feature/minigames/fishcutting/FishCuttingFishDto;", "equals", "", "other", "hashCode", "toString", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishCuttingFishDto {
    private final Integer itemId;
    private final String key;
    private final String name;
    private final String rarity;
    private final String roe;

    public FishCuttingFishDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static FishCuttingFishDto copy$default(FishCuttingFishDto fishCuttingFishDto, String str, Integer num, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fishCuttingFishDto.key;
        }
        if ((i & 2) != 0) {
            num = fishCuttingFishDto.itemId;
        }
        if ((i & 4) != 0) {
            str2 = fishCuttingFishDto.name;
        }
        if ((i & 8) != 0) {
            str3 = fishCuttingFishDto.rarity;
        }
        if ((i & 16) != 0) {
            str4 = fishCuttingFishDto.roe;
        }
        String str5 = str4;
        String str6 = str2;
        return fishCuttingFishDto.copy(str, num, str6, str3, str5);
    }

    public final String component1() {
        return this.key;
    }

    public final Integer component2() {
        return this.itemId;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.rarity;
    }

    public final String component5() {
        return this.roe;
    }

    public final FishCuttingFishDto copy(String str, Integer num, String str2, String str3, String str4) {
        return new FishCuttingFishDto(str, num, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FishCuttingFishDto) {
            FishCuttingFishDto fishCuttingFishDto = (FishCuttingFishDto) obj;
            return Intrinsics.areEqual(this.key, fishCuttingFishDto.key) && Intrinsics.areEqual(this.itemId, fishCuttingFishDto.itemId) && Intrinsics.areEqual(this.name, fishCuttingFishDto.name) && Intrinsics.areEqual(this.rarity, fishCuttingFishDto.rarity) && Intrinsics.areEqual(this.roe, fishCuttingFishDto.roe);
        }
        return false;
    }

    public int hashCode() {
        String str = this.key;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.itemId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.name;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rarity;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.roe;
        return hashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.key;
        Integer num = this.itemId;
        String str2 = this.name;
        String str3 = this.rarity;
        return "FishCuttingFishDto(key=" + str + ", itemId=" + num + ", name=" + str2 + ", rarity=" + str3 + ", roe=" + this.roe + ")";
    }

    public FishCuttingFishDto(String str, Integer num, String str2, String str3, String str4) {
        this.key = str;
        this.itemId = num;
        this.name = str2;
        this.rarity = str3;
        this.roe = str4;
    }

    public FishCuttingFishDto(String str, Integer num, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }

    public final String getKey() {
        return this.key;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRarity() {
        return this.rarity;
    }

    public final String getRoe() {
        return this.roe;
    }
}
