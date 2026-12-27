package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
public final class Im implements ProtobufConverter {
    public final Ze f606a = new Ze();
    public final Ca b = new Ca();
    public final C0356jn c = new C0356jn();
    public final C0647v3 d = new C0647v3();
    public final A2 e = new A2();
    public final O6 f = new O6();
    public final C0253fn g = new C0253fn();
    public final Pd h = new Pd();
    public final X9 i = new X9();

    @Override
    public final Ym fromModel(Lm lm) {
        Ym ym = new Ym();
        ym.s = lm.u;
        ym.t = lm.v;
        String str = lm.f658a;
        if (str != null) {
            ym.f869a = str;
        }
        List list = lm.f;
        if (list != null) {
            ym.f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = lm.g;
        if (list2 != null) {
            ym.g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = lm.b;
        if (list3 != null) {
            ym.c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = lm.h;
        if (list4 != null) {
            ym.o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = lm.i;
        if (map != null) {
            ym.h = this.f.fromModel(map);
        }
        Ye ye = lm.s;
        if (ye != null) {
            ym.v = this.f606a.fromModel(ye);
        }
        String str2 = lm.j;
        if (str2 != null) {
            ym.j = str2;
        }
        String str3 = lm.c;
        if (str3 != null) {
            ym.d = str3;
        }
        String str4 = lm.d;
        if (str4 != null) {
            ym.e = str4;
        }
        String str5 = lm.e;
        if (str5 != null) {
            ym.r = str5;
        }
        ym.i = this.b.fromModel(lm.m);
        String str6 = lm.k;
        if (str6 != null) {
            ym.k = str6;
        }
        String str7 = lm.l;
        if (str7 != null) {
            ym.l = str7;
        }
        ym.m = lm.p;
        ym.b = lm.n;
        ym.q = lm.o;
        RetryPolicyConfig retryPolicyConfig = lm.t;
        ym.w = retryPolicyConfig.maxIntervalSeconds;
        ym.x = retryPolicyConfig.exponentialMultiplier;
        String str8 = lm.q;
        if (str8 != null) {
            ym.n = str8;
        }
        C0330in c0330in = lm.r;
        if (c0330in != null) {
            this.c.getClass();
            Xm xm = new Xm();
            xm.f850a = c0330in.f1047a;
            ym.p = xm;
        }
        ym.u = lm.w;
        C0595t3 c0595t3 = lm.x;
        if (c0595t3 != null) {
            this.d.getClass();
            Qm qm = new Qm();
            qm.f744a = c0595t3.f1215a;
            ym.y = qm;
        }
        C0750z2 c0750z2 = lm.y;
        if (c0750z2 != null) {
            ym.z = this.e.fromModel(c0750z2);
        }
        ym.A = this.g.fromModel(lm.z);
        ym.B = this.h.fromModel(lm.A);
        ym.C = this.i.fromModel(lm.B);
        return ym;
    }

    @Override
    public final Lm toModel(Ym ym) {
        Km km = new Km(this.b.toModel(ym.i));
        km.f640a = ym.f869a;
        km.j = ym.j;
        km.c = ym.d;
        km.b = Arrays.asList(ym.c);
        km.g = Arrays.asList(ym.g);
        km.f = Arrays.asList(ym.f);
        km.d = ym.e;
        km.e = ym.r;
        km.h = Arrays.asList(ym.o);
        km.k = ym.k;
        km.l = ym.l;
        km.q = ym.m;
        km.o = ym.b;
        km.p = ym.q;
        km.t = ym.s;
        km.u = ym.t;
        km.r = ym.n;
        km.v = ym.u;
        km.w = new RetryPolicyConfig(ym.w, ym.x);
        km.i = this.f.toModel(ym.h);
        Vm vm = ym.v;
        if (vm != null) {
            this.f606a.getClass();
            km.n = new Ye(vm.f820a, vm.b);
        }
        Xm xm = ym.p;
        if (xm != null) {
            this.c.getClass();
            km.s = new C0330in(xm.f850a);
        }
        Qm qm = ym.y;
        if (qm != null) {
            this.d.getClass();
            km.x = new C0595t3(qm.f744a);
        }
        Pm pm = ym.z;
        if (pm != null) {
            km.y = this.e.toModel(pm);
        }
        Wm wm = ym.A;
        if (wm != null) {
            this.g.getClass();
            km.z = new C0227en(wm.f838a);
        }
        km.A = this.h.toModel(ym.B);
        Sm sm = ym.C;
        if (sm != null) {
            this.i.getClass();
            km.B = new W9(sm.f774a);
        }
        return new Lm(km);
    }
}
