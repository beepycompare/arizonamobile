package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumScreenData;", "", "remaining", "", ArizonaBattlePassContract.PAGE_PREMIUM, "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumOffer;", "plus", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumPlusOffer;", "<init>", "(Ljava/lang/Integer;Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumOffer;Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumPlusOffer;)V", "getRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPremium", "()Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumOffer;", "getPlus", "()Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumPlusOffer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumOffer;Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumPlusOffer;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumScreenData;", "equals", "", "other", "hashCode", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaPremiumScreenData {
    private final RodinaPremiumPlusOffer plus;
    private final RodinaPremiumOffer premium;
    private final Integer remaining;

    public static RodinaPremiumScreenData copy$default(RodinaPremiumScreenData rodinaPremiumScreenData, Integer num, RodinaPremiumOffer rodinaPremiumOffer, RodinaPremiumPlusOffer rodinaPremiumPlusOffer, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaPremiumScreenData.remaining;
        }
        if ((i & 2) != 0) {
            rodinaPremiumOffer = rodinaPremiumScreenData.premium;
        }
        if ((i & 4) != 0) {
            rodinaPremiumPlusOffer = rodinaPremiumScreenData.plus;
        }
        return rodinaPremiumScreenData.copy(num, rodinaPremiumOffer, rodinaPremiumPlusOffer);
    }

    public final Integer component1() {
        return this.remaining;
    }

    public final RodinaPremiumOffer component2() {
        return this.premium;
    }

    public final RodinaPremiumPlusOffer component3() {
        return this.plus;
    }

    public final RodinaPremiumScreenData copy(Integer num, RodinaPremiumOffer rodinaPremiumOffer, RodinaPremiumPlusOffer rodinaPremiumPlusOffer) {
        return new RodinaPremiumScreenData(num, rodinaPremiumOffer, rodinaPremiumPlusOffer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaPremiumScreenData) {
            RodinaPremiumScreenData rodinaPremiumScreenData = (RodinaPremiumScreenData) obj;
            return Intrinsics.areEqual(this.remaining, rodinaPremiumScreenData.remaining) && Intrinsics.areEqual(this.premium, rodinaPremiumScreenData.premium) && Intrinsics.areEqual(this.plus, rodinaPremiumScreenData.plus);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.remaining;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        RodinaPremiumOffer rodinaPremiumOffer = this.premium;
        int hashCode2 = (hashCode + (rodinaPremiumOffer == null ? 0 : rodinaPremiumOffer.hashCode())) * 31;
        RodinaPremiumPlusOffer rodinaPremiumPlusOffer = this.plus;
        return hashCode2 + (rodinaPremiumPlusOffer != null ? rodinaPremiumPlusOffer.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.remaining;
        RodinaPremiumOffer rodinaPremiumOffer = this.premium;
        return "RodinaPremiumScreenData(remaining=" + num + ", premium=" + rodinaPremiumOffer + ", plus=" + this.plus + ")";
    }

    public RodinaPremiumScreenData(Integer num, RodinaPremiumOffer rodinaPremiumOffer, RodinaPremiumPlusOffer rodinaPremiumPlusOffer) {
        this.remaining = num;
        this.premium = rodinaPremiumOffer;
        this.plus = rodinaPremiumPlusOffer;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final RodinaPremiumOffer getPremium() {
        return this.premium;
    }

    public final RodinaPremiumPlusOffer getPlus() {
        return this.plus;
    }
}
