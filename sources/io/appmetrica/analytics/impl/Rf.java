package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;
public final class Rf implements ProtobufConverter {
    public final Pf f754a = new Pf();

    @Override
    public final Lf fromModel(Qf qf) {
        Lf lf = new Lf();
        if (!StringUtils.isNullOrEmpty(qf.f740a)) {
            lf.f654a = qf.f740a;
        }
        lf.b = qf.b.toString();
        lf.c = qf.c;
        lf.d = qf.d;
        lf.e = this.f754a.fromModel(qf.e).intValue();
        return lf;
    }

    @Override
    public final Qf toModel(Lf lf) {
        JSONObject jSONObject;
        String str = lf.f654a;
        String str2 = lf.b;
        if (!StringUtils.isNullOrEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
            return new Qf(str, jSONObject, lf.c, lf.d, this.f754a.toModel(Integer.valueOf(lf.e)));
        }
        jSONObject = new JSONObject();
        return new Qf(str, jSONObject, lf.c, lf.d, this.f754a.toModel(Integer.valueOf(lf.e)));
    }
}
