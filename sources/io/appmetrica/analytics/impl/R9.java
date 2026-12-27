package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;
public final class R9 {
    public final ReentrantLock f746a;
    public final C0628ua b;

    public R9(Context context, String str) {
        this(new ReentrantLock(), new C0628ua(context, str));
    }

    public final void a() {
        this.f746a.lock();
        this.b.a();
    }

    public final void b() {
        this.b.b();
        this.f746a.unlock();
    }

    public final void c() {
        C0628ua c0628ua = this.b;
        synchronized (c0628ua) {
            c0628ua.b();
            c0628ua.f1233a.delete();
        }
        this.f746a.unlock();
    }

    public R9(ReentrantLock reentrantLock, C0628ua c0628ua) {
        this.f746a = reentrantLock;
        this.b = c0628ua;
    }
}
