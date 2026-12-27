package io.appmetrica.analytics.ecommerce;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public class ECommercePrice {
    private final ECommerceAmount f394a;
    private List b;

    public ECommercePrice(ECommerceAmount eCommerceAmount) {
        this.f394a = eCommerceAmount;
    }

    public ECommerceAmount getFiat() {
        return this.f394a;
    }

    public List<ECommerceAmount> getInternalComponents() {
        return this.b;
    }

    public ECommercePrice setInternalComponents(List<ECommerceAmount> list) {
        this.b = list;
        return this;
    }

    public String toString() {
        return "ECommercePrice{fiat=" + this.f394a + ", internalComponents=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
