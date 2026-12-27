package io.appmetrica.analytics.impl;

import android.os.Debug;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
public final class C0178d extends Thread {
    public final AtomicBoolean f938a = new AtomicBoolean(true);
    public final C0203e b;

    public C0178d(C0203e c0203e) {
        this.b = c0203e;
    }

    @Override
    public final void run() {
        while (!isInterrupted() && this.f938a.get()) {
            this.b.e.set(false);
            C0203e c0203e = this.b;
            c0203e.c.postAtFrontOfQueue(c0203e.f);
            int i = this.b.b.get();
            while (i > 0) {
                try {
                    Thread.sleep(C0203e.g);
                    if (this.b.e.get()) {
                        break;
                    }
                    i--;
                } catch (InterruptedException unused) {
                    return;
                }
            }
            if (i == 0 && !Debug.isDebuggerConnected()) {
                Iterator it = this.b.f956a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0152c) it.next()).onAppNotResponding();
                }
            }
            while (!this.b.e.get()) {
                Thread.sleep(C0203e.g);
            }
        }
    }
}
