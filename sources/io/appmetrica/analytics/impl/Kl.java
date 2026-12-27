package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Kl extends ECommerceEvent {
    public final Dj f639a;
    public final InterfaceC0626u8 b;

    public Kl(ECommerceScreen eCommerceScreen) {
        this(new Dj(eCommerceScreen), new Ll());
    }

    public final InterfaceC0626u8 a() {
        return this.b;
    }

    @Override
    public final String getPublicDescription() {
        return "shown screen info";
    }

    @Override
    public final List<Xi> toProto() {
        return (List) this.b.fromModel(this);
    }

    public final String toString() {
        return "ShownScreenInfoEvent{screen=" + this.f639a + ", converter=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public Kl(Dj dj, InterfaceC0626u8 interfaceC0626u8) {
        this.f639a = dj;
        this.b = interfaceC0626u8;
    }
}
