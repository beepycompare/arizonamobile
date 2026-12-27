package ru.mrlargha.commonui.elements.donate.presentation.models;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "", "imageId", "", CommonUrlParts.MODEL, "itemId", "<init>", "(III)V", "getImageId", "()I", "getModel", "getItemId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionImage {
    private final int imageId;
    private final int itemId;
    private final int model;

    public static DonateAuctionImage copy$default(DonateAuctionImage donateAuctionImage, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = donateAuctionImage.imageId;
        }
        if ((i4 & 2) != 0) {
            i2 = donateAuctionImage.model;
        }
        if ((i4 & 4) != 0) {
            i3 = donateAuctionImage.itemId;
        }
        return donateAuctionImage.copy(i, i2, i3);
    }

    public final int component1() {
        return this.imageId;
    }

    public final int component2() {
        return this.model;
    }

    public final int component3() {
        return this.itemId;
    }

    public final DonateAuctionImage copy(int i, int i2, int i3) {
        return new DonateAuctionImage(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionImage) {
            DonateAuctionImage donateAuctionImage = (DonateAuctionImage) obj;
            return this.imageId == donateAuctionImage.imageId && this.model == donateAuctionImage.model && this.itemId == donateAuctionImage.itemId;
        }
        return false;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.imageId) * 31) + Integer.hashCode(this.model)) * 31) + Integer.hashCode(this.itemId);
    }

    public String toString() {
        int i = this.imageId;
        int i2 = this.model;
        return "DonateAuctionImage(imageId=" + i + ", model=" + i2 + ", itemId=" + this.itemId + ")";
    }

    public DonateAuctionImage(int i, int i2, int i3) {
        this.imageId = i;
        this.model = i2;
        this.itemId = i3;
    }

    public final int getImageId() {
        return this.imageId;
    }

    public final int getModel() {
        return this.model;
    }

    public final int getItemId() {
        return this.itemId;
    }
}
