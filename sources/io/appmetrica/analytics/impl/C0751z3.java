package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;
public final class C0751z3 implements InterfaceC0626u8 {
    public final A3 f1313a;

    public C0751z3() {
        this(new A3());
    }

    @Override
    public final List<Xi> fromModel(C0725y3 c0725y3) {
        N8 n8 = new N8();
        n8.e = new C0678w8();
        Xi fromModel = this.f1313a.fromModel(c0725y3.b);
        n8.e.f1268a = (C0704x8) fromModel.f846a;
        n8.f687a = c0725y3.f1293a;
        return Collections.singletonList(new Xi(n8, new C0518q3(C0518q3.b(fromModel))));
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public C0751z3(A3 a3) {
        this.f1313a = a3;
    }

    public final C0725y3 a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}
