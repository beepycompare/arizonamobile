package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftsMoney;", "", "money", "", "azCoins", "ngCoins", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMoney", "()Ljava/lang/String;", "getAzCoins", "getNgCoins", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMoney {
    private final String azCoins;
    private final String money;
    private final String ngCoins;

    public static NewYearGiftsMoney copy$default(NewYearGiftsMoney newYearGiftsMoney, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newYearGiftsMoney.money;
        }
        if ((i & 2) != 0) {
            str2 = newYearGiftsMoney.azCoins;
        }
        if ((i & 4) != 0) {
            str3 = newYearGiftsMoney.ngCoins;
        }
        return newYearGiftsMoney.copy(str, str2, str3);
    }

    public final String component1() {
        return this.money;
    }

    public final String component2() {
        return this.azCoins;
    }

    public final String component3() {
        return this.ngCoins;
    }

    public final NewYearGiftsMoney copy(String money, String azCoins, String ngCoins) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(azCoins, "azCoins");
        Intrinsics.checkNotNullParameter(ngCoins, "ngCoins");
        return new NewYearGiftsMoney(money, azCoins, ngCoins);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NewYearGiftsMoney) {
            NewYearGiftsMoney newYearGiftsMoney = (NewYearGiftsMoney) obj;
            return Intrinsics.areEqual(this.money, newYearGiftsMoney.money) && Intrinsics.areEqual(this.azCoins, newYearGiftsMoney.azCoins) && Intrinsics.areEqual(this.ngCoins, newYearGiftsMoney.ngCoins);
        }
        return false;
    }

    public int hashCode() {
        return (((this.money.hashCode() * 31) + this.azCoins.hashCode()) * 31) + this.ngCoins.hashCode();
    }

    public String toString() {
        String str = this.money;
        String str2 = this.azCoins;
        return "NewYearGiftsMoney(money=" + str + ", azCoins=" + str2 + ", ngCoins=" + this.ngCoins + ")";
    }

    public NewYearGiftsMoney(String money, String azCoins, String ngCoins) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(azCoins, "azCoins");
        Intrinsics.checkNotNullParameter(ngCoins, "ngCoins");
        this.money = money;
        this.azCoins = azCoins;
        this.ngCoins = ngCoins;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getAzCoins() {
        return this.azCoins;
    }

    public final String getNgCoins() {
        return this.ngCoins;
    }
}
