package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JW\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0014\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006*"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsStatsSummary;", "", "totalOpened", "", "totalPrizes", "earned", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "bestPrize", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "gifts", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "canReset", "", "busy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;Ljava/util/List;ZZ)V", "getTotalOpened", "()Ljava/lang/String;", "getTotalPrizes", "getEarned", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "getBestPrize", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "getGifts", "()Ljava/util/List;", "getCanReset", "()Z", "getBusy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsStatsSummary {
    private final NewYearGiftPrize bestPrize;
    private final boolean busy;
    private final boolean canReset;
    private final NewYearGiftsMoney earned;
    private final List<NewYearGift> gifts;
    private final String totalOpened;
    private final String totalPrizes;

    public static NewYearGiftsStatsSummary copy$default(NewYearGiftsStatsSummary newYearGiftsStatsSummary, String str, String str2, NewYearGiftsMoney newYearGiftsMoney, NewYearGiftPrize newYearGiftPrize, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newYearGiftsStatsSummary.totalOpened;
        }
        if ((i & 2) != 0) {
            str2 = newYearGiftsStatsSummary.totalPrizes;
        }
        if ((i & 4) != 0) {
            newYearGiftsMoney = newYearGiftsStatsSummary.earned;
        }
        if ((i & 8) != 0) {
            newYearGiftPrize = newYearGiftsStatsSummary.bestPrize;
        }
        List<NewYearGift> list2 = list;
        if ((i & 16) != 0) {
            list2 = newYearGiftsStatsSummary.gifts;
        }
        if ((i & 32) != 0) {
            z = newYearGiftsStatsSummary.canReset;
        }
        if ((i & 64) != 0) {
            z2 = newYearGiftsStatsSummary.busy;
        }
        boolean z3 = z;
        boolean z4 = z2;
        List list3 = list2;
        NewYearGiftsMoney newYearGiftsMoney2 = newYearGiftsMoney;
        return newYearGiftsStatsSummary.copy(str, str2, newYearGiftsMoney2, newYearGiftPrize, list3, z3, z4);
    }

    public final String component1() {
        return this.totalOpened;
    }

    public final String component2() {
        return this.totalPrizes;
    }

    public final NewYearGiftsMoney component3() {
        return this.earned;
    }

    public final NewYearGiftPrize component4() {
        return this.bestPrize;
    }

    public final List<NewYearGift> component5() {
        return this.gifts;
    }

    public final boolean component6() {
        return this.canReset;
    }

    public final boolean component7() {
        return this.busy;
    }

    public final NewYearGiftsStatsSummary copy(String totalOpened, String totalPrizes, NewYearGiftsMoney earned, NewYearGiftPrize newYearGiftPrize, List<NewYearGift> gifts, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(totalOpened, "totalOpened");
        Intrinsics.checkNotNullParameter(totalPrizes, "totalPrizes");
        Intrinsics.checkNotNullParameter(earned, "earned");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        return new NewYearGiftsStatsSummary(totalOpened, totalPrizes, earned, newYearGiftPrize, gifts, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsStatsSummary) {
            NewYearGiftsStatsSummary newYearGiftsStatsSummary = (NewYearGiftsStatsSummary) obj;
            return Intrinsics.areEqual(this.totalOpened, newYearGiftsStatsSummary.totalOpened) && Intrinsics.areEqual(this.totalPrizes, newYearGiftsStatsSummary.totalPrizes) && Intrinsics.areEqual(this.earned, newYearGiftsStatsSummary.earned) && Intrinsics.areEqual(this.bestPrize, newYearGiftsStatsSummary.bestPrize) && Intrinsics.areEqual(this.gifts, newYearGiftsStatsSummary.gifts) && this.canReset == newYearGiftsStatsSummary.canReset && this.busy == newYearGiftsStatsSummary.busy;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.totalOpened.hashCode() * 31) + this.totalPrizes.hashCode()) * 31) + this.earned.hashCode()) * 31;
        NewYearGiftPrize newYearGiftPrize = this.bestPrize;
        return ((((((hashCode + (newYearGiftPrize == null ? 0 : newYearGiftPrize.hashCode())) * 31) + this.gifts.hashCode()) * 31) + Boolean.hashCode(this.canReset)) * 31) + Boolean.hashCode(this.busy);
    }

    public String toString() {
        String str = this.totalOpened;
        String str2 = this.totalPrizes;
        NewYearGiftsMoney newYearGiftsMoney = this.earned;
        NewYearGiftPrize newYearGiftPrize = this.bestPrize;
        List<NewYearGift> list = this.gifts;
        boolean z = this.canReset;
        return "NewYearGiftsStatsSummary(totalOpened=" + str + ", totalPrizes=" + str2 + ", earned=" + newYearGiftsMoney + ", bestPrize=" + newYearGiftPrize + ", gifts=" + list + ", canReset=" + z + ", busy=" + this.busy + ")";
    }

    public NewYearGiftsStatsSummary(String totalOpened, String totalPrizes, NewYearGiftsMoney earned, NewYearGiftPrize newYearGiftPrize, List<NewYearGift> gifts, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(totalOpened, "totalOpened");
        Intrinsics.checkNotNullParameter(totalPrizes, "totalPrizes");
        Intrinsics.checkNotNullParameter(earned, "earned");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        this.totalOpened = totalOpened;
        this.totalPrizes = totalPrizes;
        this.earned = earned;
        this.bestPrize = newYearGiftPrize;
        this.gifts = gifts;
        this.canReset = z;
        this.busy = z2;
    }

    public final String getTotalOpened() {
        return this.totalOpened;
    }

    public final String getTotalPrizes() {
        return this.totalPrizes;
    }

    public final NewYearGiftsMoney getEarned() {
        return this.earned;
    }

    public final NewYearGiftPrize getBestPrize() {
        return this.bestPrize;
    }

    public final List<NewYearGift> getGifts() {
        return this.gifts;
    }

    public final boolean getCanReset() {
        return this.canReset;
    }

    public final boolean getBusy() {
        return this.busy;
    }
}
