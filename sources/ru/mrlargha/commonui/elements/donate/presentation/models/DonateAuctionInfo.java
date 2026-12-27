package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfo;", "", TtmlNode.ATTR_ID, "", "image", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "name", "", "currentLot", "totalLots", TtmlNode.TAG_BODY, "<init>", "(ILru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getImage", "()Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionImage;", "getName", "()Ljava/lang/String;", "getCurrentLot", "getTotalLots", "getBody", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionInfo {
    private final String body;
    private final int currentLot;
    private final int id;
    private final DonateAuctionImage image;
    private final String name;
    private final int totalLots;

    public static DonateAuctionInfo copy$default(DonateAuctionInfo donateAuctionInfo, int i, DonateAuctionImage donateAuctionImage, String str, int i2, int i3, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = donateAuctionInfo.id;
        }
        if ((i4 & 2) != 0) {
            donateAuctionImage = donateAuctionInfo.image;
        }
        if ((i4 & 4) != 0) {
            str = donateAuctionInfo.name;
        }
        if ((i4 & 8) != 0) {
            i2 = donateAuctionInfo.currentLot;
        }
        if ((i4 & 16) != 0) {
            i3 = donateAuctionInfo.totalLots;
        }
        if ((i4 & 32) != 0) {
            str2 = donateAuctionInfo.body;
        }
        int i5 = i3;
        String str3 = str2;
        return donateAuctionInfo.copy(i, donateAuctionImage, str, i2, i5, str3);
    }

    public final int component1() {
        return this.id;
    }

    public final DonateAuctionImage component2() {
        return this.image;
    }

    public final String component3() {
        return this.name;
    }

    public final int component4() {
        return this.currentLot;
    }

    public final int component5() {
        return this.totalLots;
    }

    public final String component6() {
        return this.body;
    }

    public final DonateAuctionInfo copy(int i, DonateAuctionImage image, String name, int i2, int i3, String body) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        return new DonateAuctionInfo(i, image, name, i2, i3, body);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionInfo) {
            DonateAuctionInfo donateAuctionInfo = (DonateAuctionInfo) obj;
            return this.id == donateAuctionInfo.id && Intrinsics.areEqual(this.image, donateAuctionInfo.image) && Intrinsics.areEqual(this.name, donateAuctionInfo.name) && this.currentLot == donateAuctionInfo.currentLot && this.totalLots == donateAuctionInfo.totalLots && Intrinsics.areEqual(this.body, donateAuctionInfo.body);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.image.hashCode()) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.currentLot)) * 31) + Integer.hashCode(this.totalLots)) * 31) + this.body.hashCode();
    }

    public String toString() {
        int i = this.id;
        DonateAuctionImage donateAuctionImage = this.image;
        String str = this.name;
        int i2 = this.currentLot;
        int i3 = this.totalLots;
        return "DonateAuctionInfo(id=" + i + ", image=" + donateAuctionImage + ", name=" + str + ", currentLot=" + i2 + ", totalLots=" + i3 + ", body=" + this.body + ")";
    }

    public DonateAuctionInfo(int i, DonateAuctionImage image, String name, int i2, int i3, String body) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = i;
        this.image = image;
        this.name = name;
        this.currentLot = i2;
        this.totalLots = i3;
        this.body = body;
    }

    public final int getId() {
        return this.id;
    }

    public final DonateAuctionImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCurrentLot() {
        return this.currentLot;
    }

    public final int getTotalLots() {
        return this.totalLots;
    }

    public final String getBody() {
        return this.body;
    }
}
