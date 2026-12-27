package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
public final class A3 implements Converter {
    public final C0298hg f456a;
    public final N7 b;
    public final Yf c;
    public final C0738yg d;

    public A3() {
        this(new C0298hg(), new N7(), new Yf(), new C0738yg());
    }

    @Override
    public final Xi fromModel(B3 b3) {
        Xi xi;
        C0704x8 c0704x8 = new C0704x8();
        Xi fromModel = this.f456a.fromModel(b3.f473a);
        c0704x8.f1284a = (G8) fromModel.f846a;
        c0704x8.c = this.b.fromModel(b3.b);
        Xi fromModel2 = this.c.fromModel(b3.c);
        c0704x8.d = (F8) fromModel2.f846a;
        Ng ng = b3.d;
        if (ng != null) {
            xi = this.d.fromModel(ng);
            c0704x8.b = (I8) xi.f846a;
        } else {
            xi = null;
        }
        return new Xi(c0704x8, new C0518q3(C0518q3.b(fromModel, fromModel2, xi)));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public A3(C0298hg c0298hg, N7 n7, Yf yf, C0738yg c0738yg) {
        this.f456a = c0298hg;
        this.b = n7;
        this.c = yf;
        this.d = c0738yg;
    }

    public final B3 a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
