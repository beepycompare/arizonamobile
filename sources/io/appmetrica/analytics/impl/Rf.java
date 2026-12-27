package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;
public final class Rf implements ProtobufConverter {
    public final Pf f751a = new Pf();

    @Override
    public final Lf fromModel(Qf qf) {
        Lf lf = new Lf();
        if (!StringUtils.isNullOrEmpty(qf.f737a)) {
            lf.f651a = qf.f737a;
        }
        lf.b = qf.b.toString();
        lf.c = qf.c;
        lf.d = qf.d;
        lf.e = this.f751a.fromModel(qf.e).intValue();
        return lf;
    }

    @Override
    public final Qf toModel(Lf lf) {
        JSONObject jSONObject;
        String str = lf.f651a;
        String str2 = lf.b;
        if (!StringUtils.isNullOrEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
            return new Qf(str, jSONObject, lf.c, lf.d, this.f751a.toModel(Integer.valueOf(lf.e)));
        }
        jSONObject = new JSONObject();
        return new Qf(str, jSONObject, lf.c, lf.d, this.f751a.toModel(Integer.valueOf(lf.e)));
    }
}
