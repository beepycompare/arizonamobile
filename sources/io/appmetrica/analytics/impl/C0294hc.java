package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
public final class C0294hc {
    public final C0130b3 f1019a;
    public final C0594t2 b;
    public final ArrayList c;

    public C0294hc(C0130b3 c0130b3, C0594t2 c0594t2) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.f1019a = c0130b3;
        arrayList.add(c0130b3);
        this.b = c0594t2;
        arrayList.add(c0594t2);
    }

    public final synchronized void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Nk) it.next()).onCreate();
        }
    }

    public final synchronized void a(Ma ma) {
        this.c.add(ma);
    }
}
