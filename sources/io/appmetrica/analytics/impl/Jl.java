package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;
public final class Jl implements InterfaceC0626u8 {
    public final C0298hg f624a;
    public final C0738yg b;

    public Jl() {
        this(new C0298hg(), new C0738yg());
    }

    @Override
    public final List<Xi> fromModel(Il il) {
        Xi xi;
        N8 n8 = new N8();
        n8.f687a = 3;
        n8.d = new L8();
        Xi fromModel = this.f624a.fromModel(il.f605a);
        n8.d.f650a = (G8) fromModel.f846a;
        Ng ng = il.b;
        if (ng != null) {
            xi = this.b.fromModel(ng);
            n8.d.b = (I8) xi.f846a;
        } else {
            xi = null;
        }
        return Collections.singletonList(new Xi(n8, new C0518q3(C0518q3.b(fromModel, xi))));
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public Jl(C0298hg c0298hg, C0738yg c0738yg) {
        this.f624a = c0298hg;
        this.b = c0738yg;
    }

    public final Il a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}
