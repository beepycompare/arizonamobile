package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;
public final class Yf implements Converter {
    public final C0101a0 f861a;
    public final Zf b;

    public Yf() {
        this(new C0101a0(), new Zf(30));
    }

    @Override
    public final Xi fromModel(C0117ag c0117ag) {
        int i;
        F8 f8 = new F8();
        Xi fromModel = this.f861a.fromModel(c0117ag.f891a);
        f8.f545a = (C0652v8) fromModel.f843a;
        C0513po a2 = this.b.a(c0117ag.b);
        if (Oo.a((Collection) a2.f1157a)) {
            i = 0;
        } else {
            f8.b = new C0652v8[((List) a2.f1157a).size()];
            i = 0;
            for (int i2 = 0; i2 < ((List) a2.f1157a).size(); i2++) {
                Xi fromModel2 = this.f861a.fromModel((C0127b0) ((List) a2.f1157a).get(i2));
                f8.b[i2] = (C0652v8) fromModel2.f843a;
                i += fromModel2.b.getBytesTruncated();
            }
        }
        return new Xi(f8, new C0518q3(C0518q3.b(fromModel, a2, new C0518q3(i))));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public Yf(C0101a0 c0101a0, Zf zf) {
        this.f861a = c0101a0;
        this.b = zf;
    }

    public final C0117ag a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
