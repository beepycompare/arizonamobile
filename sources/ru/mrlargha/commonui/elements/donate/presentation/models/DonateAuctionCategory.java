package ru.mrlargha.commonui.elements.donate.presentation.models;

import kotlin.Metadata;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCategory;", "", "visible", "", "live", "startUnix", "", "serverOffsetMs", "<init>", "(ZZJJ)V", "getVisible", "()Z", "getLive", "getStartUnix", "()J", "getServerOffsetMs", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionCategory {
    private final boolean live;
    private final long serverOffsetMs;
    private final long startUnix;
    private final boolean visible;

    public static DonateAuctionCategory copy$default(DonateAuctionCategory donateAuctionCategory, boolean z, boolean z2, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = donateAuctionCategory.visible;
        }
        if ((i & 2) != 0) {
            z2 = donateAuctionCategory.live;
        }
        if ((i & 4) != 0) {
            j = donateAuctionCategory.startUnix;
        }
        if ((i & 8) != 0) {
            j2 = donateAuctionCategory.serverOffsetMs;
        }
        long j3 = j2;
        return donateAuctionCategory.copy(z, z2, j, j3);
    }

    public final boolean component1() {
        return this.visible;
    }

    public final boolean component2() {
        return this.live;
    }

    public final long component3() {
        return this.startUnix;
    }

    public final long component4() {
        return this.serverOffsetMs;
    }

    public final DonateAuctionCategory copy(boolean z, boolean z2, long j, long j2) {
        return new DonateAuctionCategory(z, z2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionCategory) {
            DonateAuctionCategory donateAuctionCategory = (DonateAuctionCategory) obj;
            return this.visible == donateAuctionCategory.visible && this.live == donateAuctionCategory.live && this.startUnix == donateAuctionCategory.startUnix && this.serverOffsetMs == donateAuctionCategory.serverOffsetMs;
        }
        return false;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.visible) * 31) + Boolean.hashCode(this.live)) * 31) + Long.hashCode(this.startUnix)) * 31) + Long.hashCode(this.serverOffsetMs);
    }

    public String toString() {
        boolean z = this.visible;
        boolean z2 = this.live;
        long j = this.startUnix;
        return "DonateAuctionCategory(visible=" + z + ", live=" + z2 + ", startUnix=" + j + ", serverOffsetMs=" + this.serverOffsetMs + ")";
    }

    public DonateAuctionCategory(boolean z, boolean z2, long j, long j2) {
        this.visible = z;
        this.live = z2;
        this.startUnix = j;
        this.serverOffsetMs = j2;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean getLive() {
        return this.live;
    }

    public final long getStartUnix() {
        return this.startUnix;
    }

    public final long getServerOffsetMs() {
        return this.serverOffsetMs;
    }
}
