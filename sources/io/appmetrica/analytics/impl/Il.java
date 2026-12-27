package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Il extends ECommerceEvent {
    public final C0323ig f605a;
    public final Ng b;
    public final InterfaceC0626u8 c;

    public Il(ECommerceProduct eCommerceProduct, ECommerceReferrer eCommerceReferrer) {
        this(new C0323ig(eCommerceProduct), eCommerceReferrer == null ? null : new Ng(eCommerceReferrer), new Jl());
    }

    public final InterfaceC0626u8 a() {
        return this.c;
    }

    @Override
    public final String getPublicDescription() {
        return "shown product details info";
    }

    @Override
    public final List<Xi> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductDetailInfoEvent{product=" + this.f605a + ", referrer=" + this.b + ", converter=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public Il(C0323ig c0323ig, Ng ng, InterfaceC0626u8 interfaceC0626u8) {
        this.f605a = c0323ig;
        this.b = ng;
        this.c = interfaceC0626u8;
    }
}
