package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;
public final class RunnableC0697x1 implements Runnable {
    public final Context f1277a;

    public RunnableC0697x1(Context context) {
        this.f1277a = context;
    }

    @Override
    public final void run() {
        C0535qk c0535qk = Oj.f710a;
        Context context = this.f1277a;
        synchronized (c0535qk) {
            if (c0535qk.b == null) {
                c0535qk.b = Hi.f582a.a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                Iterator it = c0535qk.f1172a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0474ob) it.next()).a(c0535qk.b);
                }
                c0535qk.f1172a.clear();
            }
        }
    }
}
