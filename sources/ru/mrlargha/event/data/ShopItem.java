package ru.mrlargha.event.data;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lru/mrlargha/event/data/ShopItem;", "", TtmlNode.ATTR_ID, "", "name", "", "recived", "image", "icon", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.CURRENCY, "<init>", "(ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getRecived", "getImage", "getIcon", "getPrice", "getCurrency", "isAzCoins", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ShopItem {
    private final String currency;
    private final String icon;
    private final int id;
    private final int image;
    private final String name;
    private final int price;
    private final int recived;

    public static ShopItem copy$default(ShopItem shopItem, int i, String str, int i2, int i3, String str2, int i4, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = shopItem.id;
        }
        if ((i5 & 2) != 0) {
            str = shopItem.name;
        }
        if ((i5 & 4) != 0) {
            i2 = shopItem.recived;
        }
        if ((i5 & 8) != 0) {
            i3 = shopItem.image;
        }
        if ((i5 & 16) != 0) {
            str2 = shopItem.icon;
        }
        if ((i5 & 32) != 0) {
            i4 = shopItem.price;
        }
        if ((i5 & 64) != 0) {
            str3 = shopItem.currency;
        }
        int i6 = i4;
        String str4 = str3;
        String str5 = str2;
        int i7 = i2;
        return shopItem.copy(i, str, i7, i3, str5, i6, str4);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.recived;
    }

    public final int component4() {
        return this.image;
    }

    public final String component5() {
        return this.icon;
    }

    public final int component6() {
        return this.price;
    }

    public final String component7() {
        return this.currency;
    }

    public final ShopItem copy(int i, String name, int i2, int i3, String str, int i4, String currency) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new ShopItem(i, name, i2, i3, str, i4, currency);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShopItem) {
            ShopItem shopItem = (ShopItem) obj;
            return this.id == shopItem.id && Intrinsics.areEqual(this.name, shopItem.name) && this.recived == shopItem.recived && this.image == shopItem.image && Intrinsics.areEqual(this.icon, shopItem.icon) && this.price == shopItem.price && Intrinsics.areEqual(this.currency, shopItem.currency);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.recived)) * 31) + Integer.hashCode(this.image)) * 31;
        String str = this.icon;
        return ((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.price)) * 31) + this.currency.hashCode();
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        int i2 = this.recived;
        int i3 = this.image;
        String str2 = this.icon;
        int i4 = this.price;
        return "ShopItem(id=" + i + ", name=" + str + ", recived=" + i2 + ", image=" + i3 + ", icon=" + str2 + ", price=" + i4 + ", currency=" + this.currency + ")";
    }

    public ShopItem(int i, String name, int i2, int i3, String str, int i4, String currency) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.id = i;
        this.name = name;
        this.recived = i2;
        this.image = i3;
        this.icon = str;
        this.price = i4;
        this.currency = currency;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRecived() {
        return this.recived;
    }

    public final int getImage() {
        return this.image;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getPrice() {
        return this.price;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final boolean isAzCoins() {
        return !Intrinsics.areEqual(this.currency, "coin");
    }
}
