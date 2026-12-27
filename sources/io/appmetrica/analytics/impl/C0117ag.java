package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import io.appmetrica.analytics.ecommerce.ECommercePrice;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0117ag {
    public final C0127b0 f894a;
    public final List b;

    public C0117ag(ECommercePrice eCommercePrice) {
        this(new C0127b0(eCommercePrice.getFiat()), a(eCommercePrice.getInternalComponents()));
    }

    public static LinkedList a(List list) {
        if (list != null) {
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ECommerceAmount eCommerceAmount = (ECommerceAmount) it.next();
                linkedList.add(new C0127b0(eCommerceAmount.getAmount(), eCommerceAmount.getUnit()));
            }
            return linkedList;
        }
        return null;
    }

    public final String toString() {
        return "PriceWrapper{fiat=" + this.f894a + ", internalComponents=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }

    public C0117ag(C0127b0 c0127b0, LinkedList linkedList) {
        this.f894a = c0127b0;
        this.b = linkedList;
    }
}
