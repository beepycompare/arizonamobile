package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;
public final class C0355jm {
    public final Sa f1062a = new Sa();
    public final HashMap b = new HashMap();
    public Hm c = null;
    public final C0304hm d = new C0304hm(this);

    public static final C0355jm a() {
        return AbstractC0329im.f1046a;
    }

    public final C0176cn a(Context context, C0261g5 c0261g5, Bm bm) {
        C0176cn c0176cn = (C0176cn) this.b.get(c0261g5.f1000a);
        boolean z = true;
        if (c0176cn == null) {
            synchronized (this.b) {
                c0176cn = (C0176cn) this.b.get(c0261g5.f1000a);
                if (c0176cn == null) {
                    c0176cn = new C0176cn(new C0202dn(context, c0261g5.f1000a, bm, this.d));
                    c0176cn.f();
                    this.b.put(c0261g5.f1000a, c0176cn);
                    z = false;
                }
            }
        }
        if (z) {
            c0176cn.a(bm);
        }
        return c0176cn;
    }

    public final void a(C0261g5 c0261g5, InterfaceC0588sm interfaceC0588sm) {
        synchronized (this.b) {
            this.f1062a.a(c0261g5.f1000a, interfaceC0588sm);
            Hm hm = this.c;
            if (hm != null) {
                interfaceC0588sm.a(hm);
            }
        }
    }
}
