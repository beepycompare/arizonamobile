package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.TimeUnit;
public final class Pi extends Mn {
    public final Oi d;
    public final ICommonExecutor e;

    public Pi(C0442n5 c0442n5, InterfaceC0433mm interfaceC0433mm, ICommonExecutor iCommonExecutor) {
        super(c0442n5, interfaceC0433mm);
        this.d = new Oi(this);
        this.e = iCommonExecutor;
    }

    @Override
    public final void a() {
        this.e.remove(this.d);
    }

    @Override
    public final void f() {
        this.b.a();
        Eh eh = (Eh) ((C0442n5) this.f674a).k.a();
        if (eh.k.a(eh.j)) {
            String str = eh.m;
            if (TextUtils.isEmpty(str) || "-1".equals(str)) {
                return;
            }
            try {
                a(C0684we.a((C0442n5) this.f674a));
            } catch (Throwable unused) {
            }
        }
    }

    @Override
    public final void g() {
        this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(1L));
    }

    public final void h() {
        if (this.c.get()) {
            return;
        }
        this.e.remove(this.d);
        if (((Eh) ((C0442n5) this.f674a).k.a()).g > 0) {
            this.e.executeDelayed(this.d, TimeUnit.SECONDS.toMillis(((Eh) ((C0442n5) this.f674a).k.a()).g));
        }
    }
}
