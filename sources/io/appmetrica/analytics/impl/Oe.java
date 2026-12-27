package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Oe extends ECommerceEvent {
    public static final int d = 6;
    public static final int e = 7;
    public final int f708a;
    public final Qe b;
    public final InterfaceC0626u8 c;

    public Oe(int i, ECommerceOrder eCommerceOrder) {
        this(i, new Qe(eCommerceOrder), new Pe());
    }

    public final InterfaceC0626u8 a() {
        return this.c;
    }

    @Override
    public final String getPublicDescription() {
        return "order info";
    }

    @Override
    public final List<Xi> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "OrderInfoEvent{eventType=" + this.f708a + ", order=" + this.b + ", converter=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public Oe(int i, Qe qe, InterfaceC0626u8 interfaceC0626u8) {
        this.f708a = i;
        this.b = qe;
        this.c = interfaceC0626u8;
    }
}
