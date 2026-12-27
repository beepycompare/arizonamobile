package ru.mrlargha.feature.battlepassWinter2025.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bÊ\u0001\u0002\b\u001f¨\u0006\u001e"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOption;", "", "levels", "", FirebaseAnalytics.Param.PRICE, "basePrice", FirebaseAnalytics.Param.DISCOUNT, "available", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getLevels", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPrice", "getBasePrice", "getDiscount", "getAvailable", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOption;", "equals", "", "other", "hashCode", "toString", "", "battle-pass", "Landroidx/annotation/Keep;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaPremiumOption {
    private final Integer available;
    private final Integer basePrice;
    private final Integer discount;
    private final Integer levels;
    private final Integer price;

    public static ArizonaPremiumOption copy$default(ArizonaPremiumOption arizonaPremiumOption, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i, Object obj) {
        if ((i & 1) != 0) {
            num = arizonaPremiumOption.levels;
        }
        if ((i & 2) != 0) {
            num2 = arizonaPremiumOption.price;
        }
        if ((i & 4) != 0) {
            num3 = arizonaPremiumOption.basePrice;
        }
        if ((i & 8) != 0) {
            num4 = arizonaPremiumOption.discount;
        }
        if ((i & 16) != 0) {
            num5 = arizonaPremiumOption.available;
        }
        Integer num6 = num5;
        Integer num7 = num3;
        return arizonaPremiumOption.copy(num, num2, num7, num4, num6);
    }

    public final Integer component1() {
        return this.levels;
    }

    public final Integer component2() {
        return this.price;
    }

    public final Integer component3() {
        return this.basePrice;
    }

    public final Integer component4() {
        return this.discount;
    }

    public final Integer component5() {
        return this.available;
    }

    public final ArizonaPremiumOption copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new ArizonaPremiumOption(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArizonaPremiumOption) {
            ArizonaPremiumOption arizonaPremiumOption = (ArizonaPremiumOption) obj;
            return Intrinsics.areEqual(this.levels, arizonaPremiumOption.levels) && Intrinsics.areEqual(this.price, arizonaPremiumOption.price) && Intrinsics.areEqual(this.basePrice, arizonaPremiumOption.basePrice) && Intrinsics.areEqual(this.discount, arizonaPremiumOption.discount) && Intrinsics.areEqual(this.available, arizonaPremiumOption.available);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.levels;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.price;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.basePrice;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discount;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.available;
        return hashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.levels;
        Integer num2 = this.price;
        Integer num3 = this.basePrice;
        Integer num4 = this.discount;
        return "ArizonaPremiumOption(levels=" + num + ", price=" + num2 + ", basePrice=" + num3 + ", discount=" + num4 + ", available=" + this.available + ")";
    }

    public ArizonaPremiumOption(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.levels = num;
        this.price = num2;
        this.basePrice = num3;
        this.discount = num4;
        this.available = num5;
    }

    public final Integer getLevels() {
        return this.levels;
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

    public final Integer getAvailable() {
        return this.available;
    }
}
