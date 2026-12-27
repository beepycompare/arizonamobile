package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;", "", FishingGameProtocol.CATCH_TYPE_ITEM, "", "rarity", "amount", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRarity", "getAmount", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsBestPrizeDto {
    private final String amount;
    private final Integer item;
    private final Integer rarity;

    public NewYearGiftsBestPrizeDto() {
        this(null, null, null, 7, null);
    }

    public static NewYearGiftsBestPrizeDto copy$default(NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto, Integer num, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsBestPrizeDto.item;
        }
        if ((i & 2) != 0) {
            num2 = newYearGiftsBestPrizeDto.rarity;
        }
        if ((i & 4) != 0) {
            str = newYearGiftsBestPrizeDto.amount;
        }
        return newYearGiftsBestPrizeDto.copy(num, num2, str);
    }

    public final Integer component1() {
        return this.item;
    }

    public final Integer component2() {
        return this.rarity;
    }

    public final String component3() {
        return this.amount;
    }

    public final NewYearGiftsBestPrizeDto copy(Integer num, Integer num2, String str) {
        return new NewYearGiftsBestPrizeDto(num, num2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsBestPrizeDto) {
            NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto = (NewYearGiftsBestPrizeDto) obj;
            return Intrinsics.areEqual(this.item, newYearGiftsBestPrizeDto.item) && Intrinsics.areEqual(this.rarity, newYearGiftsBestPrizeDto.rarity) && Intrinsics.areEqual(this.amount, newYearGiftsBestPrizeDto.amount);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.item;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rarity;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.amount;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.item;
        Integer num2 = this.rarity;
        return "NewYearGiftsBestPrizeDto(item=" + num + ", rarity=" + num2 + ", amount=" + this.amount + ")";
    }

    public NewYearGiftsBestPrizeDto(Integer num, Integer num2, String str) {
        this.item = num;
        this.rarity = num2;
        this.amount = str;
    }

    public NewYearGiftsBestPrizeDto(Integer num, Integer num2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str);
    }

    public final Integer getItem() {
        return this.item;
    }

    public final Integer getRarity() {
        return this.rarity;
    }

    public final String getAmount() {
        return this.amount;
    }
}
