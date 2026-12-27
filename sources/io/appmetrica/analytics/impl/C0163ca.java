package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import kotlin.text.Charsets;
import org.json.JSONObject;
public final class C0163ca extends AbstractC0299hh {
    public final C0189da b;

    public C0163ca(C0442n5 c0442n5, TimeProvider timeProvider) {
        super(c0442n5);
        this.b = new C0189da(c0442n5, timeProvider);
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        long optLong;
        C0189da c0189da = this.b;
        W9 w9 = c0189da.f949a.t().B;
        Long valueOf = w9 != null ? Long.valueOf(w9.f830a) : null;
        if (valueOf != null) {
            ap apVar = c0189da.f949a.t;
            synchronized (apVar) {
                optLong = apVar.f901a.a().optLong("external_attribution_window_start", -1L);
            }
            if (optLong < 0) {
                optLong = c0189da.b.currentTimeMillis();
                c0189da.f949a.t.a(optLong);
            }
            if (c0189da.b.currentTimeMillis() - optLong <= valueOf.longValue()) {
                V9 v9 = (V9) MessageNano.mergeFrom(new V9(), c0236f6.getValueBytes());
                int i = v9.f814a;
                String str = new String(v9.b, Charsets.UTF_8);
                String str2 = this.b.f949a.c.k().get(Integer.valueOf(i));
                if (str2 != null) {
                    try {
                        if (JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2))) {
                            this.f1024a.m.info("Ignoring attribution of type `" + AbstractC0240fa.a(i) + "` with value `" + str + "` since it is not new", new Object[0]);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                C0189da c0189da2 = this.b;
                Map<Integer, String> k = c0189da2.f949a.c.k();
                k.put(Integer.valueOf(i), str);
                c0189da2.f949a.c.b(k);
                this.f1024a.m.info("Handling attribution of type `" + AbstractC0240fa.a(i) + '`', new Object[0]);
                return false;
            }
        }
        this.f1024a.m.info("Ignoring attribution since out of collecting interval", new Object[0]);
        return true;
    }
}
