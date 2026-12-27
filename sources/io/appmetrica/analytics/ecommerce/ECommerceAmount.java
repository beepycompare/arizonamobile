package io.appmetrica.analytics.ecommerce;

import io.appmetrica.analytics.impl.Oo;
import java.math.BigDecimal;
public class ECommerceAmount {
    private final BigDecimal f391a;
    private final String b;

    public ECommerceAmount(long j, String str) {
        this(Oo.a(j), str);
    }

    public BigDecimal getAmount() {
        return this.f391a;
    }

    public String getUnit() {
        return this.b;
    }

    public String toString() {
        return "ECommerceAmount{amount=" + this.f391a + ", unit='" + this.b + "'}";
    }

    public ECommerceAmount(double d, String str) {
        this(new BigDecimal(Oo.a(d)), str);
    }

    public ECommerceAmount(BigDecimal bigDecimal, String str) {
        this.f391a = bigDecimal;
        this.b = str;
    }
}
