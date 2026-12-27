package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003Jn\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\bHÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR)\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR)\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0014\u0010\u000fR)\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR'\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R)\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\t¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0018\u0010\u000fR)\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\n¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\u000fR'\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006*"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfoModel;", "", TtmlNode.ATTR_ID, "", "itemId", CommonUrlParts.MODEL, "imageId", "name", "", "currentLot", "totalLots", TtmlNode.TAG_BODY, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getItemId", "getModel", "getImageId", "getName", "()Ljava/lang/String;", "getCurrentLot", "getTotalLots", "getBody", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionInfoModel;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionInfoModel {
    @SerializedName(TtmlNode.TAG_BODY)
    private final String body;
    @SerializedName("currentLot")
    private final Integer currentLot;
    @SerializedName(TtmlNode.ATTR_ID)
    private final Integer id;
    @SerializedName("imageId")
    private final Integer imageId;
    @SerializedName("itemId")
    private final Integer itemId;
    @SerializedName(CommonUrlParts.MODEL)
    private final Integer model;
    @SerializedName("name")
    private final String name;
    @SerializedName("totalLots")
    private final Integer totalLots;

    public static DonateAuctionInfoModel copy$default(DonateAuctionInfoModel donateAuctionInfoModel, Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = donateAuctionInfoModel.id;
        }
        if ((i & 2) != 0) {
            num2 = donateAuctionInfoModel.itemId;
        }
        if ((i & 4) != 0) {
            num3 = donateAuctionInfoModel.model;
        }
        if ((i & 8) != 0) {
            num4 = donateAuctionInfoModel.imageId;
        }
        if ((i & 16) != 0) {
            str = donateAuctionInfoModel.name;
        }
        if ((i & 32) != 0) {
            num5 = donateAuctionInfoModel.currentLot;
        }
        if ((i & 64) != 0) {
            num6 = donateAuctionInfoModel.totalLots;
        }
        if ((i & 128) != 0) {
            str2 = donateAuctionInfoModel.body;
        }
        Integer num7 = num6;
        String str3 = str2;
        String str4 = str;
        Integer num8 = num5;
        return donateAuctionInfoModel.copy(num, num2, num3, num4, str4, num8, num7, str3);
    }

    public final Integer component1() {
        return this.id;
    }

    public final Integer component2() {
        return this.itemId;
    }

    public final Integer component3() {
        return this.model;
    }

    public final Integer component4() {
        return this.imageId;
    }

    public final String component5() {
        return this.name;
    }

    public final Integer component6() {
        return this.currentLot;
    }

    public final Integer component7() {
        return this.totalLots;
    }

    public final String component8() {
        return this.body;
    }

    public final DonateAuctionInfoModel copy(Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, String str2) {
        return new DonateAuctionInfoModel(num, num2, num3, num4, str, num5, num6, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionInfoModel) {
            DonateAuctionInfoModel donateAuctionInfoModel = (DonateAuctionInfoModel) obj;
            return Intrinsics.areEqual(this.id, donateAuctionInfoModel.id) && Intrinsics.areEqual(this.itemId, donateAuctionInfoModel.itemId) && Intrinsics.areEqual(this.model, donateAuctionInfoModel.model) && Intrinsics.areEqual(this.imageId, donateAuctionInfoModel.imageId) && Intrinsics.areEqual(this.name, donateAuctionInfoModel.name) && Intrinsics.areEqual(this.currentLot, donateAuctionInfoModel.currentLot) && Intrinsics.areEqual(this.totalLots, donateAuctionInfoModel.totalLots) && Intrinsics.areEqual(this.body, donateAuctionInfoModel.body);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.itemId;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.model;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.imageId;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.name;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num5 = this.currentLot;
        int hashCode6 = (hashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.totalLots;
        int hashCode7 = (hashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str2 = this.body;
        return hashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.itemId;
        Integer num3 = this.model;
        Integer num4 = this.imageId;
        String str = this.name;
        Integer num5 = this.currentLot;
        Integer num6 = this.totalLots;
        return "DonateAuctionInfoModel(id=" + num + ", itemId=" + num2 + ", model=" + num3 + ", imageId=" + num4 + ", name=" + str + ", currentLot=" + num5 + ", totalLots=" + num6 + ", body=" + this.body + ")";
    }

    public DonateAuctionInfoModel(Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, String str2) {
        this.id = num;
        this.itemId = num2;
        this.model = num3;
        this.imageId = num4;
        this.name = str;
        this.currentLot = num5;
        this.totalLots = num6;
        this.body = str2;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getItemId() {
        return this.itemId;
    }

    public final Integer getModel() {
        return this.model;
    }

    public final Integer getImageId() {
        return this.imageId;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getCurrentLot() {
        return this.currentLot;
    }

    public final Integer getTotalLots() {
        return this.totalLots;
    }

    public final String getBody() {
        return this.body;
    }
}
