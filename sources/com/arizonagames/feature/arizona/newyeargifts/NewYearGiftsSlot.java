package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlot;", "", "slot", "", "rarity", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "reward", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "(ILcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;)V", "getSlot", "()I", "getRarity", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsRarity;", "getReward", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsSlot {
    private final NewYearGiftsRarity rarity;
    private final NewYearGiftPrize reward;
    private final int slot;

    public static NewYearGiftsSlot copy$default(NewYearGiftsSlot newYearGiftsSlot, int i, NewYearGiftsRarity newYearGiftsRarity, NewYearGiftPrize newYearGiftPrize, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = newYearGiftsSlot.slot;
        }
        if ((i2 & 2) != 0) {
            newYearGiftsRarity = newYearGiftsSlot.rarity;
        }
        if ((i2 & 4) != 0) {
            newYearGiftPrize = newYearGiftsSlot.reward;
        }
        return newYearGiftsSlot.copy(i, newYearGiftsRarity, newYearGiftPrize);
    }

    public final int component1() {
        return this.slot;
    }

    public final NewYearGiftsRarity component2() {
        return this.rarity;
    }

    public final NewYearGiftPrize component3() {
        return this.reward;
    }

    public final NewYearGiftsSlot copy(int i, NewYearGiftsRarity rarity, NewYearGiftPrize newYearGiftPrize) {
        Intrinsics.checkNotNullParameter(rarity, "rarity");
        return new NewYearGiftsSlot(i, rarity, newYearGiftPrize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsSlot) {
            NewYearGiftsSlot newYearGiftsSlot = (NewYearGiftsSlot) obj;
            return this.slot == newYearGiftsSlot.slot && Intrinsics.areEqual(this.rarity, newYearGiftsSlot.rarity) && Intrinsics.areEqual(this.reward, newYearGiftsSlot.reward);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.slot) * 31) + this.rarity.hashCode()) * 31;
        NewYearGiftPrize newYearGiftPrize = this.reward;
        return hashCode + (newYearGiftPrize == null ? 0 : newYearGiftPrize.hashCode());
    }

    public String toString() {
        int i = this.slot;
        NewYearGiftsRarity newYearGiftsRarity = this.rarity;
        return "NewYearGiftsSlot(slot=" + i + ", rarity=" + newYearGiftsRarity + ", reward=" + this.reward + ")";
    }

    public NewYearGiftsSlot(int i, NewYearGiftsRarity rarity, NewYearGiftPrize newYearGiftPrize) {
        Intrinsics.checkNotNullParameter(rarity, "rarity");
        this.slot = i;
        this.rarity = rarity;
        this.reward = newYearGiftPrize;
    }

    public final int getSlot() {
        return this.slot;
    }

    public final NewYearGiftsRarity getRarity() {
        return this.rarity;
    }

    public final NewYearGiftPrize getReward() {
        return this.reward;
    }
}
