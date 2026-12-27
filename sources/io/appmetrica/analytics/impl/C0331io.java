package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;
public final class C0331io implements ProtobufConverter {
    public final C0201dm f1048a;

    public C0331io() {
        this(new C0201dm());
    }

    @Override
    public final C0546r6 fromModel(C0357jo c0357jo) {
        C0546r6 c0546r6 = new C0546r6();
        c0546r6.f1185a = (String) WrapUtils.getOrDefault(c0357jo.f1063a, "");
        c0546r6.b = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(c0357jo.b, ""));
        List<C0252fm> list = c0357jo.c;
        if (list != null) {
            c0546r6.c = this.f1048a.fromModel(list);
        }
        C0357jo c0357jo2 = c0357jo.d;
        if (c0357jo2 != null) {
            c0546r6.d = fromModel(c0357jo2);
        }
        List<C0357jo> list2 = c0357jo.e;
        int i = 0;
        if (list2 == null) {
            c0546r6.e = new C0546r6[0];
            return c0546r6;
        }
        c0546r6.e = new C0546r6[list2.size()];
        for (C0357jo c0357jo3 : list2) {
            c0546r6.e[i] = fromModel(c0357jo3);
            i++;
        }
        return c0546r6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0546r6 c0546r6 = (C0546r6) obj;
        throw new UnsupportedOperationException();
    }

    public C0331io(C0201dm c0201dm) {
        this.f1048a = c0201dm;
    }

    public final C0357jo a(C0546r6 c0546r6) {
        throw new UnsupportedOperationException();
    }
}
