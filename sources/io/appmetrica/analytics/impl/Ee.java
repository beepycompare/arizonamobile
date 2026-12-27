package io.appmetrica.analytics.impl;
public final class Ee implements Hg {
    public final String f536a;
    public final String b;

    public Ee(String str) {
        this.f536a = str;
        this.b = str == null ? "<unknown-package-installer>" : str;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final void a(Dg dg) {
        dg.a(new Jg("Package installer " + this.f536a + " is not supported", null, 2, null));
    }
}
