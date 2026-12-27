package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public abstract class AbstractC0115ae implements Ho, InterfaceC0646v2 {
    public final String f890a;
    public final int b;
    public final Vo c;
    public final W2 d;
    public PublicLogger e = PublicLogger.getAnonymousInstance();

    public AbstractC0115ae(int i, String str, Vo vo, W2 w2) {
        this.b = i;
        this.f890a = str;
        this.c = vo;
        this.d = w2;
    }

    public final Io a() {
        Io io2 = new Io();
        io2.b = this.b;
        io2.f604a = this.f890a.getBytes();
        io2.d = new Ko();
        io2.c = new Jo();
        return io2;
    }

    @Override
    public abstract void a(Go go);

    public final W2 b() {
        return this.d;
    }

    public final String c() {
        return this.f890a;
    }

    public final Vo d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        To a2 = this.c.a(this.f890a);
        if (a2.f786a) {
            return true;
        }
        this.e.warning("Attribute " + this.f890a + " of type " + ((String) AbstractC0564ro.f1191a.get(this.b)) + " is skipped because " + a2.b, new Object[0]);
        return false;
    }

    @Override
    public final void a(PublicLogger publicLogger) {
        this.e = publicLogger;
    }
}
