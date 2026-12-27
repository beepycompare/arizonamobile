package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;", "", FishingGameProtocol.CATCH_TYPE_ITEM, "", "amount", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAmount", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRewardDto;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsRewardDto {
    private final String amount;
    private final Integer item;

    public NewYearGiftsRewardDto() {
        this(null, null, 3, null);
    }

    public static NewYearGiftsRewardDto copy$default(NewYearGiftsRewardDto newYearGiftsRewardDto, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsRewardDto.item;
        }
        if ((i & 2) != 0) {
            str = newYearGiftsRewardDto.amount;
        }
        return newYearGiftsRewardDto.copy(num, str);
    }

    public final Integer component1() {
        return this.item;
    }

    public final String component2() {
        return this.amount;
    }

    public final NewYearGiftsRewardDto copy(Integer num, String str) {
        return new NewYearGiftsRewardDto(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsRewardDto) {
            NewYearGiftsRewardDto newYearGiftsRewardDto = (NewYearGiftsRewardDto) obj;
            return Intrinsics.areEqual(this.item, newYearGiftsRewardDto.item) && Intrinsics.areEqual(this.amount, newYearGiftsRewardDto.amount);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.item;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.amount;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.item;
        return "NewYearGiftsRewardDto(item=" + num + ", amount=" + this.amount + ")";
    }

    public NewYearGiftsRewardDto(Integer num, String str) {
        this.item = num;
        this.amount = str;
    }

    public NewYearGiftsRewardDto(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
    }

    public final Integer getItem() {
        return this.item;
    }

    public final String getAmount() {
        return this.amount;
    }
}
