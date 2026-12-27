package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Gl extends ECommerceEvent {
    public final C0323ig f572a;
    public final Dj b;
    public final InterfaceC0626u8 c;

    public Gl(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        this(new C0323ig(eCommerceProduct), new Dj(eCommerceScreen), new Hl());
    }

    public final InterfaceC0626u8 a() {
        return this.c;
    }

    @Override
    public final String getPublicDescription() {
        return "shown product card info";
    }

    @Override
    public final List<Xi> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductCardInfoEvent{product=" + this.f572a + ", screen=" + this.b + ", converter=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public Gl(C0323ig c0323ig, Dj dj, InterfaceC0626u8 interfaceC0626u8) {
        this.f572a = c0323ig;
        this.b = dj;
        this.c = interfaceC0626u8;
    }
}
