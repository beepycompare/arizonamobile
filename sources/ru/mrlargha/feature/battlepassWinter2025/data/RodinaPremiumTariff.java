package ru.mrlargha.feature.battlepassWinter2025.data;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001 B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013¨\u0006!"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff;", "", TtmlNode.ATTR_ID, "", "levels", FirebaseAnalytics.Param.PRICE, "finalPrice", "available", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLevels", "getPrice", "getFinalPrice", "getAvailable", "isAvailable", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff;", "equals", "other", "hashCode", "toString", "", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaPremiumTariff {
    public static final int ALL_LEVELS_ID = 3;
    public static final Companion Companion = new Companion(null);
    private final Integer available;
    private final Integer finalPrice;
    private final Integer id;
    private final Integer levels;
    private final Integer price;

    public static RodinaPremiumTariff copy$default(RodinaPremiumTariff rodinaPremiumTariff, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaPremiumTariff.id;
        }
        if ((i & 2) != 0) {
            num2 = rodinaPremiumTariff.levels;
        }
        if ((i & 4) != 0) {
            num3 = rodinaPremiumTariff.price;
        }
        if ((i & 8) != 0) {
            num4 = rodinaPremiumTariff.finalPrice;
        }
        if ((i & 16) != 0) {
            num5 = rodinaPremiumTariff.available;
        }
        Integer num6 = num5;
        Integer num7 = num3;
        return rodinaPremiumTariff.copy(num, num2, num7, num4, num6);
    }

    public final Integer component1() {
        return this.id;
    }

    public final Integer component2() {
        return this.levels;
    }

    public final Integer component3() {
        return this.price;
    }

    public final Integer component4() {
        return this.finalPrice;
    }

    public final Integer component5() {
        return this.available;
    }

    public final RodinaPremiumTariff copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new RodinaPremiumTariff(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaPremiumTariff) {
            RodinaPremiumTariff rodinaPremiumTariff = (RodinaPremiumTariff) obj;
            return Intrinsics.areEqual(this.id, rodinaPremiumTariff.id) && Intrinsics.areEqual(this.levels, rodinaPremiumTariff.levels) && Intrinsics.areEqual(this.price, rodinaPremiumTariff.price) && Intrinsics.areEqual(this.finalPrice, rodinaPremiumTariff.finalPrice) && Intrinsics.areEqual(this.available, rodinaPremiumTariff.available);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.id;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.levels;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.price;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.finalPrice;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.available;
        return hashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.id;
        Integer num2 = this.levels;
        Integer num3 = this.price;
        Integer num4 = this.finalPrice;
        return "RodinaPremiumTariff(id=" + num + ", levels=" + num2 + ", price=" + num3 + ", finalPrice=" + num4 + ", available=" + this.available + ")";
    }

    public RodinaPremiumTariff(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.id = num;
        this.levels = num2;
        this.price = num3;
        this.finalPrice = num4;
        this.available = num5;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getLevels() {
        return this.levels;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final Integer getFinalPrice() {
        return this.finalPrice;
    }

    public final Integer getAvailable() {
        return this.available;
    }

    public final boolean isAvailable() {
        Integer num = this.available;
        return num != null && num.intValue() == 1;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff$Companion;", "", "<init>", "()V", "ALL_LEVELS_ID", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
