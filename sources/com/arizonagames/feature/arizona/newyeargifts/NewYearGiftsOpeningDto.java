package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Jh\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpeningDto;", "", "openingID", "", "giftKind", "", "totalSlots", "nextSlot", "completed", "", "canOpenStatistics", "slots", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlotDto;", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "getOpeningID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGiftKind", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalSlots", "getNextSlot", "getCompleted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanOpenStatistics", "getSlots", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpeningDto;", "equals", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsOpeningDto {
    private final Boolean canOpenStatistics;
    private final Boolean completed;
    private final Integer giftKind;
    private final Integer nextSlot;
    private final Long openingID;
    private final List<NewYearGiftsSlotDto> slots;
    private final Integer totalSlots;

    public NewYearGiftsOpeningDto() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static NewYearGiftsOpeningDto copy$default(NewYearGiftsOpeningDto newYearGiftsOpeningDto, Long l, Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = newYearGiftsOpeningDto.openingID;
        }
        if ((i & 2) != 0) {
            num = newYearGiftsOpeningDto.giftKind;
        }
        if ((i & 4) != 0) {
            num2 = newYearGiftsOpeningDto.totalSlots;
        }
        if ((i & 8) != 0) {
            num3 = newYearGiftsOpeningDto.nextSlot;
        }
        if ((i & 16) != 0) {
            bool = newYearGiftsOpeningDto.completed;
        }
        if ((i & 32) != 0) {
            bool2 = newYearGiftsOpeningDto.canOpenStatistics;
        }
        List<NewYearGiftsSlotDto> list2 = list;
        if ((i & 64) != 0) {
            list2 = newYearGiftsOpeningDto.slots;
        }
        Boolean bool3 = bool2;
        List list3 = list2;
        Boolean bool4 = bool;
        Integer num4 = num2;
        return newYearGiftsOpeningDto.copy(l, num, num4, num3, bool4, bool3, list3);
    }

    public final Long component1() {
        return this.openingID;
    }

    public final Integer component2() {
        return this.giftKind;
    }

    public final Integer component3() {
        return this.totalSlots;
    }

    public final Integer component4() {
        return this.nextSlot;
    }

    public final Boolean component5() {
        return this.completed;
    }

    public final Boolean component6() {
        return this.canOpenStatistics;
    }

    public final List<NewYearGiftsSlotDto> component7() {
        return this.slots;
    }

    public final NewYearGiftsOpeningDto copy(Long l, Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2, List<NewYearGiftsSlotDto> list) {
        return new NewYearGiftsOpeningDto(l, num, num2, num3, bool, bool2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsOpeningDto) {
            NewYearGiftsOpeningDto newYearGiftsOpeningDto = (NewYearGiftsOpeningDto) obj;
            return Intrinsics.areEqual(this.openingID, newYearGiftsOpeningDto.openingID) && Intrinsics.areEqual(this.giftKind, newYearGiftsOpeningDto.giftKind) && Intrinsics.areEqual(this.totalSlots, newYearGiftsOpeningDto.totalSlots) && Intrinsics.areEqual(this.nextSlot, newYearGiftsOpeningDto.nextSlot) && Intrinsics.areEqual(this.completed, newYearGiftsOpeningDto.completed) && Intrinsics.areEqual(this.canOpenStatistics, newYearGiftsOpeningDto.canOpenStatistics) && Intrinsics.areEqual(this.slots, newYearGiftsOpeningDto.slots);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.openingID;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.giftKind;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalSlots;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.nextSlot;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.completed;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canOpenStatistics;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<NewYearGiftsSlotDto> list = this.slots;
        return hashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Long l = this.openingID;
        Integer num = this.giftKind;
        Integer num2 = this.totalSlots;
        Integer num3 = this.nextSlot;
        Boolean bool = this.completed;
        Boolean bool2 = this.canOpenStatistics;
        return "NewYearGiftsOpeningDto(openingID=" + l + ", giftKind=" + num + ", totalSlots=" + num2 + ", nextSlot=" + num3 + ", completed=" + bool + ", canOpenStatistics=" + bool2 + ", slots=" + this.slots + ")";
    }

    public NewYearGiftsOpeningDto(Long l, Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2, List<NewYearGiftsSlotDto> list) {
        this.openingID = l;
        this.giftKind = num;
        this.totalSlots = num2;
        this.nextSlot = num3;
        this.completed = bool;
        this.canOpenStatistics = bool2;
        this.slots = list;
    }

    public NewYearGiftsOpeningDto(Long l, Integer num, Integer num2, Integer num3, Boolean bool, Boolean bool2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : list);
    }

    public final Long getOpeningID() {
        return this.openingID;
    }

    public final Integer getGiftKind() {
        return this.giftKind;
    }

    public final Integer getTotalSlots() {
        return this.totalSlots;
    }

    public final Integer getNextSlot() {
        return this.nextSlot;
    }

    public final Boolean getCompleted() {
        return this.completed;
    }

    public final Boolean getCanOpenStatistics() {
        return this.canOpenStatistics;
    }

    public final List<NewYearGiftsSlotDto> getSlots() {
        return this.slots;
    }
}
