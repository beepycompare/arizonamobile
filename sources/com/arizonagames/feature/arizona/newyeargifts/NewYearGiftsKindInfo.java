package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsKindInfo;", "", "giftKind", "", FishingGameProtocol.CATCH_TYPE_ITEM, "totalSlots", "<init>", "(ILjava/lang/Integer;I)V", "getGiftKind", "()I", "getItem", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalSlots", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;I)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsKindInfo;", "equals", "", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsKindInfo {
    private final int giftKind;
    private final Integer item;
    private final int totalSlots;

    public static NewYearGiftsKindInfo copy$default(NewYearGiftsKindInfo newYearGiftsKindInfo, int i, Integer num, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = newYearGiftsKindInfo.giftKind;
        }
        if ((i3 & 2) != 0) {
            num = newYearGiftsKindInfo.item;
        }
        if ((i3 & 4) != 0) {
            i2 = newYearGiftsKindInfo.totalSlots;
        }
        return newYearGiftsKindInfo.copy(i, num, i2);
    }

    public final int component1() {
        return this.giftKind;
    }

    public final Integer component2() {
        return this.item;
    }

    public final int component3() {
        return this.totalSlots;
    }

    public final NewYearGiftsKindInfo copy(int i, Integer num, int i2) {
        return new NewYearGiftsKindInfo(i, num, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsKindInfo) {
            NewYearGiftsKindInfo newYearGiftsKindInfo = (NewYearGiftsKindInfo) obj;
            return this.giftKind == newYearGiftsKindInfo.giftKind && Intrinsics.areEqual(this.item, newYearGiftsKindInfo.item) && this.totalSlots == newYearGiftsKindInfo.totalSlots;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.giftKind) * 31;
        Integer num = this.item;
        return ((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.totalSlots);
    }

    public String toString() {
        int i = this.giftKind;
        Integer num = this.item;
        return "NewYearGiftsKindInfo(giftKind=" + i + ", item=" + num + ", totalSlots=" + this.totalSlots + ")";
    }

    public NewYearGiftsKindInfo(int i, Integer num, int i2) {
        this.giftKind = i;
        this.item = num;
        this.totalSlots = i2;
    }

    public final int getGiftKind() {
        return this.giftKind;
    }

    public final Integer getItem() {
        return this.item;
    }

    public final int getTotalSlots() {
        return this.totalSlots;
    }
}
