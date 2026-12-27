package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;
public final class Hl implements InterfaceC0626u8 {
    public final C0767zj f588a;
    public final C0298hg b;

    public Hl() {
        this(new C0767zj(), new C0298hg());
    }

    @Override
    public final List<Xi> fromModel(Gl gl) {
        N8 n8 = new N8();
        n8.f687a = 2;
        n8.c = new K8();
        Xi fromModel = this.f588a.fromModel(gl.b);
        n8.c.b = (J8) fromModel.f846a;
        Xi fromModel2 = this.b.fromModel(gl.f572a);
        n8.c.f633a = (G8) fromModel2.f846a;
        return Collections.singletonList(new Xi(n8, new C0518q3(C0518q3.b(fromModel, fromModel2))));
    }

    @Override
    public final Object toModel(Object obj) {
        List list = (List) obj;
        throw new UnsupportedOperationException();
    }

    public Hl(C0767zj c0767zj, C0298hg c0298hg) {
        this.f588a = c0767zj;
        this.b = c0298hg;
    }

    public final Gl a(List<Xi> list) {
        throw new UnsupportedOperationException();
    }
}
