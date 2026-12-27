package ru.mrlargha.feature.battlepassWinter2025.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J\u0080\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eÊ\u0001\u0002\b1¨\u00060"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOffer;", "", FirebaseAnalytics.Param.PRICE, "", "basePrice", FirebaseAnalytics.Param.DISCOUNT, "status", "paidPrice", "completedPasses", "repeatDiscount", "personalDiscountUntil", "", "options", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOption;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;)V", "getPrice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBasePrice", "getDiscount", "getStatus", "getPaidPrice", "getCompletedPasses", "getRepeatDiscount", "getPersonalDiscountUntil", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;)Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOffer;", "equals", "", "other", "hashCode", "toString", "", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaPremiumOffer {
    private final Integer basePrice;
    private final Integer completedPasses;
    private final Integer discount;
    private final List<ArizonaPremiumOption> options;
    private final Integer paidPrice;
    private final Long personalDiscountUntil;
    private final Integer price;
    private final Integer repeatDiscount;
    private final Integer status;

    public static ArizonaPremiumOffer copy$default(ArizonaPremiumOffer arizonaPremiumOffer, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = arizonaPremiumOffer.price;
        }
        if ((i & 2) != 0) {
            num2 = arizonaPremiumOffer.basePrice;
        }
        if ((i & 4) != 0) {
            num3 = arizonaPremiumOffer.discount;
        }
        if ((i & 8) != 0) {
            num4 = arizonaPremiumOffer.status;
        }
        if ((i & 16) != 0) {
            num5 = arizonaPremiumOffer.paidPrice;
        }
        if ((i & 32) != 0) {
            num6 = arizonaPremiumOffer.completedPasses;
        }
        if ((i & 64) != 0) {
            num7 = arizonaPremiumOffer.repeatDiscount;
        }
        if ((i & 128) != 0) {
            l = arizonaPremiumOffer.personalDiscountUntil;
        }
        List<ArizonaPremiumOption> list2 = list;
        if ((i & 256) != 0) {
            list2 = arizonaPremiumOffer.options;
        }
        Long l2 = l;
        List list3 = list2;
        Integer num8 = num6;
        Integer num9 = num7;
        Integer num10 = num5;
        Integer num11 = num3;
        return arizonaPremiumOffer.copy(num, num2, num11, num4, num10, num8, num9, l2, list3);
    }

    public final Integer component1() {
        return this.price;
    }

    public final Integer component2() {
        return this.basePrice;
    }

    public final Integer component3() {
        return this.discount;
    }

    public final Integer component4() {
        return this.status;
    }

    public final Integer component5() {
        return this.paidPrice;
    }

    public final Integer component6() {
        return this.completedPasses;
    }

    public final Integer component7() {
        return this.repeatDiscount;
    }

    public final Long component8() {
        return this.personalDiscountUntil;
    }

    public final List<ArizonaPremiumOption> component9() {
        return this.options;
    }

    public final ArizonaPremiumOffer copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, List<ArizonaPremiumOption> list) {
        return new ArizonaPremiumOffer(num, num2, num3, num4, num5, num6, num7, l, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaPremiumOffer) {
            ArizonaPremiumOffer arizonaPremiumOffer = (ArizonaPremiumOffer) obj;
            return Intrinsics.areEqual(this.price, arizonaPremiumOffer.price) && Intrinsics.areEqual(this.basePrice, arizonaPremiumOffer.basePrice) && Intrinsics.areEqual(this.discount, arizonaPremiumOffer.discount) && Intrinsics.areEqual(this.status, arizonaPremiumOffer.status) && Intrinsics.areEqual(this.paidPrice, arizonaPremiumOffer.paidPrice) && Intrinsics.areEqual(this.completedPasses, arizonaPremiumOffer.completedPasses) && Intrinsics.areEqual(this.repeatDiscount, arizonaPremiumOffer.repeatDiscount) && Intrinsics.areEqual(this.personalDiscountUntil, arizonaPremiumOffer.personalDiscountUntil) && Intrinsics.areEqual(this.options, arizonaPremiumOffer.options);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.price;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.basePrice;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.discount;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.status;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.paidPrice;
        int hashCode5 = (hashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.completedPasses;
        int hashCode6 = (hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.repeatDiscount;
        int hashCode7 = (hashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Long l = this.personalDiscountUntil;
        int hashCode8 = (hashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        List<ArizonaPremiumOption> list = this.options;
        return hashCode8 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.price;
        Integer num2 = this.basePrice;
        Integer num3 = this.discount;
        Integer num4 = this.status;
        Integer num5 = this.paidPrice;
        Integer num6 = this.completedPasses;
        Integer num7 = this.repeatDiscount;
        Long l = this.personalDiscountUntil;
        return "ArizonaPremiumOffer(price=" + num + ", basePrice=" + num2 + ", discount=" + num3 + ", status=" + num4 + ", paidPrice=" + num5 + ", completedPasses=" + num6 + ", repeatDiscount=" + num7 + ", personalDiscountUntil=" + l + ", options=" + this.options + ")";
    }

    public ArizonaPremiumOffer(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, List<ArizonaPremiumOption> list) {
        this.price = num;
        this.basePrice = num2;
        this.discount = num3;
        this.status = num4;
        this.paidPrice = num5;
        this.completedPasses = num6;
        this.repeatDiscount = num7;
        this.personalDiscountUntil = l;
        this.options = list;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final Integer getBasePrice() {
        return this.basePrice;
    }

    public final Integer getDiscount() {
        return this.discount;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getPaidPrice() {
        return this.paidPrice;
    }

    public final Integer getCompletedPasses() {
        return this.completedPasses;
    }

    public final Integer getRepeatDiscount() {
        return this.repeatDiscount;
    }

    public final Long getPersonalDiscountUntil() {
        return this.personalDiscountUntil;
    }

    public final List<ArizonaPremiumOption> getOptions() {
        return this.options;
    }
}
