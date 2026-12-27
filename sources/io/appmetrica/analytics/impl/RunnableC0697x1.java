package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;
public final class RunnableC0697x1 implements Runnable {
    public final Context f1280a;

    public RunnableC0697x1(Context context) {
        this.f1280a = context;
    }

    @Override
    public final void run() {
        C0535qk c0535qk = Oj.f713a;
        Context context = this.f1280a;
        synchronized (c0535qk) {
            if (c0535qk.b == null) {
                c0535qk.b = Hi.f585a.a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                Iterator it = c0535qk.f1175a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0474ob) it.next()).a(c0535qk.b);
                }
                c0535qk.f1175a.clear();
            }
        }
    }
}
