package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0725y3 extends ECommerceEvent {
    public static final int d = 4;
    public static final int e = 5;
    public final int f1293a;
    public final B3 b;
    public final InterfaceC0626u8 c;

    public C0725y3(int i, ECommerceCartItem eCommerceCartItem) {
        this(i, new B3(eCommerceCartItem), new C0751z3());
    }

    public final InterfaceC0626u8 a() {
        return this.c;
    }

    @Override
    public final String getPublicDescription() {
        int i = this.f1293a;
        if (i != 4) {
            if (i != 5) {
                return "unknown cart action info";
            }
            return "remove cart item info";
        }
        return "add cart item info";
    }

    @Override
    public final List<Xi> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "CartActionInfoEvent{eventType=" + this.f1293a + ", cartItem=" + this.b + ", converter=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public C0725y3(int i, B3 b3, InterfaceC0626u8 interfaceC0626u8) {
        this.f1293a = i;
        this.b = b3;
        this.c = interfaceC0626u8;
    }
}
