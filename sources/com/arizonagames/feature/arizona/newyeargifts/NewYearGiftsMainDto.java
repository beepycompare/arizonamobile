package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006$"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainDto;", "", "selectedKind", "", "canOpen", "", "canOpenStatistics", "gifts", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsQuantityDto;", "possiblePrizes", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsPossiblePrizeDto;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)V", "getSelectedKind", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCanOpen", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanOpenStatistics", "getGifts", "()Ljava/util/List;", "getPossiblePrizes", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainDto;", "equals", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMainDto {
    private final Boolean canOpen;
    private final Boolean canOpenStatistics;
    private final List<NewYearGiftsQuantityDto> gifts;
    private final List<NewYearGiftsPossiblePrizeDto> possiblePrizes;
    private final Integer selectedKind;

    public NewYearGiftsMainDto() {
        this(null, null, null, null, null, 31, null);
    }

    public static NewYearGiftsMainDto copy$default(NewYearGiftsMainDto newYearGiftsMainDto, Integer num, Boolean bool, Boolean bool2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsMainDto.selectedKind;
        }
        if ((i & 2) != 0) {
            bool = newYearGiftsMainDto.canOpen;
        }
        if ((i & 4) != 0) {
            bool2 = newYearGiftsMainDto.canOpenStatistics;
        }
        List<NewYearGiftsQuantityDto> list3 = list;
        if ((i & 8) != 0) {
            list3 = newYearGiftsMainDto.gifts;
        }
        List<NewYearGiftsPossiblePrizeDto> list4 = list2;
        if ((i & 16) != 0) {
            list4 = newYearGiftsMainDto.possiblePrizes;
        }
        List list5 = list4;
        Boolean bool3 = bool2;
        return newYearGiftsMainDto.copy(num, bool, bool3, list3, list5);
    }

    public final Integer component1() {
        return this.selectedKind;
    }

    public final Boolean component2() {
        return this.canOpen;
    }

    public final Boolean component3() {
        return this.canOpenStatistics;
    }

    public final List<NewYearGiftsQuantityDto> component4() {
        return this.gifts;
    }

    public final List<NewYearGiftsPossiblePrizeDto> component5() {
        return this.possiblePrizes;
    }

    public final NewYearGiftsMainDto copy(Integer num, Boolean bool, Boolean bool2, List<NewYearGiftsQuantityDto> list, List<NewYearGiftsPossiblePrizeDto> list2) {
        return new NewYearGiftsMainDto(num, bool, bool2, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsMainDto) {
            NewYearGiftsMainDto newYearGiftsMainDto = (NewYearGiftsMainDto) obj;
            return Intrinsics.areEqual(this.selectedKind, newYearGiftsMainDto.selectedKind) && Intrinsics.areEqual(this.canOpen, newYearGiftsMainDto.canOpen) && Intrinsics.areEqual(this.canOpenStatistics, newYearGiftsMainDto.canOpenStatistics) && Intrinsics.areEqual(this.gifts, newYearGiftsMainDto.gifts) && Intrinsics.areEqual(this.possiblePrizes, newYearGiftsMainDto.possiblePrizes);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.selectedKind;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.canOpen;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canOpenStatistics;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<NewYearGiftsQuantityDto> list = this.gifts;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<NewYearGiftsPossiblePrizeDto> list2 = this.possiblePrizes;
        return hashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.selectedKind;
        Boolean bool = this.canOpen;
        Boolean bool2 = this.canOpenStatistics;
        List<NewYearGiftsQuantityDto> list = this.gifts;
        return "NewYearGiftsMainDto(selectedKind=" + num + ", canOpen=" + bool + ", canOpenStatistics=" + bool2 + ", gifts=" + list + ", possiblePrizes=" + this.possiblePrizes + ")";
    }

    public NewYearGiftsMainDto(Integer num, Boolean bool, Boolean bool2, List<NewYearGiftsQuantityDto> list, List<NewYearGiftsPossiblePrizeDto> list2) {
        this.selectedKind = num;
        this.canOpen = bool;
        this.canOpenStatistics = bool2;
        this.gifts = list;
        this.possiblePrizes = list2;
    }

    public NewYearGiftsMainDto(Integer num, Boolean bool, Boolean bool2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2);
    }

    public final Integer getSelectedKind() {
        return this.selectedKind;
    }

    public final Boolean getCanOpen() {
        return this.canOpen;
    }

    public final Boolean getCanOpenStatistics() {
        return this.canOpenStatistics;
    }

    public final List<NewYearGiftsQuantityDto> getGifts() {
        return this.gifts;
    }

    public final List<NewYearGiftsPossiblePrizeDto> getPossiblePrizes() {
        return this.possiblePrizes;
    }
}
