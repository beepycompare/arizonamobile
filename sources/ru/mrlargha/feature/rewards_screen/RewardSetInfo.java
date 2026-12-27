package ru.mrlargha.feature.rewards_screen;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jt\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004R)\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0002¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R'\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R)\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R-\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR'\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R'\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R'\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016¨\u0006."}, d2 = {"Lru/mrlargha/feature/rewards_screen/RewardSetInfo;", "", TtmlNode.ATTR_ID, "", "image", "", "badge", "highlighted", "items", "", "Lru/mrlargha/feature/rewards_screen/RewardSetItemInfo;", FirebaseAnalytics.Param.PRICE, "oldPrice", FirebaseAnalytics.Param.DISCOUNT, "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Lcom/google/gson/annotations/SerializedName;", "value", "getImage", "()Ljava/lang/String;", "getBadge", "getHighlighted", "getItems", "()Ljava/util/List;", "getPrice", "getOldPrice", "old_price", "getDiscount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lru/mrlargha/feature/rewards_screen/RewardSetInfo;", "equals", "", "other", "hashCode", "toString", "rewards-screen"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RewardSetInfo {
    @SerializedName("badge")
    private final String badge;
    @SerializedName(FirebaseAnalytics.Param.DISCOUNT)
    private final String discount;
    @SerializedName("highlighted")
    private final Integer highlighted;
    @SerializedName(TtmlNode.ATTR_ID)
    private final Integer id;
    @SerializedName("image")
    private final String image;
    @SerializedName("items")
    private final List<RewardSetItemInfo> items;
    @SerializedName("old_price")
    private final String oldPrice;
    @SerializedName(FirebaseAnalytics.Param.PRICE)
    private final String price;

    public static RewardSetInfo copy$default(RewardSetInfo rewardSetInfo, Integer num, String str, String str2, Integer num2, List list, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rewardSetInfo.id;
        }
        if ((i & 2) != 0) {
            str = rewardSetInfo.image;
        }
        if ((i & 4) != 0) {
            str2 = rewardSetInfo.badge;
        }
        if ((i & 8) != 0) {
            num2 = rewardSetInfo.highlighted;
        }
        List<RewardSetItemInfo> list2 = list;
        if ((i & 16) != 0) {
            list2 = rewardSetInfo.items;
        }
        if ((i & 32) != 0) {
            str3 = rewardSetInfo.price;
        }
        if ((i & 64) != 0) {
            str4 = rewardSetInfo.oldPrice;
        }
        if ((i & 128) != 0) {
            str5 = rewardSetInfo.discount;
        }
        String str6 = str4;
        String str7 = str5;
        List list3 = list2;
        String str8 = str3;
        return rewardSetInfo.copy(num, str, str2, num2, list3, str8, str6, str7);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.badge;
    }

    public final Integer component4() {
        return this.highlighted;
    }

    public final List<RewardSetItemInfo> component5() {
        return this.items;
    }

    public final String component6() {
        return this.price;
    }

    public final String component7() {
        return this.oldPrice;
    }

    public final String component8() {
        return this.discount;
    }

    public final RewardSetInfo copy(Integer num, String str, String str2, Integer num2, List<RewardSetItemInfo> list, String str3, String str4, String str5) {
        return new RewardSetInfo(num, str, str2, num2, list, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RewardSetInfo) {
            RewardSetInfo rewardSetInfo = (RewardSetInfo) obj;
            return Intrinsics.areEqual(this.id, rewardSetInfo.id) && Intrinsics.areEqual(this.image, rewardSetInfo.image) && Intrinsics.areEqual(this.badge, rewardSetInfo.badge) && Intrinsics.areEqual(this.highlighted, rewardSetInfo.highlighted) && Intrinsics.areEqual(this.items, rewardSetInfo.items) && Intrinsics.areEqual(this.price, rewardSetInfo.price) && Intrinsics.areEqual(this.oldPrice, rewardSetInfo.oldPrice) && Intrinsics.areEqual(this.discount, rewardSetInfo.discount);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.badge;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.highlighted;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<RewardSetItemInfo> list = this.items;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.price;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.oldPrice;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.discount;
        return hashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.image;
        String str2 = this.badge;
        Integer num2 = this.highlighted;
        List<RewardSetItemInfo> list = this.items;
        String str3 = this.price;
        String str4 = this.oldPrice;
        return "RewardSetInfo(id=" + num + ", image=" + str + ", badge=" + str2 + ", highlighted=" + num2 + ", items=" + list + ", price=" + str3 + ", oldPrice=" + str4 + ", discount=" + this.discount + ")";
    }

    public RewardSetInfo(Integer num, String str, String str2, Integer num2, List<RewardSetItemInfo> list, String str3, String str4, String str5) {
        this.id = num;
        this.image = str;
        this.badge = str2;
        this.highlighted = num2;
        this.items = list;
        this.price = str3;
        this.oldPrice = str4;
        this.discount = str5;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final Integer getHighlighted() {
        return this.highlighted;
    }

    public final List<RewardSetItemInfo> getItems() {
        return this.items;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getOldPrice() {
        return this.oldPrice;
    }

    public final String getDiscount() {
        return this.discount;
    }
}
