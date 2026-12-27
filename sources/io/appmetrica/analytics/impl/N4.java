package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
public final class N4 implements InterfaceC0267gb, InterfaceC0588sm, InterfaceC0319ib {
    public final Context f684a;
    public final C0261g5 b;
    public final C0176cn c;
    public final Th d;
    public final U4 e;
    public final Mn f;
    public ArrayList g;
    public final C0287h5 h;
    public final C0363k4 i;
    public final Fg j;
    public final Object k;

    public N4(Context context, C0355jm c0355jm, C0261g5 c0261g5, G4 g4) {
        this(context, c0355jm, c0261g5, g4, new Th(g4.b), new C0287h5(), new P4());
    }

    public static void b(G4 g4) {
        Boolean bool = g4.b.n;
        Na.I.c().b(!Boolean.FALSE.equals(bool));
    }

    @Override
    public final void a(F4 f4) {
        Th th = this.d;
        th.f786a = th.f786a.mergeFrom(f4);
    }

    @Override
    public final void c() {
    }

    public final C0363k4 d() {
        return this.i;
    }

    public final F4 e() {
        return this.d.f786a;
    }

    @Override
    public final Context getContext() {
        return this.f684a;
    }

    public N4(Context context, C0355jm c0355jm, C0261g5 c0261g5, G4 g4, Th th, C0287h5 c0287h5, P4 p4) {
        this.g = new ArrayList();
        this.k = new Object();
        Context applicationContext = context.getApplicationContext();
        this.f684a = applicationContext;
        this.b = c0261g5;
        this.d = th;
        this.h = c0287h5;
        this.e = P4.a(this);
        b(g4);
        C0176cn a2 = c0355jm.a(applicationContext, c0261g5, g4.f564a);
        this.c = a2;
        this.i = AbstractC0389l4.a(a2, Na.k().c());
        this.f = p4.a(this, a2);
        Fg u = Na.k().u();
        this.j = u;
        u.a();
        c0355jm.a(c0261g5, this);
    }

    public final synchronized void a(L4 l4) {
        this.h.f1014a.add(l4);
        T6.a(l4.c, this.i.a(AbstractC0305hn.a(this.c.e().l)));
    }

    @Override
    public final CounterConfigurationReporterType b() {
        return CounterConfigurationReporterType.COMMUTATION;
    }

    public final synchronized void b(L4 l4) {
        this.h.f1014a.remove(l4);
    }

    public final void a(C0236f6 c0236f6, L4 l4) {
        U4 u4 = this.e;
        u4.getClass();
        u4.a(c0236f6, new T4(l4));
    }

    @Override
    public final C0261g5 a() {
        return this.b;
    }

    @Override
    public final void a(EnumC0407lm enumC0407lm, Hm hm) {
        synchronized (this.k) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                C0681wb c0681wb = (C0681wb) it.next();
                T6.a(c0681wb.f1270a, enumC0407lm, this.i.a(c0681wb.c));
            }
            this.g.clear();
        }
    }

    @Override
    public final void a(Hm hm) {
        synchronized (this.k) {
            Iterator it = this.h.f1014a.iterator();
            while (it.hasNext()) {
                T6.a(((L4) it.next()).c, this.i.a(AbstractC0305hn.a(hm.l)));
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.g.iterator();
            while (it2.hasNext()) {
                C0681wb c0681wb = (C0681wb) it2.next();
                if (Em.a(hm, c0681wb.b, c0681wb.c, new C0629ub())) {
                    T6.a(c0681wb.f1270a, this.i.a(c0681wb.c));
                } else {
                    arrayList.add(c0681wb);
                }
            }
            this.g = new ArrayList(arrayList);
            if (!arrayList.isEmpty()) {
                this.f.c();
            }
        }
    }

    public final void a(C0681wb c0681wb) {
        ResultReceiver resultReceiver;
        HashMap hashMap;
        List list;
        HashMap hashMap2 = new HashMap();
        if (c0681wb != null) {
            list = c0681wb.b;
            resultReceiver = c0681wb.f1270a;
            hashMap = c0681wb.c;
        } else {
            resultReceiver = null;
            hashMap = hashMap2;
            list = null;
        }
        boolean a2 = this.c.a(list, hashMap);
        if (!a2) {
            T6.a(resultReceiver, this.i.a(hashMap));
        }
        if (!this.c.g()) {
            if (a2) {
                T6.a(resultReceiver, this.i.a(hashMap));
                return;
            }
            return;
        }
        synchronized (this.k) {
            if (a2 && c0681wb != null) {
                this.g.add(c0681wb);
            }
        }
        this.f.c();
    }

    public final void a(final ResultReceiver resultReceiver) {
        Fg fg = this.j;
        Dg dg = new Dg() {
            @Override
            public final void a(Lg lg) {
                Mg.a(resultReceiver, lg.a());
            }
        };
        fg.getClass();
        fg.f554a.a(new C0508pj(dg));
    }

    @Override
    public final void a(G4 g4) {
        this.c.a(g4.f564a);
        a(g4.b);
    }
}
