package io.appmetrica.analytics.impl;

import androidx.fragment.app.FragmentTransaction;
public final class C0690wk implements Dg {
    public final C0716xk f1276a;

    public C0690wk(C0716xk c0716xk) {
        this.f1276a = c0716xk;
    }

    @Override
    public final void a(Lg lg) {
        Bg a2 = lg.a();
        if (a2 != null && !this.f1276a.b()) {
            try {
                C0236f6 c0236f6 = new C0236f6("", "", 0);
                c0236f6.setValueBytes(a2.a());
                Db db = Db.EVENT_TYPE_UNDEFINED;
                c0236f6.d = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
                this.f1276a.f1024a.a(c0236f6);
                C0716xk.b(this.f1276a);
            } catch (Throwable unused) {
            }
        }
    }
}
