package com.arizonagames.feature.arizona.newyeargifts;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\\\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenState;", "", "openingID", "", "giftItemId", "", "totalSlots", "nextSlot", "completed", "", "slots", "", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlot;", "busy", "<init>", "(JLjava/lang/Integer;IIZLjava/util/List;Z)V", "getOpeningID", "()J", "getGiftItemId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalSlots", "()I", "getNextSlot", "getCompleted", "()Z", "getSlots", "()Ljava/util/List;", "getBusy", "wonderSlot", "getWonderSlot", "()Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsSlot;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/Integer;IIZLjava/util/List;Z)Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsOpenState;", "equals", "other", "hashCode", "toString", "", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsOpenState {
    private final boolean busy;
    private final boolean completed;
    private final Integer giftItemId;
    private final int nextSlot;
    private final long openingID;
    private final List<NewYearGiftsSlot> slots;
    private final int totalSlots;

    public static NewYearGiftsOpenState copy$default(NewYearGiftsOpenState newYearGiftsOpenState, long j, Integer num, int i, int i2, boolean z, List list, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = newYearGiftsOpenState.openingID;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            num = newYearGiftsOpenState.giftItemId;
        }
        Integer num2 = num;
        if ((i3 & 4) != 0) {
            i = newYearGiftsOpenState.totalSlots;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = newYearGiftsOpenState.nextSlot;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            z = newYearGiftsOpenState.completed;
        }
        return newYearGiftsOpenState.copy(j2, num2, i4, i5, z, (i3 & 32) != 0 ? newYearGiftsOpenState.slots : list, (i3 & 64) != 0 ? newYearGiftsOpenState.busy : z2);
    }

    public final long component1() {
        return this.openingID;
    }

    public final Integer component2() {
        return this.giftItemId;
    }

    public final int component3() {
        return this.totalSlots;
    }

    public final int component4() {
        return this.nextSlot;
    }

    public final boolean component5() {
        return this.completed;
    }

    public final List<NewYearGiftsSlot> component6() {
        return this.slots;
    }

    public final boolean component7() {
        return this.busy;
    }

    public final NewYearGiftsOpenState copy(long j, Integer num, int i, int i2, boolean z, List<NewYearGiftsSlot> slots, boolean z2) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        return new NewYearGiftsOpenState(j, num, i, i2, z, slots, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsOpenState) {
            NewYearGiftsOpenState newYearGiftsOpenState = (NewYearGiftsOpenState) obj;
            return this.openingID == newYearGiftsOpenState.openingID && Intrinsics.areEqual(this.giftItemId, newYearGiftsOpenState.giftItemId) && this.totalSlots == newYearGiftsOpenState.totalSlots && this.nextSlot == newYearGiftsOpenState.nextSlot && this.completed == newYearGiftsOpenState.completed && Intrinsics.areEqual(this.slots, newYearGiftsOpenState.slots) && this.busy == newYearGiftsOpenState.busy;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.openingID) * 31;
        Integer num = this.giftItemId;
        return ((((((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.totalSlots)) * 31) + Integer.hashCode(this.nextSlot)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.slots.hashCode()) * 31) + Boolean.hashCode(this.busy);
    }

    public String toString() {
        long j = this.openingID;
        Integer num = this.giftItemId;
        int i = this.totalSlots;
        int i2 = this.nextSlot;
        boolean z = this.completed;
        List<NewYearGiftsSlot> list = this.slots;
        return "NewYearGiftsOpenState(openingID=" + j + ", giftItemId=" + num + ", totalSlots=" + i + ", nextSlot=" + i2 + ", completed=" + z + ", slots=" + list + ", busy=" + this.busy + ")";
    }

    public NewYearGiftsOpenState(long j, Integer num, int i, int i2, boolean z, List<NewYearGiftsSlot> slots, boolean z2) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        this.openingID = j;
        this.giftItemId = num;
        this.totalSlots = i;
        this.nextSlot = i2;
        this.completed = z;
        this.slots = slots;
        this.busy = z2;
    }

    public final long getOpeningID() {
        return this.openingID;
    }

    public final Integer getGiftItemId() {
        return this.giftItemId;
    }

    public final int getTotalSlots() {
        return this.totalSlots;
    }

    public final int getNextSlot() {
        return this.nextSlot;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final List<NewYearGiftsSlot> getSlots() {
        return this.slots;
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final NewYearGiftsSlot getWonderSlot() {
        Object obj;
        Iterator<T> it = this.slots.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((NewYearGiftsSlot) obj).getRarity().isExclusive()) {
                break;
            }
        }
        return (NewYearGiftsSlot) obj;
    }
}
