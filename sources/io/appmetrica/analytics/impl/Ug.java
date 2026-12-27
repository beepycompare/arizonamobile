package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;
public final class Ug implements ProtobufConverter {
    public final C0331io f801a;
    public final Y b;
    public final C0702x6 c;
    public final C0201dm d;
    public final Cif e;
    public final C0348jf f;

    public Ug() {
        this(new C0331io(), new Y(new C0125ao()), new C0702x6(), new C0201dm(), new Cif(), new C0348jf());
    }

    @Override
    public final C0443n6 fromModel(Tg tg) {
        C0443n6 c0443n6 = new C0443n6();
        c0443n6.f = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(tg.f785a, c0443n6.f));
        C0616to c0616to = tg.b;
        if (c0616to != null) {
            C0357jo c0357jo = c0616to.f1228a;
            if (c0357jo != null) {
                c0443n6.f1117a = this.f801a.fromModel(c0357jo);
            }
            X x = c0616to.b;
            if (x != null) {
                c0443n6.b = this.b.fromModel(x);
            }
            List<C0252fm> list = c0616to.c;
            if (list != null) {
                c0443n6.e = this.d.fromModel(list);
            }
            c0443n6.c = (String) WrapUtils.getOrDefault(c0616to.g, c0443n6.c);
            c0443n6.d = this.c.a(c0616to.h);
            if (!TextUtils.isEmpty(c0616to.d)) {
                c0443n6.i = this.e.fromModel(c0616to.d);
            }
            if (!TextUtils.isEmpty(c0616to.e)) {
                c0443n6.j = c0616to.e.getBytes();
            }
            if (!Oo.a(c0616to.f)) {
                c0443n6.k = this.f.fromModel(c0616to.f);
            }
        }
        return c0443n6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0443n6 c0443n6 = (C0443n6) obj;
        throw new UnsupportedOperationException();
    }

    public Ug(C0331io c0331io, Y y, C0702x6 c0702x6, C0201dm c0201dm, Cif cif, C0348jf c0348jf) {
        this.f801a = c0331io;
        this.b = y;
        this.c = c0702x6;
        this.d = c0201dm;
        this.e = cif;
        this.f = c0348jf;
    }

    public final Tg a(C0443n6 c0443n6) {
        throw new UnsupportedOperationException();
    }
}
