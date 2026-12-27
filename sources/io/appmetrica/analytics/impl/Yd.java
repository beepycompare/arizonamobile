package io.appmetrica.analytics.impl;
public abstract class Yd extends AbstractC0711xf {
    public Yd(InterfaceC0344jb interfaceC0344jb, String str) {
        super(interfaceC0344jb, str);
    }

    @Override
    public final String a(String str, String str2) {
        return this.f1286a.getString(g(str), str2);
    }

    @Override
    public final Zl b(String str, String str2) {
        return d(g(str), str2);
    }

    @Override
    public Zl e(String str) {
        return f(g(str));
    }

    public abstract String g(String str);

    public Yd(InterfaceC0344jb interfaceC0344jb) {
        this(interfaceC0344jb, null);
    }

    @Override
    public final Zl b(String str, int i) {
        return d(g(str), i);
    }

    @Override
    public final int a(String str, int i) {
        return this.f1286a.getInt(g(str), i);
    }

    @Override
    public final Zl b(String str, long j) {
        return d(g(str), j);
    }

    @Override
    public final Zl b(String str, boolean z) {
        return d(g(str), z);
    }

    @Override
    public final long a(String str, long j) {
        return this.f1286a.getLong(g(str), j);
    }

    @Override
    public final boolean b(String str) {
        return this.f1286a.a(g(str));
    }

    @Override
    public final boolean a(String str, boolean z) {
        return this.f1286a.getBoolean(g(str), z);
    }
}
