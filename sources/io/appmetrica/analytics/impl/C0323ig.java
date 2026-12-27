package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0323ig {
    public final String f1040a;
    public final String b;
    public final List c;
    public final Map d;
    public final C0117ag e;
    public final C0117ag f;
    public final List g;

    public C0323ig(ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new C0117ag(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() != null ? new C0117ag(eCommerceProduct.getOriginalPrice()) : null, CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getPromocodes()));
    }

    public final String toString() {
        return "ProductWrapper{sku='" + this.f1040a + "', name='" + this.b + "', categoriesPath=" + this.c + ", payload=" + this.d + ", actualPrice=" + this.e + ", originalPrice=" + this.f + ", promocodes=" + this.g + AbstractJsonLexerKt.END_OBJ;
    }

    public C0323ig(String str, String str2, List list, Map map, C0117ag c0117ag, C0117ag c0117ag2, List list2) {
        this.f1040a = str;
        this.b = str2;
        this.c = list;
        this.d = map;
        this.e = c0117ag;
        this.f = c0117ag2;
        this.g = list2;
    }
}
