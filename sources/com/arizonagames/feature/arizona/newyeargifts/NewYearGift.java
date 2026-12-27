package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "", "giftKind", "", "itemId", "count", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;)V", "getGiftKind", "()I", "getItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCount", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;Ljava/lang/String;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "equals", "", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGift {
    private final String count;
    private final int giftKind;
    private final Integer itemId;

    public static NewYearGift copy$default(NewYearGift newYearGift, int i, Integer num, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = newYearGift.giftKind;
        }
        if ((i2 & 2) != 0) {
            num = newYearGift.itemId;
        }
        if ((i2 & 4) != 0) {
            str = newYearGift.count;
        }
        return newYearGift.copy(i, num, str);
    }

    public final int component1() {
        return this.giftKind;
    }

    public final Integer component2() {
        return this.itemId;
    }

    public final String component3() {
        return this.count;
    }

    public final NewYearGift copy(int i, Integer num, String count) {
        Intrinsics.checkNotNullParameter(count, "count");
        return new NewYearGift(i, num, count);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGift) {
            NewYearGift newYearGift = (NewYearGift) obj;
            return this.giftKind == newYearGift.giftKind && Intrinsics.areEqual(this.itemId, newYearGift.itemId) && Intrinsics.areEqual(this.count, newYearGift.count);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.giftKind) * 31;
        Integer num = this.itemId;
        return ((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.count.hashCode();
    }

    public String toString() {
        int i = this.giftKind;
        Integer num = this.itemId;
        return "NewYearGift(giftKind=" + i + ", itemId=" + num + ", count=" + this.count + ")";
    }

    public NewYearGift(int i, Integer num, String count) {
        Intrinsics.checkNotNullParameter(count, "count");
        this.giftKind = i;
        this.itemId = num;
        this.count = count;
    }

    public final int getGiftKind() {
        return this.giftKind;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final String getCount() {
        return this.count;
    }
}
