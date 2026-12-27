package com.arizonagames.feature.arizona.newyeargifts;

import androidx.core.app.FrameMetricsAggregator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\b\u0080\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0080\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00062"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatisticsDto;", "", "totalOpened", "", "selectedKind", "", "canReset", "", "gifts", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenedDto;", "totalPrizes", "money", "azCoins", "ngCoins", "bestPrize", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;)V", "getTotalOpened", "()Ljava/lang/String;", "getSelectedKind", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCanReset", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGifts", "()Ljava/util/List;", "getTotalPrizes", "getMoney", "getAzCoins", "getNgCoins", "getBestPrize", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsBestPrizeDto;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatisticsDto;", "equals", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsStatisticsDto {
    private final String azCoins;
    private final NewYearGiftsBestPrizeDto bestPrize;
    private final Boolean canReset;
    private final List<NewYearGiftsOpenedDto> gifts;
    private final String money;
    private final String ngCoins;
    private final Integer selectedKind;
    private final String totalOpened;
    private final String totalPrizes;

    public NewYearGiftsStatisticsDto() {
        this(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public static NewYearGiftsStatisticsDto copy$default(NewYearGiftsStatisticsDto newYearGiftsStatisticsDto, String str, Integer num, Boolean bool, List list, String str2, String str3, String str4, String str5, NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newYearGiftsStatisticsDto.totalOpened;
        }
        if ((i & 2) != 0) {
            num = newYearGiftsStatisticsDto.selectedKind;
        }
        if ((i & 4) != 0) {
            bool = newYearGiftsStatisticsDto.canReset;
        }
        List<NewYearGiftsOpenedDto> list2 = list;
        if ((i & 8) != 0) {
            list2 = newYearGiftsStatisticsDto.gifts;
        }
        if ((i & 16) != 0) {
            str2 = newYearGiftsStatisticsDto.totalPrizes;
        }
        if ((i & 32) != 0) {
            str3 = newYearGiftsStatisticsDto.money;
        }
        if ((i & 64) != 0) {
            str4 = newYearGiftsStatisticsDto.azCoins;
        }
        if ((i & 128) != 0) {
            str5 = newYearGiftsStatisticsDto.ngCoins;
        }
        if ((i & 256) != 0) {
            newYearGiftsBestPrizeDto = newYearGiftsStatisticsDto.bestPrize;
        }
        String str6 = str5;
        NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto2 = newYearGiftsBestPrizeDto;
        String str7 = str3;
        String str8 = str4;
        String str9 = str2;
        Boolean bool2 = bool;
        return newYearGiftsStatisticsDto.copy(str, num, bool2, list2, str9, str7, str8, str6, newYearGiftsBestPrizeDto2);
    }

    public final String component1() {
        return this.totalOpened;
    }

    public final Integer component2() {
        return this.selectedKind;
    }

    public final Boolean component3() {
        return this.canReset;
    }

    public final List<NewYearGiftsOpenedDto> component4() {
        return this.gifts;
    }

    public final String component5() {
        return this.totalPrizes;
    }

    public final String component6() {
        return this.money;
    }

    public final String component7() {
        return this.azCoins;
    }

    public final String component8() {
        return this.ngCoins;
    }

    public final NewYearGiftsBestPrizeDto component9() {
        return this.bestPrize;
    }

    public final NewYearGiftsStatisticsDto copy(String str, Integer num, Boolean bool, List<NewYearGiftsOpenedDto> list, String str2, String str3, String str4, String str5, NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto) {
        return new NewYearGiftsStatisticsDto(str, num, bool, list, str2, str3, str4, str5, newYearGiftsBestPrizeDto);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsStatisticsDto) {
            NewYearGiftsStatisticsDto newYearGiftsStatisticsDto = (NewYearGiftsStatisticsDto) obj;
            return Intrinsics.areEqual(this.totalOpened, newYearGiftsStatisticsDto.totalOpened) && Intrinsics.areEqual(this.selectedKind, newYearGiftsStatisticsDto.selectedKind) && Intrinsics.areEqual(this.canReset, newYearGiftsStatisticsDto.canReset) && Intrinsics.areEqual(this.gifts, newYearGiftsStatisticsDto.gifts) && Intrinsics.areEqual(this.totalPrizes, newYearGiftsStatisticsDto.totalPrizes) && Intrinsics.areEqual(this.money, newYearGiftsStatisticsDto.money) && Intrinsics.areEqual(this.azCoins, newYearGiftsStatisticsDto.azCoins) && Intrinsics.areEqual(this.ngCoins, newYearGiftsStatisticsDto.ngCoins) && Intrinsics.areEqual(this.bestPrize, newYearGiftsStatisticsDto.bestPrize);
        }
        return false;
    }

    public int hashCode() {
        String str = this.totalOpened;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.selectedKind;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.canReset;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<NewYearGiftsOpenedDto> list = this.gifts;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.totalPrizes;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.money;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.azCoins;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ngCoins;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto = this.bestPrize;
        return hashCode8 + (newYearGiftsBestPrizeDto != null ? newYearGiftsBestPrizeDto.hashCode() : 0);
    }

    public String toString() {
        String str = this.totalOpened;
        Integer num = this.selectedKind;
        Boolean bool = this.canReset;
        List<NewYearGiftsOpenedDto> list = this.gifts;
        String str2 = this.totalPrizes;
        String str3 = this.money;
        String str4 = this.azCoins;
        String str5 = this.ngCoins;
        return "NewYearGiftsStatisticsDto(totalOpened=" + str + ", selectedKind=" + num + ", canReset=" + bool + ", gifts=" + list + ", totalPrizes=" + str2 + ", money=" + str3 + ", azCoins=" + str4 + ", ngCoins=" + str5 + ", bestPrize=" + this.bestPrize + ")";
    }

    public NewYearGiftsStatisticsDto(String str, Integer num, Boolean bool, List<NewYearGiftsOpenedDto> list, String str2, String str3, String str4, String str5, NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto) {
        this.totalOpened = str;
        this.selectedKind = num;
        this.canReset = bool;
        this.gifts = list;
        this.totalPrizes = str2;
        this.money = str3;
        this.azCoins = str4;
        this.ngCoins = str5;
        this.bestPrize = newYearGiftsBestPrizeDto;
    }

    public NewYearGiftsStatisticsDto(String str, Integer num, Boolean bool, List list, String str2, String str3, String str4, String str5, NewYearGiftsBestPrizeDto newYearGiftsBestPrizeDto, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : newYearGiftsBestPrizeDto);
    }

    public final String getTotalOpened() {
        return this.totalOpened;
    }

    public final Integer getSelectedKind() {
        return this.selectedKind;
    }

    public final Boolean getCanReset() {
        return this.canReset;
    }

    public final List<NewYearGiftsOpenedDto> getGifts() {
        return this.gifts;
    }

    public final String getTotalPrizes() {
        return this.totalPrizes;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getAzCoins() {
        return this.azCoins;
    }

    public final String getNgCoins() {
        return this.ngCoins;
    }

    public final NewYearGiftsBestPrizeDto getBestPrize() {
        return this.bestPrize;
    }
}
