package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class C0738yg implements Converter {
    public final C0767zj f1301a;
    public final Va b;
    public final Va c;

    public C0738yg() {
        this(new C0767zj(), new Va(100), new Va(2048));
    }

    @Override
    public final Xi fromModel(Ng ng) {
        Xi xi;
        I8 i8 = new I8();
        C0513po a2 = this.b.a(ng.f690a);
        i8.f595a = StringUtils.getUTF8Bytes((String) a2.f1157a);
        C0513po a3 = this.c.a(ng.b);
        i8.b = StringUtils.getUTF8Bytes((String) a3.f1157a);
        Dj dj = ng.c;
        if (dj != null) {
            xi = this.f1301a.fromModel(dj);
            i8.c = (J8) xi.f843a;
        } else {
            xi = null;
        }
        return new Xi(i8, new C0518q3(C0518q3.b(a2, a3, xi)));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C0738yg(C0767zj c0767zj, Va va, Va va2) {
        this.f1301a = c0767zj;
        this.b = va;
        this.c = va2;
    }

    public final Ng a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
