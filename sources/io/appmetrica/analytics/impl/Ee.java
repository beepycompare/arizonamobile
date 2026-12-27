package io.appmetrica.analytics.impl;
public final class Ee implements Hg {
    public final String f533a;
    public final String b;

    public Ee(String str) {
        this.f533a = str;
        this.b = str == null ? "<unknown-package-installer>" : str;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final void a(Dg dg) {
        dg.a(new Jg("Package installer " + this.f533a + " is not supported", null, 2, null));
    }
}
