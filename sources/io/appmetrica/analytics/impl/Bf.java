package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class Bf implements Do {
    public final boolean f481a;

    public Bf(Df df) {
        boolean z;
        List<Cf> list = df.b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Cf cf : list) {
                if (cf.c == EnumC0393l8.d) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        this.f481a = z;
    }

    @Override
    public final List<Cf> invoke(List<? extends Cf> list, Qf qf) {
        Cf cf = new Cf(qf.f737a, qf.b, qf.e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Cf cf2 : list) {
                if (cf2.c == qf.e) {
                    if (cf.c == EnumC0393l8.d && this.f481a) {
                        return CollectionsKt.plus((Collection<? extends Cf>) list, cf);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.plus((Collection<? extends Cf>) list, cf);
    }
}
