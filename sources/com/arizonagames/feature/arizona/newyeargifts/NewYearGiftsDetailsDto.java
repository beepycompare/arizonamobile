package com.arizonagames.feature.arizona.newyeargifts;

import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b#\b\u0080\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u008c\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001d\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsDto;", "", "giftKind", "", NotificationStatsPayloadFactory.API_EVENT_OPENED, "", "totalPrizes", "money", "azCoins", "ngCoins", "page", "pageSize", "hasNext", "", "prizes", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsPrizeDto;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "getGiftKind", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOpened", "()Ljava/lang/String;", "getTotalPrizes", "getMoney", "getAzCoins", "getNgCoins", "getPage", "getPageSize", "getHasNext", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPrizes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsDetailsDto;", "equals", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsDetailsDto {
    private final String azCoins;
    private final Integer giftKind;
    private final Boolean hasNext;
    private final String money;
    private final String ngCoins;
    private final String opened;
    private final Integer page;
    private final Integer pageSize;
    private final List<NewYearGiftsDetailsPrizeDto> prizes;
    private final String totalPrizes;

    public NewYearGiftsDetailsDto() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static NewYearGiftsDetailsDto copy$default(NewYearGiftsDetailsDto newYearGiftsDetailsDto, Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Integer num3, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = newYearGiftsDetailsDto.giftKind;
        }
        if ((i & 2) != 0) {
            str = newYearGiftsDetailsDto.opened;
        }
        if ((i & 4) != 0) {
            str2 = newYearGiftsDetailsDto.totalPrizes;
        }
        if ((i & 8) != 0) {
            str3 = newYearGiftsDetailsDto.money;
        }
        if ((i & 16) != 0) {
            str4 = newYearGiftsDetailsDto.azCoins;
        }
        if ((i & 32) != 0) {
            str5 = newYearGiftsDetailsDto.ngCoins;
        }
        if ((i & 64) != 0) {
            num2 = newYearGiftsDetailsDto.page;
        }
        if ((i & 128) != 0) {
            num3 = newYearGiftsDetailsDto.pageSize;
        }
        if ((i & 256) != 0) {
            bool = newYearGiftsDetailsDto.hasNext;
        }
        List<NewYearGiftsDetailsPrizeDto> list2 = list;
        if ((i & 512) != 0) {
            list2 = newYearGiftsDetailsDto.prizes;
        }
        Boolean bool2 = bool;
        List list3 = list2;
        Integer num4 = num2;
        Integer num5 = num3;
        String str6 = str4;
        String str7 = str5;
        return newYearGiftsDetailsDto.copy(num, str, str2, str3, str6, str7, num4, num5, bool2, list3);
    }

    public final Integer component1() {
        return this.giftKind;
    }

    public final List<NewYearGiftsDetailsPrizeDto> component10() {
        return this.prizes;
    }

    public final String component2() {
        return this.opened;
    }

    public final String component3() {
        return this.totalPrizes;
    }

    public final String component4() {
        return this.money;
    }

    public final String component5() {
        return this.azCoins;
    }

    public final String component6() {
        return this.ngCoins;
    }

    public final Integer component7() {
        return this.page;
    }

    public final Integer component8() {
        return this.pageSize;
    }

    public final Boolean component9() {
        return this.hasNext;
    }

    public final NewYearGiftsDetailsDto copy(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Integer num3, Boolean bool, List<NewYearGiftsDetailsPrizeDto> list) {
        return new NewYearGiftsDetailsDto(num, str, str2, str3, str4, str5, num2, num3, bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsDetailsDto) {
            NewYearGiftsDetailsDto newYearGiftsDetailsDto = (NewYearGiftsDetailsDto) obj;
            return Intrinsics.areEqual(this.giftKind, newYearGiftsDetailsDto.giftKind) && Intrinsics.areEqual(this.opened, newYearGiftsDetailsDto.opened) && Intrinsics.areEqual(this.totalPrizes, newYearGiftsDetailsDto.totalPrizes) && Intrinsics.areEqual(this.money, newYearGiftsDetailsDto.money) && Intrinsics.areEqual(this.azCoins, newYearGiftsDetailsDto.azCoins) && Intrinsics.areEqual(this.ngCoins, newYearGiftsDetailsDto.ngCoins) && Intrinsics.areEqual(this.page, newYearGiftsDetailsDto.page) && Intrinsics.areEqual(this.pageSize, newYearGiftsDetailsDto.pageSize) && Intrinsics.areEqual(this.hasNext, newYearGiftsDetailsDto.hasNext) && Intrinsics.areEqual(this.prizes, newYearGiftsDetailsDto.prizes);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.giftKind;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.opened;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.totalPrizes;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.money;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.azCoins;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ngCoins;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.page;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pageSize;
        int hashCode8 = (hashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.hasNext;
        int hashCode9 = (hashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<NewYearGiftsDetailsPrizeDto> list = this.prizes;
        return hashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.giftKind;
        String str = this.opened;
        String str2 = this.totalPrizes;
        String str3 = this.money;
        String str4 = this.azCoins;
        String str5 = this.ngCoins;
        Integer num2 = this.page;
        Integer num3 = this.pageSize;
        Boolean bool = this.hasNext;
        return "NewYearGiftsDetailsDto(giftKind=" + num + ", opened=" + str + ", totalPrizes=" + str2 + ", money=" + str3 + ", azCoins=" + str4 + ", ngCoins=" + str5 + ", page=" + num2 + ", pageSize=" + num3 + ", hasNext=" + bool + ", prizes=" + this.prizes + ")";
    }

    public NewYearGiftsDetailsDto(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Integer num3, Boolean bool, List<NewYearGiftsDetailsPrizeDto> list) {
        this.giftKind = num;
        this.opened = str;
        this.totalPrizes = str2;
        this.money = str3;
        this.azCoins = str4;
        this.ngCoins = str5;
        this.page = num2;
        this.pageSize = num3;
        this.hasNext = bool;
        this.prizes = list;
    }

    public NewYearGiftsDetailsDto(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2, Integer num3, Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : num3, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : list);
    }

    public final Integer getGiftKind() {
        return this.giftKind;
    }

    public final String getOpened() {
        return this.opened;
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

    public final Integer getPage() {
        return this.page;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final Boolean getHasNext() {
        return this.hasNext;
    }

    public final List<NewYearGiftsDetailsPrizeDto> getPrizes() {
        return this.prizes;
    }
}
