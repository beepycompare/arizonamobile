package io.appmetrica.analytics.impl;

import java.util.ArrayList;
public final class S4 extends AbstractC0272gg {
    public final R4 f765a;

    public S4(N4 n4) {
        this.f765a = new R4(n4);
    }

    @Override
    public final AbstractC0524q9 a(int i) {
        ArrayList arrayList = new ArrayList();
        int ordinal = Db.a(i).ordinal();
        if (ordinal == 12) {
            arrayList.add(this.f765a.f747a);
        } else if (ordinal == 14) {
            arrayList.add(this.f765a.b);
        } else if (ordinal == 34) {
            arrayList.add(this.f765a.c);
        }
        return new C0498p9(arrayList);
    }
}
