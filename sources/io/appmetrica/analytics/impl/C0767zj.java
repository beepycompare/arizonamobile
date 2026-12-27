package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;
public final class C0767zj implements Converter {
    public final Te f1326a;
    public final C3 b;
    public final Va c;
    public final Va d;

    public C0767zj() {
        this(new Te(), new C3(), new Va(100), new Va(1000));
    }

    @Override
    public final Xi fromModel(Dj dj) {
        Xi xi;
        J8 j8 = new J8();
        C0513po a2 = this.c.a(dj.f522a);
        j8.f616a = StringUtils.getUTF8Bytes((String) a2.f1160a);
        List<String> list = dj.b;
        Xi xi2 = null;
        if (list != null) {
            xi = this.b.fromModel(list);
            j8.b = (C0730y8) xi.f846a;
        } else {
            xi = null;
        }
        C0513po a3 = this.d.a(dj.c);
        j8.c = StringUtils.getUTF8Bytes((String) a3.f1160a);
        Map<String, String> map = dj.d;
        if (map != null) {
            xi2 = this.f1326a.fromModel(map);
            j8.d = (E8) xi2.f846a;
        }
        return new Xi(j8, new C0518q3(C0518q3.b(a2, xi, a3, xi2)));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C0767zj(Te te, C3 c3, Va va, Va va2) {
        this.f1326a = te;
        this.b = c3;
        this.c = va;
        this.d = va2;
    }

    public final Dj a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
