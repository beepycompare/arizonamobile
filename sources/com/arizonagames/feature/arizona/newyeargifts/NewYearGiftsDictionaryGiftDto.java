package com.arizonagames.feature.arizona.newyeargifts;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryGiftDto;", "", "giftKind", "", FishingGameProtocol.CATCH_TYPE_ITEM, "toyItem", "totalSlots", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getGiftKind", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItem", "getToyItem", "getTotalSlots", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDictionaryGiftDto;", "equals", "", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDictionaryGiftDto {
    private final Integer giftKind;
    private final Integer item;
    private final Integer totalSlots;
    private final Integer toyItem;

    public NewYearGiftsDictionaryGiftDto() {
        this(null, null, null, null, 15, null);
    }

    public static NewYearGiftsDictionaryGiftDto copy$default(NewYearGiftsDictionaryGiftDto newYearGiftsDictionaryGiftDto, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsDictionaryGiftDto.giftKind;
        }
        if ((i & 2) != 0) {
            num2 = newYearGiftsDictionaryGiftDto.item;
        }
        if ((i & 4) != 0) {
            num3 = newYearGiftsDictionaryGiftDto.toyItem;
        }
        if ((i & 8) != 0) {
            num4 = newYearGiftsDictionaryGiftDto.totalSlots;
        }
        return newYearGiftsDictionaryGiftDto.copy(num, num2, num3, num4);
    }

    public final Integer component1() {
        return this.giftKind;
    }

    public final Integer component2() {
        return this.item;
    }

    public final Integer component3() {
        return this.toyItem;
    }

    public final Integer component4() {
        return this.totalSlots;
    }

    public final NewYearGiftsDictionaryGiftDto copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new NewYearGiftsDictionaryGiftDto(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDictionaryGiftDto) {
            NewYearGiftsDictionaryGiftDto newYearGiftsDictionaryGiftDto = (NewYearGiftsDictionaryGiftDto) obj;
            return Intrinsics.areEqual(this.giftKind, newYearGiftsDictionaryGiftDto.giftKind) && Intrinsics.areEqual(this.item, newYearGiftsDictionaryGiftDto.item) && Intrinsics.areEqual(this.toyItem, newYearGiftsDictionaryGiftDto.toyItem) && Intrinsics.areEqual(this.totalSlots, newYearGiftsDictionaryGiftDto.totalSlots);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.giftKind;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.item;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.toyItem;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.totalSlots;
        return hashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.giftKind;
        Integer num2 = this.item;
        Integer num3 = this.toyItem;
        return "NewYearGiftsDictionaryGiftDto(giftKind=" + num + ", item=" + num2 + ", toyItem=" + num3 + ", totalSlots=" + this.totalSlots + ")";
    }

    public NewYearGiftsDictionaryGiftDto(Integer num, Integer num2, Integer num3, Integer num4) {
        this.giftKind = num;
        this.item = num2;
        this.toyItem = num3;
        this.totalSlots = num4;
    }

    public NewYearGiftsDictionaryGiftDto(Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : num4);
    }

    public final Integer getGiftKind() {
        return this.giftKind;
    }

    public final Integer getItem() {
        return this.item;
    }

    public final Integer getToyItem() {
        return this.toyItem;
    }

    public final Integer getTotalSlots() {
        return this.totalSlots;
    }
}
