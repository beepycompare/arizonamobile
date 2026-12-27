package ru.mrlargha.feature.battlepassWinter2025.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u008c\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001a\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0013¨\u00061"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/RodinaGiftCheckResult;", "", "ok", "", "error", "", "nickname", "pass", "remaining", FirebaseAnalytics.Param.DISCOUNT, "tariff", "tariffs", "", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff;", FirebaseAnalytics.Param.PRICE, "finalPrice", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getOk", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getError", "()Ljava/lang/String;", "getNickname", "getPass", "getRemaining", "getDiscount", "getTariff", "getTariffs", "()Ljava/util/List;", "getPrice", "getFinalPrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lru/mrlargha/feature/battlepassWinter2025/data/RodinaGiftCheckResult;", "equals", "", "other", "hashCode", "toString", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaGiftCheckResult {
    private final Integer discount;
    private final String error;
    private final Integer finalPrice;
    private final String nickname;
    private final Integer ok;
    private final Integer pass;
    private final Integer price;
    private final Integer remaining;
    private final Integer tariff;
    private final List<RodinaPremiumTariff> tariffs;

    public static RodinaGiftCheckResult copy$default(RodinaGiftCheckResult rodinaGiftCheckResult, Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, Integer num5, List list, Integer num6, Integer num7, int i, Object obj) {
        if ((i & 1) != 0) {
            num = rodinaGiftCheckResult.ok;
        }
        if ((i & 2) != 0) {
            str = rodinaGiftCheckResult.error;
        }
        if ((i & 4) != 0) {
            str2 = rodinaGiftCheckResult.nickname;
        }
        if ((i & 8) != 0) {
            num2 = rodinaGiftCheckResult.pass;
        }
        if ((i & 16) != 0) {
            num3 = rodinaGiftCheckResult.remaining;
        }
        if ((i & 32) != 0) {
            num4 = rodinaGiftCheckResult.discount;
        }
        if ((i & 64) != 0) {
            num5 = rodinaGiftCheckResult.tariff;
        }
        List<RodinaPremiumTariff> list2 = list;
        if ((i & 128) != 0) {
            list2 = rodinaGiftCheckResult.tariffs;
        }
        if ((i & 256) != 0) {
            num6 = rodinaGiftCheckResult.price;
        }
        if ((i & 512) != 0) {
            num7 = rodinaGiftCheckResult.finalPrice;
        }
        Integer num8 = num6;
        Integer num9 = num7;
        Integer num10 = num5;
        List list3 = list2;
        Integer num11 = num3;
        Integer num12 = num4;
        return rodinaGiftCheckResult.copy(num, str, str2, num2, num11, num12, num10, list3, num8, num9);
    }

    public final Integer component1() {
        return this.ok;
    }

    public final Integer component10() {
        return this.finalPrice;
    }

    public final String component2() {
        return this.error;
    }

    public final String component3() {
        return this.nickname;
    }

    public final Integer component4() {
        return this.pass;
    }

    public final Integer component5() {
        return this.remaining;
    }

    public final Integer component6() {
        return this.discount;
    }

    public final Integer component7() {
        return this.tariff;
    }

    public final List<RodinaPremiumTariff> component8() {
        return this.tariffs;
    }

    public final Integer component9() {
        return this.price;
    }

    public final RodinaGiftCheckResult copy(Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, Integer num5, List<RodinaPremiumTariff> list, Integer num6, Integer num7) {
        return new RodinaGiftCheckResult(num, str, str2, num2, num3, num4, num5, list, num6, num7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RodinaGiftCheckResult) {
            RodinaGiftCheckResult rodinaGiftCheckResult = (RodinaGiftCheckResult) obj;
            return Intrinsics.areEqual(this.ok, rodinaGiftCheckResult.ok) && Intrinsics.areEqual(this.error, rodinaGiftCheckResult.error) && Intrinsics.areEqual(this.nickname, rodinaGiftCheckResult.nickname) && Intrinsics.areEqual(this.pass, rodinaGiftCheckResult.pass) && Intrinsics.areEqual(this.remaining, rodinaGiftCheckResult.remaining) && Intrinsics.areEqual(this.discount, rodinaGiftCheckResult.discount) && Intrinsics.areEqual(this.tariff, rodinaGiftCheckResult.tariff) && Intrinsics.areEqual(this.tariffs, rodinaGiftCheckResult.tariffs) && Intrinsics.areEqual(this.price, rodinaGiftCheckResult.price) && Intrinsics.areEqual(this.finalPrice, rodinaGiftCheckResult.finalPrice);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.ok;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.error;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nickname;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.pass;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.remaining;
        int hashCode5 = (hashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discount;
        int hashCode6 = (hashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.tariff;
        int hashCode7 = (hashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<RodinaPremiumTariff> list = this.tariffs;
        int hashCode8 = (hashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num6 = this.price;
        int hashCode9 = (hashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.finalPrice;
        return hashCode9 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.ok;
        String str = this.error;
        String str2 = this.nickname;
        Integer num2 = this.pass;
        Integer num3 = this.remaining;
        Integer num4 = this.discount;
        Integer num5 = this.tariff;
        List<RodinaPremiumTariff> list = this.tariffs;
        Integer num6 = this.price;
        return "RodinaGiftCheckResult(ok=" + num + ", error=" + str + ", nickname=" + str2 + ", pass=" + num2 + ", remaining=" + num3 + ", discount=" + num4 + ", tariff=" + num5 + ", tariffs=" + list + ", price=" + num6 + ", finalPrice=" + this.finalPrice + ")";
    }

    public RodinaGiftCheckResult(Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, Integer num5, List<RodinaPremiumTariff> list, Integer num6, Integer num7) {
        this.ok = num;
        this.error = str;
        this.nickname = str2;
        this.pass = num2;
        this.remaining = num3;
        this.discount = num4;
        this.tariff = num5;
        this.tariffs = list;
        this.price = num6;
        this.finalPrice = num7;
    }

    public final Integer getOk() {
        return this.ok;
    }

    public final String getError() {
        return this.error;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final Integer getPass() {
        return this.pass;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final Integer getDiscount() {
        return this.discount;
    }

    public final Integer getTariff() {
        return this.tariff;
    }

    public final List<RodinaPremiumTariff> getTariffs() {
        return this.tariffs;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final Integer getFinalPrice() {
        return this.finalPrice;
    }
}
