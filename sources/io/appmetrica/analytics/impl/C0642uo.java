package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
public final class C0642uo implements ProtobufConverter {
    public final C0331io f1242a;
    public final Y b;
    public final C0702x6 c;
    public final C0201dm d;
    public final Cif e;
    public final C0348jf f;

    public C0642uo() {
        this(new C0331io(), new Y(new C0125ao()), new C0702x6(), new C0201dm(), new Cif(), new C0348jf());
    }

    @Override
    public final C0391l6 fromModel(C0616to c0616to) {
        C0391l6 c0391l6 = new C0391l6();
        C0357jo c0357jo = c0616to.f1225a;
        if (c0357jo != null) {
            c0391l6.f1079a = this.f1242a.fromModel(c0357jo);
        }
        X x = c0616to.b;
        if (x != null) {
            c0391l6.b = this.b.fromModel(x);
        }
        List<C0252fm> list = c0616to.c;
        if (list != null) {
            c0391l6.e = this.d.fromModel(list);
        }
        String str = c0616to.g;
        if (str != null) {
            c0391l6.c = str;
        }
        c0391l6.d = this.c.a(c0616to.h);
        if (!StringUtils.isNullOrEmpty(c0616to.d)) {
            c0391l6.h = this.e.fromModel(c0616to.d);
        }
        if (!StringUtils.isNullOrEmpty(c0616to.e)) {
            c0391l6.i = c0616to.e.getBytes();
        }
        if (!Oo.a(c0616to.f)) {
            c0391l6.j = this.f.fromModel(c0616to.f);
        }
        return c0391l6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0391l6 c0391l6 = (C0391l6) obj;
        throw new UnsupportedOperationException();
    }

    public C0642uo(C0331io c0331io, Y y, C0702x6 c0702x6, C0201dm c0201dm, Cif cif, C0348jf c0348jf) {
        this.b = y;
        this.f1242a = c0331io;
        this.c = c0702x6;
        this.d = c0201dm;
        this.e = cif;
        this.f = c0348jf;
    }

    public final C0616to a(C0391l6 c0391l6) {
        throw new UnsupportedOperationException();
    }
}
