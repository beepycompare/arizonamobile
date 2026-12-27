package ru.mrlargha.commonui.elements.donate.presentation.models;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u0092\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00105\u001a\u00020\tHÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R)\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R)\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R)\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R)\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013R'\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR'\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR)\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013R)\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R)\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R)\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u0092\u0002\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u000f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 ¨\u00066"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCatalogModel;", "", TtmlNode.ATTR_ID, "", "itemId", CommonUrlParts.MODEL, "imageId", "count", "name", "", "tag", FirebaseAnalytics.Param.CURRENCY, "startPrice", "", "betStep", TypedValues.TransitionType.S_DURATION, "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getItemId", "getModel", "getImageId", "getCount", "getName", "()Ljava/lang/String;", "getTag", "getCurrency", "getStartPrice", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getBetStep", "getDuration", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCatalogModel;", "equals", "", "other", "hashCode", "toString", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateAuctionCatalogModel {
    @SerializedName("betStep")
    private final Long betStep;
    @SerializedName("count")
    private final Integer count;
    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private final Integer currency;
    @SerializedName(TypedValues.TransitionType.S_DURATION)
    private final Long duration;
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
    @SerializedName("startPrice")
    private final Long startPrice;
    @SerializedName("tag")
    private final String tag;

    public static DonateAuctionCatalogModel copy$default(DonateAuctionCatalogModel donateAuctionCatalogModel, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, String str2, Integer num6, Long l, Long l2, Long l3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = donateAuctionCatalogModel.id;
        }
        if ((i & 2) != 0) {
            num2 = donateAuctionCatalogModel.itemId;
        }
        if ((i & 4) != 0) {
            num3 = donateAuctionCatalogModel.model;
        }
        if ((i & 8) != 0) {
            num4 = donateAuctionCatalogModel.imageId;
        }
        if ((i & 16) != 0) {
            num5 = donateAuctionCatalogModel.count;
        }
        if ((i & 32) != 0) {
            str = donateAuctionCatalogModel.name;
        }
        if ((i & 64) != 0) {
            str2 = donateAuctionCatalogModel.tag;
        }
        if ((i & 128) != 0) {
            num6 = donateAuctionCatalogModel.currency;
        }
        if ((i & 256) != 0) {
            l = donateAuctionCatalogModel.startPrice;
        }
        if ((i & 512) != 0) {
            l2 = donateAuctionCatalogModel.betStep;
        }
        if ((i & 1024) != 0) {
            l3 = donateAuctionCatalogModel.duration;
        }
        Long l4 = l2;
        Long l5 = l3;
        Integer num7 = num6;
        Long l6 = l;
        String str3 = str;
        String str4 = str2;
        Integer num8 = num5;
        Integer num9 = num3;
        return donateAuctionCatalogModel.copy(num, num2, num9, num4, num8, str3, str4, num7, l6, l4, l5);
    }

    public final Integer component1() {
        return this.id;
    }

    public final Long component10() {
        return this.betStep;
    }

    public final Long component11() {
        return this.duration;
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

    public final Integer component5() {
        return this.count;
    }

    public final String component6() {
        return this.name;
    }

    public final String component7() {
        return this.tag;
    }

    public final Integer component8() {
        return this.currency;
    }

    public final Long component9() {
        return this.startPrice;
    }

    public final DonateAuctionCatalogModel copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, String str2, Integer num6, Long l, Long l2, Long l3) {
        return new DonateAuctionCatalogModel(num, num2, num3, num4, num5, str, str2, num6, l, l2, l3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DonateAuctionCatalogModel) {
            DonateAuctionCatalogModel donateAuctionCatalogModel = (DonateAuctionCatalogModel) obj;
            return Intrinsics.areEqual(this.id, donateAuctionCatalogModel.id) && Intrinsics.areEqual(this.itemId, donateAuctionCatalogModel.itemId) && Intrinsics.areEqual(this.model, donateAuctionCatalogModel.model) && Intrinsics.areEqual(this.imageId, donateAuctionCatalogModel.imageId) && Intrinsics.areEqual(this.count, donateAuctionCatalogModel.count) && Intrinsics.areEqual(this.name, donateAuctionCatalogModel.name) && Intrinsics.areEqual(this.tag, donateAuctionCatalogModel.tag) && Intrinsics.areEqual(this.currency, donateAuctionCatalogModel.currency) && Intrinsics.areEqual(this.startPrice, donateAuctionCatalogModel.startPrice) && Intrinsics.areEqual(this.betStep, donateAuctionCatalogModel.betStep) && Intrinsics.areEqual(this.duration, donateAuctionCatalogModel.duration);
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
        Integer num5 = this.count;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.name;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num6 = this.currency;
        int hashCode8 = (hashCode7 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Long l = this.startPrice;
        int hashCode9 = (hashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.betStep;
        int hashCode10 = (hashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.duration;
        return hashCode10 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.itemId;
        Integer num3 = this.model;
        Integer num4 = this.imageId;
        Integer num5 = this.count;
        String str = this.name;
        String str2 = this.tag;
        Integer num6 = this.currency;
        Long l = this.startPrice;
        Long l2 = this.betStep;
        return "DonateAuctionCatalogModel(id=" + num + ", itemId=" + num2 + ", model=" + num3 + ", imageId=" + num4 + ", count=" + num5 + ", name=" + str + ", tag=" + str2 + ", currency=" + num6 + ", startPrice=" + l + ", betStep=" + l2 + ", duration=" + this.duration + ")";
    }

    public DonateAuctionCatalogModel(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, String str2, Integer num6, Long l, Long l2, Long l3) {
        this.id = num;
        this.itemId = num2;
        this.model = num3;
        this.imageId = num4;
        this.count = num5;
        this.name = str;
        this.tag = str2;
        this.currency = num6;
        this.startPrice = l;
        this.betStep = l2;
        this.duration = l3;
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

    public final Integer getCount() {
        return this.count;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Integer getCurrency() {
        return this.currency;
    }

    public final Long getStartPrice() {
        return this.startPrice;
    }

    public final Long getBetStep() {
        return this.betStep;
    }

    public final Long getDuration() {
        return this.duration;
    }
}
