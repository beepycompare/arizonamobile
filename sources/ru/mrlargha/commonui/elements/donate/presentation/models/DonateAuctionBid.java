package ru.mrlargha.commonui.elements.donate.presentation.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionBid;", "", "name", "", "amount", "", "timeUnix", "isMe", "", "place", "", "<init>", "(Ljava/lang/String;JJZI)V", "getName", "()Ljava/lang/String;", "getAmount", "()J", "getTimeUnix", "()Z", "getPlace", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionBid {
    private final long amount;
    private final boolean isMe;
    private final String name;
    private final int place;
    private final long timeUnix;

    public static DonateAuctionBid copy$default(DonateAuctionBid donateAuctionBid, String str, long j, long j2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = donateAuctionBid.name;
        }
        if ((i2 & 2) != 0) {
            j = donateAuctionBid.amount;
        }
        if ((i2 & 4) != 0) {
            j2 = donateAuctionBid.timeUnix;
        }
        if ((i2 & 8) != 0) {
            z = donateAuctionBid.isMe;
        }
        if ((i2 & 16) != 0) {
            i = donateAuctionBid.place;
        }
        long j3 = j2;
        return donateAuctionBid.copy(str, j, j3, z, i);
    }

    public final String component1() {
        return this.name;
    }

    public final long component2() {
        return this.amount;
    }

    public final long component3() {
        return this.timeUnix;
    }

    public final boolean component4() {
        return this.isMe;
    }

    public final int component5() {
        return this.place;
    }

    public final DonateAuctionBid copy(String name, long j, long j2, boolean z, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new DonateAuctionBid(name, j, j2, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionBid) {
            DonateAuctionBid donateAuctionBid = (DonateAuctionBid) obj;
            return Intrinsics.areEqual(this.name, donateAuctionBid.name) && this.amount == donateAuctionBid.amount && this.timeUnix == donateAuctionBid.timeUnix && this.isMe == donateAuctionBid.isMe && this.place == donateAuctionBid.place;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + Long.hashCode(this.amount)) * 31) + Long.hashCode(this.timeUnix)) * 31) + Boolean.hashCode(this.isMe)) * 31) + Integer.hashCode(this.place);
    }

    public String toString() {
        String str = this.name;
        long j = this.amount;
        long j2 = this.timeUnix;
        boolean z = this.isMe;
        return "DonateAuctionBid(name=" + str + ", amount=" + j + ", timeUnix=" + j2 + ", isMe=" + z + ", place=" + this.place + ")";
    }

    public DonateAuctionBid(String name, long j, long j2, boolean z, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.amount = j;
        this.timeUnix = j2;
        this.isMe = z;
        this.place = i;
    }

    public DonateAuctionBid(String str, long j, long j2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, z, (i2 & 16) != 0 ? 0 : i);
    }

    public final String getName() {
        return this.name;
    }

    public final long getAmount() {
        return this.amount;
    }

    public final long getTimeUnix() {
        return this.timeUnix;
    }

    public final boolean isMe() {
        return this.isMe;
    }

    public final int getPlace() {
        return this.place;
    }
}
