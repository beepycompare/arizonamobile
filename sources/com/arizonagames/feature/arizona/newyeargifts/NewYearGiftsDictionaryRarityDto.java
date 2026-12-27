package com.arizonagames.feature.arizona.newyeargifts;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRarityDto;", "", "rarity", "", Constants.ScionAnalytics.PARAM_LABEL, "", "color", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getRarity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLabel", "()Ljava/lang/String;", "getColor", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryRarityDto;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionaryRarityDto {
    private final String color;
    private final String label;
    private final Integer rarity;

    public NewYearGiftsDictionaryRarityDto() {
        this(null, null, null, 7, null);
    }

    public static NewYearGiftsDictionaryRarityDto copy$default(NewYearGiftsDictionaryRarityDto newYearGiftsDictionaryRarityDto, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsDictionaryRarityDto.rarity;
        }
        if ((i & 2) != 0) {
            str = newYearGiftsDictionaryRarityDto.label;
        }
        if ((i & 4) != 0) {
            str2 = newYearGiftsDictionaryRarityDto.color;
        }
        return newYearGiftsDictionaryRarityDto.copy(num, str, str2);
    }

    public final Integer component1() {
        return this.rarity;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.color;
    }

    public final NewYearGiftsDictionaryRarityDto copy(Integer num, String str, String str2) {
        return new NewYearGiftsDictionaryRarityDto(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDictionaryRarityDto) {
            NewYearGiftsDictionaryRarityDto newYearGiftsDictionaryRarityDto = (NewYearGiftsDictionaryRarityDto) obj;
            return Intrinsics.areEqual(this.rarity, newYearGiftsDictionaryRarityDto.rarity) && Intrinsics.areEqual(this.label, newYearGiftsDictionaryRarityDto.label) && Intrinsics.areEqual(this.color, newYearGiftsDictionaryRarityDto.color);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.rarity;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.label;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.color;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.rarity;
        String str = this.label;
        return "NewYearGiftsDictionaryRarityDto(rarity=" + num + ", label=" + str + ", color=" + this.color + ")";
    }

    public NewYearGiftsDictionaryRarityDto(Integer num, String str, String str2) {
        this.rarity = num;
        this.label = str;
        this.color = str2;
    }

    public NewYearGiftsDictionaryRarityDto(Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final Integer getRarity() {
        return this.rarity;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getColor() {
        return this.color;
    }
}
