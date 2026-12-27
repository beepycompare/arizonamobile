package com.arizonagames.feature.arizona.newyeargifts;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMainState;", "", "selected", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "gifts", "", "possiblePrizes", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "canOpen", "", "busy", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;Ljava/util/List;Ljava/util/List;ZZ)V", "getSelected", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "getGifts", "()Ljava/util/List;", "getPossiblePrizes", "getCanOpen", "()Z", "getBusy", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMainState {
    private final boolean busy;
    private final boolean canOpen;
    private final List<NewYearGift> gifts;
    private final List<NewYearGiftPrize> possiblePrizes;
    private final NewYearGift selected;

    public static NewYearGiftsMainState copy$default(NewYearGiftsMainState newYearGiftsMainState, NewYearGift newYearGift, List list, List list2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            newYearGift = newYearGiftsMainState.selected;
        }
        List<NewYearGift> list3 = list;
        if ((i & 2) != 0) {
            list3 = newYearGiftsMainState.gifts;
        }
        List<NewYearGiftPrize> list4 = list2;
        if ((i & 4) != 0) {
            list4 = newYearGiftsMainState.possiblePrizes;
        }
        if ((i & 8) != 0) {
            z = newYearGiftsMainState.canOpen;
        }
        if ((i & 16) != 0) {
            z2 = newYearGiftsMainState.busy;
        }
        boolean z3 = z2;
        List list5 = list4;
        return newYearGiftsMainState.copy(newYearGift, list3, list5, z, z3);
    }

    public final NewYearGift component1() {
        return this.selected;
    }

    public final List<NewYearGift> component2() {
        return this.gifts;
    }

    public final List<NewYearGiftPrize> component3() {
        return this.possiblePrizes;
    }

    public final boolean component4() {
        return this.canOpen;
    }

    public final boolean component5() {
        return this.busy;
    }

    public final NewYearGiftsMainState copy(NewYearGift selected, List<NewYearGift> gifts, List<NewYearGiftPrize> possiblePrizes, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        Intrinsics.checkNotNullParameter(possiblePrizes, "possiblePrizes");
        return new NewYearGiftsMainState(selected, gifts, possiblePrizes, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsMainState) {
            NewYearGiftsMainState newYearGiftsMainState = (NewYearGiftsMainState) obj;
            return Intrinsics.areEqual(this.selected, newYearGiftsMainState.selected) && Intrinsics.areEqual(this.gifts, newYearGiftsMainState.gifts) && Intrinsics.areEqual(this.possiblePrizes, newYearGiftsMainState.possiblePrizes) && this.canOpen == newYearGiftsMainState.canOpen && this.busy == newYearGiftsMainState.busy;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.selected.hashCode() * 31) + this.gifts.hashCode()) * 31) + this.possiblePrizes.hashCode()) * 31) + Boolean.hashCode(this.canOpen)) * 31) + Boolean.hashCode(this.busy);
    }

    public String toString() {
        NewYearGift newYearGift = this.selected;
        List<NewYearGift> list = this.gifts;
        List<NewYearGiftPrize> list2 = this.possiblePrizes;
        boolean z = this.canOpen;
        return "NewYearGiftsMainState(selected=" + newYearGift + ", gifts=" + list + ", possiblePrizes=" + list2 + ", canOpen=" + z + ", busy=" + this.busy + ")";
    }

    public NewYearGiftsMainState(NewYearGift selected, List<NewYearGift> gifts, List<NewYearGiftPrize> possiblePrizes, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        Intrinsics.checkNotNullParameter(possiblePrizes, "possiblePrizes");
        this.selected = selected;
        this.gifts = gifts;
        this.possiblePrizes = possiblePrizes;
        this.canOpen = z;
        this.busy = z2;
    }

    public final NewYearGift getSelected() {
        return this.selected;
    }

    public final List<NewYearGift> getGifts() {
        return this.gifts;
    }

    public final List<NewYearGiftPrize> getPossiblePrizes() {
        return this.possiblePrizes;
    }

    public final boolean getCanOpen() {
        return this.canOpen;
    }

    public final boolean getBusy() {
        return this.busy;
    }
}
