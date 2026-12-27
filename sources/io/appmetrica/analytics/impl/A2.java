package io.appmetrica.analytics.impl;

import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
public final class A2 implements ProtobufConverter {
    @Override
    public final Pm fromModel(C0750z2 c0750z2) {
        Nm nm;
        Pm pm = new Pm();
        pm.f728a = new Om[c0750z2.f1312a.size()];
        for (int i = 0; i < c0750z2.f1312a.size(); i++) {
            Om om = new Om();
            Pair pair = (Pair) c0750z2.f1312a.get(i);
            om.f715a = (String) pair.first;
            if (pair.second != null) {
                om.b = new Nm();
                C0724y2 c0724y2 = (C0724y2) pair.second;
                if (c0724y2 == null) {
                    nm = null;
                } else {
                    Nm nm2 = new Nm();
                    nm2.f697a = c0724y2.f1292a;
                    nm = nm2;
                }
                om.b = nm;
            }
            pm.f728a[i] = om;
        }
        return pm;
    }

    @Override
    public final C0750z2 toModel(Pm pm) {
        Om[] omArr;
        ArrayList arrayList = new ArrayList();
        for (Om om : pm.f728a) {
            String str = om.f715a;
            Nm nm = om.b;
            arrayList.add(new Pair(str, nm == null ? null : new C0724y2(nm.f697a)));
        }
        return new C0750z2(arrayList);
    }
}
