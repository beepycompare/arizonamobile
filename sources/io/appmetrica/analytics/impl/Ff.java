package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
public final class Ff implements ProtobufConverter {
    public final Rf f553a;
    public final Af b;

    public Ff() {
        this(new Rf(), new Af());
    }

    @Override
    public final Nf fromModel(Df df) {
        Nf nf = new Nf();
        nf.f692a = this.f553a.fromModel(df.f520a);
        nf.b = new Mf[df.b.size()];
        int i = 0;
        for (Cf cf : df.b) {
            nf.b[i] = this.b.fromModel(cf);
            i++;
        }
        return nf;
    }

    public Ff(Rf rf, Af af) {
        this.f553a = rf;
        this.b = af;
    }

    @Override
    public final Df toModel(Nf nf) {
        Qf model;
        ArrayList arrayList = new ArrayList(nf.b.length);
        for (Mf mf : nf.b) {
            arrayList.add(this.b.toModel(mf));
        }
        Lf lf = nf.f692a;
        Rf rf = this.f553a;
        if (lf == null) {
            model = rf.toModel(new Lf());
        } else {
            model = rf.toModel(lf);
        }
        return new Df(model, arrayList);
    }
}
