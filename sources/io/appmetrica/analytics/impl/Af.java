package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;
public final class Af implements ProtobufConverter {
    public final Pf f463a;

    public Af() {
        this(new Pf());
    }

    @Override
    public final Mf fromModel(Cf cf) {
        Mf mf = new Mf();
        if (!StringUtils.isNullOrEmpty(cf.f501a)) {
            mf.f668a = cf.f501a;
        }
        mf.b = cf.b.toString();
        mf.c = this.f463a.fromModel(cf.c).intValue();
        return mf;
    }

    public Af(Pf pf) {
        this.f463a = pf;
    }

    @Override
    public final Cf toModel(Mf mf) {
        JSONObject jSONObject;
        String str = mf.f668a;
        String str2 = mf.b;
        if (!StringUtils.isNullOrEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
            return new Cf(str, jSONObject, this.f463a.toModel(Integer.valueOf(mf.c)));
        }
        jSONObject = new JSONObject();
        return new Cf(str, jSONObject, this.f463a.toModel(Integer.valueOf(mf.c)));
    }
}
