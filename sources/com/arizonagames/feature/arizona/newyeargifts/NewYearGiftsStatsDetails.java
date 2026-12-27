package com.arizonagames.feature.arizona.newyeargifts;

import com.miami.game.core.firebase.notification.NotificationStatsPayloadFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0014\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsDetails;", "", "giftKind", "", NotificationStatsPayloadFactory.API_EVENT_OPENED, "", "totalPrizes", "earned", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "page", "hasNext", "", "prizes", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;IZLjava/util/List;)V", "getGiftKind", "()I", "getOpened", "()Ljava/lang/String;", "getTotalPrizes", "getEarned", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "getPage", "getHasNext", "()Z", "getPrizes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsStatsDetails {
    private final NewYearGiftsMoney earned;
    private final int giftKind;
    private final boolean hasNext;
    private final String opened;
    private final int page;
    private final List<NewYearGiftPrize> prizes;
    private final String totalPrizes;

    public static NewYearGiftsStatsDetails copy$default(NewYearGiftsStatsDetails newYearGiftsStatsDetails, int i, String str, String str2, NewYearGiftsMoney newYearGiftsMoney, int i2, boolean z, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = newYearGiftsStatsDetails.giftKind;
        }
        if ((i3 & 2) != 0) {
            str = newYearGiftsStatsDetails.opened;
        }
        if ((i3 & 4) != 0) {
            str2 = newYearGiftsStatsDetails.totalPrizes;
        }
        if ((i3 & 8) != 0) {
            newYearGiftsMoney = newYearGiftsStatsDetails.earned;
        }
        if ((i3 & 16) != 0) {
            i2 = newYearGiftsStatsDetails.page;
        }
        if ((i3 & 32) != 0) {
            z = newYearGiftsStatsDetails.hasNext;
        }
        List<NewYearGiftPrize> list2 = list;
        if ((i3 & 64) != 0) {
            list2 = newYearGiftsStatsDetails.prizes;
        }
        boolean z2 = z;
        List list3 = list2;
        int i4 = i2;
        String str3 = str2;
        return newYearGiftsStatsDetails.copy(i, str, str3, newYearGiftsMoney, i4, z2, list3);
    }

    public final int component1() {
        return this.giftKind;
    }

    public final String component2() {
        return this.opened;
    }

    public final String component3() {
        return this.totalPrizes;
    }

    public final NewYearGiftsMoney component4() {
        return this.earned;
    }

    public final int component5() {
        return this.page;
    }

    public final boolean component6() {
        return this.hasNext;
    }

    public final List<NewYearGiftPrize> component7() {
        return this.prizes;
    }

    public final NewYearGiftsStatsDetails copy(int i, String opened, String totalPrizes, NewYearGiftsMoney earned, int i2, boolean z, List<NewYearGiftPrize> prizes) {
        Intrinsics.checkNotNullParameter(opened, "opened");
        Intrinsics.checkNotNullParameter(totalPrizes, "totalPrizes");
        Intrinsics.checkNotNullParameter(earned, "earned");
        Intrinsics.checkNotNullParameter(prizes, "prizes");
        return new NewYearGiftsStatsDetails(i, opened, totalPrizes, earned, i2, z, prizes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsStatsDetails) {
            NewYearGiftsStatsDetails newYearGiftsStatsDetails = (NewYearGiftsStatsDetails) obj;
            return this.giftKind == newYearGiftsStatsDetails.giftKind && Intrinsics.areEqual(this.opened, newYearGiftsStatsDetails.opened) && Intrinsics.areEqual(this.totalPrizes, newYearGiftsStatsDetails.totalPrizes) && Intrinsics.areEqual(this.earned, newYearGiftsStatsDetails.earned) && this.page == newYearGiftsStatsDetails.page && this.hasNext == newYearGiftsStatsDetails.hasNext && Intrinsics.areEqual(this.prizes, newYearGiftsStatsDetails.prizes);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.giftKind) * 31) + this.opened.hashCode()) * 31) + this.totalPrizes.hashCode()) * 31) + this.earned.hashCode()) * 31) + Integer.hashCode(this.page)) * 31) + Boolean.hashCode(this.hasNext)) * 31) + this.prizes.hashCode();
    }

    public String toString() {
        int i = this.giftKind;
        String str = this.opened;
        String str2 = this.totalPrizes;
        NewYearGiftsMoney newYearGiftsMoney = this.earned;
        int i2 = this.page;
        boolean z = this.hasNext;
        return "NewYearGiftsStatsDetails(giftKind=" + i + ", opened=" + str + ", totalPrizes=" + str2 + ", earned=" + newYearGiftsMoney + ", page=" + i2 + ", hasNext=" + z + ", prizes=" + this.prizes + ")";
    }

    public NewYearGiftsStatsDetails(int i, String opened, String totalPrizes, NewYearGiftsMoney earned, int i2, boolean z, List<NewYearGiftPrize> prizes) {
        Intrinsics.checkNotNullParameter(opened, "opened");
        Intrinsics.checkNotNullParameter(totalPrizes, "totalPrizes");
        Intrinsics.checkNotNullParameter(earned, "earned");
        Intrinsics.checkNotNullParameter(prizes, "prizes");
        this.giftKind = i;
        this.opened = opened;
        this.totalPrizes = totalPrizes;
        this.earned = earned;
        this.page = i2;
        this.hasNext = z;
        this.prizes = prizes;
    }

    public final int getGiftKind() {
        return this.giftKind;
    }

    public final String getOpened() {
        return this.opened;
    }

    public final String getTotalPrizes() {
        return this.totalPrizes;
    }

    public final NewYearGiftsMoney getEarned() {
        return this.earned;
    }

    public final int getPage() {
        return this.page;
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final List<NewYearGiftPrize> getPrizes() {
        return this.prizes;
    }
}
