package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;
public final class C0751z3 implements InterfaceC0626u8 {
    public final A3 f1310a;

    public C0751z3() {
        this(new A3());
    }

    @Override
    public final List<Xi> fromModel(C0725y3 c0725y3) {
        N8 n8 = new N8();
        n8.e = new C0678w8();
        Xi fromModel = this.f1310a.fromModel(c0725y3.b);
        n8.e.f1265a = (C0704x8) fromModel.f843a;
        n8.f684a = c0725y3.f1290a;
        return Collections.singletonList(new Xi(n8, new C0518q3(C0518q3.b(fromModel))));
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public C0751z3(A3 a3) {
        this.f1310a = a3;
    }

    public final C0725y3 a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}
