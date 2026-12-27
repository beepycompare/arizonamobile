package io.appmetrica.analytics.impl;
public final class Ce implements Vo {
    public final String f500a;

    public Ce(String str) {
        this.f500a = str;
    }

    @Override
    public final To a(Object obj) {
        if (obj == null) {
            return new To(this, false, this.f500a + " is null.");
        }
        return new To(this, true, "");
    }

    public final String a() {
        return this.f500a;
    }
}
