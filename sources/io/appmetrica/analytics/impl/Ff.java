package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
public final class Ff implements ProtobufConverter {
    public final Rf f550a;
    public final Af b;

    public Ff() {
        this(new Rf(), new Af());
    }

    @Override
    public final Nf fromModel(Df df) {
        Nf nf = new Nf();
        nf.f689a = this.f550a.fromModel(df.f517a);
        nf.b = new Mf[df.b.size()];
        int i = 0;
        for (Cf cf : df.b) {
            nf.b[i] = this.b.fromModel(cf);
            i++;
        }
        return nf;
    }

    public Ff(Rf rf, Af af) {
        this.f550a = rf;
        this.b = af;
    }

    @Override
    public final Df toModel(Nf nf) {
        Qf model;
        ArrayList arrayList = new ArrayList(nf.b.length);
        for (Mf mf : nf.b) {
            arrayList.add(this.b.toModel(mf));
        }
        Lf lf = nf.f689a;
        Rf rf = this.f550a;
        if (lf == null) {
            model = rf.toModel(new Lf());
        } else {
            model = rf.toModel(lf);
        }
        return new Df(model, arrayList);
    }
}
