package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
public final class Qi {
    public final V4 f738a;
    public final C0668vo b;
    public final Si c;
    public final C0540r0 d;
    public InterfaceC0562rm e;
    public final Ak f;

    public Qi(C0540r0 c0540r0, C0668vo c0668vo, V4 v4, Ak ak) {
        this(c0540r0, c0668vo, v4, ak, new Si(c0540r0, ak));
    }

    public final void a(Ph ph) {
        Zh zh = ph.e;
        InterfaceC0562rm interfaceC0562rm = this.e;
        if (interfaceC0562rm != null) {
            zh.b.setUuid(((C0537qm) interfaceC0562rm).g());
        } else {
            zh.getClass();
        }
        this.c.a(ph);
    }

    public final void b(String str) {
        C0169cg c0169cg = this.f738a.f854a;
        synchronized (c0169cg) {
            c0169cg.f932a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
        }
    }

    public Qi(C0540r0 c0540r0, C0668vo c0668vo, V4 v4, Ak ak, Si si) {
        this.d = c0540r0;
        this.f738a = v4;
        this.b = c0668vo;
        this.f = ak;
        this.c = si;
    }

    public final void a(C0537qm c0537qm) {
        this.e = c0537qm;
        this.f738a.b.setUuid(c0537qm.g());
    }

    public final void a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (Oo.a(bool)) {
            this.f738a.b.setLocationTracking(bool.booleanValue());
        }
        if (Oo.a(bool2)) {
            this.f738a.b.setDataSendingEnabled(bool2.booleanValue());
        }
        if (Oo.a(bool3)) {
            this.f738a.b.setAdvIdentifiersTracking(bool3.booleanValue(), bool4.booleanValue());
        }
        C0236f6 a2 = C0236f6.a();
        V4 v4 = this.f738a;
        a(a(a2, v4), v4, 1, (Map) null);
    }

    public final void a(C0236f6 c0236f6, Zh zh, int i, Map map) {
        String str;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        this.d.b();
        if (!Oo.a(map)) {
            c0236f6.setValue(Ib.b(map));
            a(c0236f6, zh);
        }
        C0169cg c0169cg = new C0169cg(zh.f854a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str = zh.f;
        }
        a(new Ph(c0236f6, false, i, null, new Zh(c0169cg, counterConfiguration, w8, str)));
    }

    public static C0236f6 a(C0236f6 c0236f6, Zh zh) {
        if (Q9.f732a.contains(Integer.valueOf(c0236f6.d))) {
            c0236f6.c = zh.d();
        }
        return c0236f6;
    }

    public final void a(List list) {
        C0169cg c0169cg = this.f738a.f854a;
        synchronized (c0169cg) {
            c0169cg.f932a.put("PROCESS_CFG_CUSTOM_HOSTS", Oo.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
        }
    }

    public final void a(HashMap hashMap) {
        C0169cg c0169cg = this.f738a.f854a;
        synchronized (c0169cg) {
            c0169cg.f932a.put("PROCESS_CFG_CLIDS", Ib.b(hashMap));
        }
    }

    public final void a(String str) {
        C0169cg c0169cg = this.f738a.f854a;
        synchronized (c0169cg) {
            c0169cg.f932a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
        }
    }

    public final Ph a(C0616to c0616to, Zh zh) {
        String str;
        String str2;
        this.d.b();
        C0668vo c0668vo = this.b;
        c0668vo.getClass();
        C0357jo c0357jo = c0616to.f1225a;
        if (c0357jo == null) {
            str = "";
        } else {
            str = (String) WrapUtils.getOrDefault(c0357jo.f1060a, "");
        }
        byte[] fromModel = c0668vo.f1257a.fromModel(c0616to);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(zh.b.getApiKey());
        Set set = Q9.f732a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4(fromModel, str, 5891, orCreatePublicLogger);
        c0183d4.c = zh.d();
        HashMap hashMap = c0183d4.q;
        C0169cg c0169cg = new C0169cg(zh.f854a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(zh.b);
        W8 w8 = zh.c;
        synchronized (zh) {
            str2 = zh.f;
        }
        return new Ph(c0183d4, true, 1, hashMap, new Zh(c0169cg, counterConfiguration, w8, str2));
    }
}
