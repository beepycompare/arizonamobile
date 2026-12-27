package io.appmetrica.analytics.impl;
public class C0435mo implements InterfaceC0146bj {
    public final int f1105a;
    public final int b;
    public int c = 0;

    public C0435mo(int i, int i2) {
        this.f1105a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        int i = this.c;
        this.c = i + 1;
        return i < this.f1105a;
    }

    public final void c() {
        this.c = 0;
    }
}
