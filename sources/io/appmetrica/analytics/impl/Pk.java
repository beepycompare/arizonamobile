package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import org.json.JSONObject;
public final class Pk extends AbstractC0372kd {
    public final Zo f724a;

    public Pk() {
        this(Na.k().D().b());
    }

    @Override
    public final void a(int i) {
        Zo zo = this.f724a;
        synchronized (zo) {
            JSONObject a2 = zo.f880a.a();
            if (a2.optInt("last_migration_api_level", -1) != i) {
                zo.f880a.a(a2.put("last_migration_api_level", i));
            }
            bp bpVar = zo.f880a;
            bp.a(bpVar.f918a);
            bp.a(bpVar.b);
        }
    }

    @Override
    public final int b() {
        int optInt;
        Zo zo = this.f724a;
        synchronized (zo) {
            optInt = zo.f880a.a().optInt("last_migration_api_level", -1);
        }
        return optInt;
    }

    @Override
    public final SparseArray<InterfaceC0346jd> c() {
        SparseArray<InterfaceC0346jd> sparseArray = new SparseArray<>(1);
        sparseArray.put(112, new Qk(this.f724a));
        sparseArray.put(115, new Rk());
        sparseArray.put(116, new Uk());
        return sparseArray;
    }

    public Pk(Zo zo) {
        this.f724a = zo;
    }
}
