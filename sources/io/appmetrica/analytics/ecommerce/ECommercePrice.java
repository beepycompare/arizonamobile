package io.appmetrica.analytics.ecommerce;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public class ECommercePrice {
    private final ECommerceAmount f397a;
    private List b;

    public ECommercePrice(ECommerceAmount eCommerceAmount) {
        this.f397a = eCommerceAmount;
    }

    public ECommerceAmount getFiat() {
        return this.f397a;
    }

    public List<ECommerceAmount> getInternalComponents() {
        return this.b;
    }

    public ECommercePrice setInternalComponents(List<ECommerceAmount> list) {
        this.b = list;
        return this;
    }

    public String toString() {
        return "ECommercePrice{fiat=" + this.f397a + ", internalComponents=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
