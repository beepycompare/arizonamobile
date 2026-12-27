package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingMe;", "", "place", "", "levels", ArizonaBattlePassContract.PAGE_PREMIUM, "prize", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPlace", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLevels", "getPremium", "getPrize", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingMe;", "equals", "", "other", "hashCode", "toString", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaRatingMe {
    private final Integer levels;
    private final Integer place;
    private final Integer premium;
    private final Integer prize;

    public static RodinaRatingMe copy$default(RodinaRatingMe rodinaRatingMe, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaRatingMe.place;
        }
        if ((i & 2) != 0) {
            num2 = rodinaRatingMe.levels;
        }
        if ((i & 4) != 0) {
            num3 = rodinaRatingMe.premium;
        }
        if ((i & 8) != 0) {
            num4 = rodinaRatingMe.prize;
        }
        return rodinaRatingMe.copy(num, num2, num3, num4);
    }

    public final Integer component1() {
        return this.place;
    }

    public final Integer component2() {
        return this.levels;
    }

    public final Integer component3() {
        return this.premium;
    }

    public final Integer component4() {
        return this.prize;
    }

    public final RodinaRatingMe copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new RodinaRatingMe(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaRatingMe) {
            RodinaRatingMe rodinaRatingMe = (RodinaRatingMe) obj;
            return Intrinsics.areEqual(this.place, rodinaRatingMe.place) && Intrinsics.areEqual(this.levels, rodinaRatingMe.levels) && Intrinsics.areEqual(this.premium, rodinaRatingMe.premium) && Intrinsics.areEqual(this.prize, rodinaRatingMe.prize);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.place;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.levels;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.premium;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.prize;
        return hashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.place;
        Integer num2 = this.levels;
        Integer num3 = this.premium;
        return "RodinaRatingMe(place=" + num + ", levels=" + num2 + ", premium=" + num3 + ", prize=" + this.prize + ")";
    }

    public RodinaRatingMe(Integer num, Integer num2, Integer num3, Integer num4) {
        this.place = num;
        this.levels = num2;
        this.premium = num3;
        this.prize = num4;
    }

    public final Integer getPlace() {
        return this.place;
    }

    public final Integer getLevels() {
        return this.levels;
    }

    public final Integer getPremium() {
        return this.premium;
    }

    public final Integer getPrize() {
        return this.prize;
    }
}
