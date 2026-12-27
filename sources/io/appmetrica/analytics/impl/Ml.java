package io.appmetrica.analytics.impl;
public final class Ml implements Vo {
    public final B0 f673a;

    public Ml(B0 b0) {
        this.f673a = b0;
    }

    @Override
    public final To a(Void r3) {
        this.f673a.getClass();
        if (B0.a()) {
            return new To(this, true, "");
        }
        return new To(this, false, "AppMetrica isn't initialized. Use AppMetrica#activate(android.content.Context, String) method to activate.");
    }

    public final To a() {
        return a((Void) null);
    }
}
