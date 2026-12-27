package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class Di implements InterfaceC0526qb {
    public final Context f518a;
    public final C0169cg b;
    public final Qi c;
    public final Handler d;
    public final C0537qm e;
    public final Tc f;
    public final LinkedHashMap g;
    public final C0306ho h;
    public final List i;
    public Jc j;
    public B6 k;

    public Di(Context context, C0169cg c0169cg, Qi qi, Handler handler, C0537qm c0537qm) {
        this.f518a = context;
        this.b = c0169cg;
        this.c = qi;
        this.d = handler;
        this.e = c0537qm;
        this.f = new Tc(context, c0169cg, qi, c0537qm);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        this.h = new C0306ho(new Fi(linkedHashMap));
        this.i = CollectionsKt.listOf((Object[]) new String[]{"20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"});
    }

    @Override
    public final InterfaceC0526qb a() {
        return this;
    }

    public final Di b() {
        return this;
    }

    @Override
    public final synchronized Jc b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0437n0 c0437n0) {
        Jc jc;
        jc = this.j;
        if (jc != null) {
            this.f.a(appMetricaConfig, publicLogger);
        } else {
            this.h.a(appMetricaConfig.apiKey);
            this.f.a(appMetricaConfig, publicLogger);
            jc = new Jc(this.f);
            jc.i = new Qb(this.d, jc);
            C0537qm c0537qm = this.e;
            Zh zh = jc.b;
            if (c0537qm != null) {
                zh.b.setUuid(c0537qm.g());
            } else {
                zh.getClass();
            }
            jc.a(appMetricaConfig, c0437n0);
            jc.k();
            this.c.f.c = new Ci(jc);
            this.g.put(appMetricaConfig.apiKey, jc);
            this.j = jc;
        }
        return jc;
    }

    @Override
    public final synchronized Jc a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0437n0 c0437n0) {
        Jc jc;
        jc = this.j;
        if (jc != null) {
            this.f.b(appMetricaConfig, publicLogger);
            jc.a(appMetricaConfig, c0437n0);
            C0570s4.l().getClass();
            this.g.put(appMetricaConfig.apiKey, jc);
        } else {
            this.h.a(appMetricaConfig.apiKey);
            this.f.b(appMetricaConfig, publicLogger);
            jc = new Jc(this.f);
            jc.i = new Qb(this.d, jc);
            C0537qm c0537qm = this.e;
            Zh zh = jc.b;
            if (c0537qm != null) {
                zh.b.setUuid(c0537qm.g());
            } else {
                zh.getClass();
            }
            jc.a(appMetricaConfig, c0437n0);
            jc.k();
            this.c.f.c = new Ci(jc);
            this.g.put(appMetricaConfig.apiKey, jc);
            C0570s4.l().getClass();
            this.j = jc;
        }
        return jc;
    }

    @Override
    public final synchronized InterfaceC0500pb b(ReporterConfig reporterConfig) {
        Zc zc;
        InterfaceC0500pb interfaceC0500pb = (InterfaceC0500pb) this.g.get(reporterConfig.apiKey);
        zc = interfaceC0500pb;
        if (interfaceC0500pb == null) {
            if (!this.i.contains(reporterConfig.apiKey)) {
                this.e.i();
            }
            Context context = this.f518a;
            Zc zc2 = new Zc(context, this.b, reporterConfig, this.c, new C0292ha(context));
            zc2.i = new Qb(this.d, zc2);
            C0537qm c0537qm = this.e;
            Zh zh = zc2.b;
            if (c0537qm != null) {
                zh.b.setUuid(c0537qm.g());
            } else {
                zh.getClass();
            }
            zc2.k();
            this.g.put(reporterConfig.apiKey, zc2);
            zc = zc2;
        }
        return zc;
    }

    @Override
    public final synchronized void a(ReporterConfig reporterConfig) {
        if (this.g.containsKey(reporterConfig.apiKey)) {
            LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey).warning("Reporter with apiKey=%s already exists.", ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey));
        } else {
            b(reporterConfig);
            ImportantLogger.INSTANCE.info("AppMetrica", "Activate reporter with APIKey " + ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey), new Object[0]);
        }
    }

    @Override
    public final synchronized InterfaceC0603tb a(AppMetricaConfig appMetricaConfig) {
        B6 b6;
        b6 = this.k;
        if (b6 != null) {
            b6.a(appMetricaConfig);
        } else {
            B6 b62 = new B6(new C6(this.b, this.f.e, this.c, appMetricaConfig));
            this.k = b62;
            b6 = b62;
        }
        return b6;
    }
}
