package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "", "itemId", "", "rarity", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "amount", "", "<init>", "(Ljava/lang/Integer;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;Ljava/lang/String;)V", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRarity", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "getAmount", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftPrize {
    private final String amount;
    private final Integer itemId;
    private final NewYearGiftsRarity rarity;

    public static NewYearGiftPrize copy$default(NewYearGiftPrize newYearGiftPrize, Integer num, NewYearGiftsRarity newYearGiftsRarity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftPrize.itemId;
        }
        if ((i & 2) != 0) {
            newYearGiftsRarity = newYearGiftPrize.rarity;
        }
        if ((i & 4) != 0) {
            str = newYearGiftPrize.amount;
        }
        return newYearGiftPrize.copy(num, newYearGiftsRarity, str);
    }

    public final Integer component1() {
        return this.itemId;
    }

    public final NewYearGiftsRarity component2() {
        return this.rarity;
    }

    public final String component3() {
        return this.amount;
    }

    public final NewYearGiftPrize copy(Integer num, NewYearGiftsRarity rarity, String str) {
        Intrinsics.checkNotNullParameter(rarity, "rarity");
        return new NewYearGiftPrize(num, rarity, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftPrize) {
            NewYearGiftPrize newYearGiftPrize = (NewYearGiftPrize) obj;
            return Intrinsics.areEqual(this.itemId, newYearGiftPrize.itemId) && Intrinsics.areEqual(this.rarity, newYearGiftPrize.rarity) && Intrinsics.areEqual(this.amount, newYearGiftPrize.amount);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.itemId;
        int hashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.rarity.hashCode()) * 31;
        String str = this.amount;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.itemId;
        NewYearGiftsRarity newYearGiftsRarity = this.rarity;
        return "NewYearGiftPrize(itemId=" + num + ", rarity=" + newYearGiftsRarity + ", amount=" + this.amount + ")";
    }

    public NewYearGiftPrize(Integer num, NewYearGiftsRarity rarity, String str) {
        Intrinsics.checkNotNullParameter(rarity, "rarity");
        this.itemId = num;
        this.rarity = rarity;
        this.amount = str;
    }

    public NewYearGiftPrize(Integer num, NewYearGiftsRarity newYearGiftsRarity, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, newYearGiftsRarity, (i & 4) != 0 ? null : str);
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final NewYearGiftsRarity getRarity() {
        return this.rarity;
    }

    public final String getAmount() {
        return this.amount;
    }
}
