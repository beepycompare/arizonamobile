package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class B3 {
    public final C0323ig f473a;
    public final BigDecimal b;
    public final C0117ag c;
    public final Ng d;

    public B3(ECommerceCartItem eCommerceCartItem) {
        this(new C0323ig(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C0117ag(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new Ng(eCommerceCartItem.getReferrer()));
    }

    public final String toString() {
        return "CartItemWrapper{product=" + this.f473a + ", quantity=" + this.b + ", revenue=" + this.c + ", referrer=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }

    public B3(C0323ig c0323ig, BigDecimal bigDecimal, C0117ag c0117ag, Ng ng) {
        this.f473a = c0323ig;
        this.b = bigDecimal;
        this.c = c0117ag;
        this.d = ng;
    }
}
