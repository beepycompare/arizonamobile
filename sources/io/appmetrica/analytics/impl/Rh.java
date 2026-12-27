package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
public abstract class Rh implements Callable {
    public static final Qh d = new Qh();
    public final C0540r0 f753a;
    public final El b;
    public boolean c;

    public Rh(C0540r0 c0540r0, El el) {
        this.f753a = c0540r0;
        this.b = el;
    }

    public abstract void a(IAppMetricaService iAppMetricaService);

    public void a(Throwable th) {
    }

    public final C0540r0 b() {
        return this.f753a;
    }

    public boolean c() {
        C0540r0 c0540r0 = this.f753a;
        synchronized (c0540r0) {
            if (c0540r0.d == null) {
                c0540r0.e = new CountDownLatch(1);
                T1 t1 = c0540r0.h;
                Context context = c0540r0.f1177a;
                t1.getClass();
                Intent a2 = T1.a(context);
                try {
                    c0540r0.g.b(c0540r0.f1177a);
                    c0540r0.f1177a.bindService(a2, c0540r0.j, 1);
                } catch (Throwable unused) {
                }
            }
        }
        this.f753a.a(5000L);
        return true;
    }

    @Override
    public Object call() {
        a();
        return Unit.INSTANCE;
    }

    public final boolean d() {
        return this.c;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public void a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            int i = 0;
            do {
                C0540r0 c0540r0 = this.f753a;
                synchronized (c0540r0) {
                    iAppMetricaService = c0540r0.d;
                }
                if (iAppMetricaService != null) {
                    try {
                        a(iAppMetricaService);
                        El el = this.b;
                        if (el == null || ((Ci) el).a()) {
                            this.f753a.c();
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i++;
                if (!c()) {
                    return;
                }
                AtomicBoolean atomicBoolean = C0129b2.e;
                if (C0129b2.e.get()) {
                    return;
                }
            } while (i < 3);
        } catch (Throwable th) {
            a(th);
        }
    }
}
