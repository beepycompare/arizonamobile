package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import java.math.BigDecimal;
public final class C0127b0 {
    public final BigDecimal f903a;
    public final String b;

    public C0127b0(ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    public final String toString() {
        return "AmountWrapper{amount=" + this.f903a + ", unit='" + this.b + "'}";
    }

    public C0127b0(BigDecimal bigDecimal, String str) {
        this.f903a = bigDecimal;
        this.b = str;
    }
}
