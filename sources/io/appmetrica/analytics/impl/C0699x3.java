package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
public final class C0699x3 implements Hg {
    public final Hg f1278a;
    public final InterfaceC0712xg b;
    public boolean c;
    public final ArrayList d = new ArrayList();
    public final Object e = new Object();

    public C0699x3(Hg hg, InterfaceC0712xg interfaceC0712xg) {
        this.f1278a = hg;
        this.b = interfaceC0712xg;
    }

    @Override
    public final String a() {
        return this.f1278a.a();
    }

    public final void b() {
        synchronized (this.e) {
            if (this.c) {
                return;
            }
            this.c = true;
            if (((fp) this.b).c()) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            try {
                this.f1278a.a(new Dg() {
                    @Override
                    public final void a(Lg lg) {
                        C0699x3.a(C0699x3.this, lg);
                    }
                });
            } catch (Throwable th) {
                a(new Jg("Failed to request referrer", th));
            }
        }
    }

    @Override
    public final void a(Dg dg) {
        Lg lg;
        synchronized (this.e) {
            lg = null;
            if (((fp) this.b).c()) {
                Lg b = ((fp) this.b).b();
                if (b == null) {
                    b = new Jg("Referrer is null", null, 2, null);
                }
                lg = b;
            } else {
                this.d.add(dg);
            }
        }
        if (lg != null) {
            dg.a(lg);
        }
        b();
    }

    public static final void a(C0699x3 c0699x3, Lg lg) {
        synchronized (c0699x3.e) {
            ((fp) c0699x3.b).a(lg);
            Unit unit = Unit.INSTANCE;
        }
        c0699x3.a(lg);
    }

    public final void a(Lg lg) {
        List<Dg> list;
        synchronized (this.e) {
            list = CollectionsKt.toList(this.d);
            this.d.clear();
        }
        for (Dg dg : list) {
            dg.a(lg);
        }
    }
}
