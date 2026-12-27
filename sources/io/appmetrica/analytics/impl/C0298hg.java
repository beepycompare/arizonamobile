package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;
public final class C0298hg implements Converter {
    public final Te f1023a;
    public final Yf b;
    public final C3 c;
    public final C0349jg d;
    public final Va e;
    public final Va f;

    public C0298hg() {
        this(new Te(), new Yf(), new C3(), new C0349jg(), new Va(100), new Va(1000));
    }

    @Override
    public final Xi fromModel(C0323ig c0323ig) {
        Xi xi;
        Xi xi2;
        Xi xi3;
        Xi xi4;
        G8 g8 = new G8();
        C0513po a2 = this.e.a(c0323ig.f1040a);
        g8.f568a = StringUtils.getUTF8Bytes((String) a2.f1160a);
        C0513po a3 = this.f.a(c0323ig.b);
        g8.b = StringUtils.getUTF8Bytes((String) a3.f1160a);
        List<String> list = c0323ig.c;
        Xi xi5 = null;
        if (list != null) {
            xi = this.c.fromModel(list);
            g8.c = (C0730y8) xi.f846a;
        } else {
            xi = null;
        }
        Map<String, String> map = c0323ig.d;
        if (map != null) {
            xi2 = this.f1023a.fromModel(map);
            g8.d = (E8) xi2.f846a;
        } else {
            xi2 = null;
        }
        C0117ag c0117ag = c0323ig.e;
        if (c0117ag != null) {
            xi3 = this.b.fromModel(c0117ag);
            g8.e = (F8) xi3.f846a;
        } else {
            xi3 = null;
        }
        C0117ag c0117ag2 = c0323ig.f;
        if (c0117ag2 != null) {
            xi4 = this.b.fromModel(c0117ag2);
            g8.f = (F8) xi4.f846a;
        } else {
            xi4 = null;
        }
        List<String> list2 = c0323ig.g;
        if (list2 != null) {
            xi5 = this.d.fromModel(list2);
            g8.g = (H8[]) xi5.f846a;
        }
        return new Xi(g8, new C0518q3(C0518q3.b(a2, a3, xi, xi2, xi3, xi4, xi5)));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C0298hg(Te te, Yf yf, C3 c3, C0349jg c0349jg, Va va, Va va2) {
        this.f1023a = te;
        this.b = yf;
        this.c = c3;
        this.d = c0349jg;
        this.e = va;
        this.f = va2;
    }

    public final C0323ig a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
