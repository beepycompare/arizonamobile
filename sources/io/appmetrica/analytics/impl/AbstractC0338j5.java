package io.appmetrica.analytics.impl;
public abstract class AbstractC0338j5 {
    public final C0442n5 f1050a;
    public final String b = "[ComponentMigrationToV113]";

    public AbstractC0338j5(C0442n5 c0442n5) {
        this.f1050a = c0442n5;
    }

    public final C0442n5 a() {
        return this.f1050a;
    }

    public final String b() {
        return this.b;
    }

    public abstract boolean b(int i);

    public abstract void c();

    public final void a(int i) {
        if (b(i)) {
            c();
        }
    }
}
