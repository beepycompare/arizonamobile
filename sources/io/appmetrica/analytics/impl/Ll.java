package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;
public final class Ll implements InterfaceC0626u8 {
    public final C0767zj f654a;

    public Ll() {
        this(new C0767zj());
    }

    @Override
    public final List<Xi> fromModel(Kl kl) {
        N8 n8 = new N8();
        n8.f684a = 1;
        n8.b = new M8();
        Xi fromModel = this.f654a.fromModel(kl.f636a);
        n8.b.f665a = (J8) fromModel.f843a;
        C0518q3 c0518q3 = new C0518q3(C0518q3.b(fromModel));
        fromModel.b.getBytesTruncated();
        return Collections.singletonList(new Xi(n8, c0518q3));
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public Ll(C0767zj c0767zj) {
        this.f654a = c0767zj;
    }

    public final Kl a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}
