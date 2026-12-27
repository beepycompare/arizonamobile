package io.appmetrica.analytics.impl;

import java.util.List;
public final class H4 extends I4 {
    public H4(Li li) {
        super(li);
    }

    public final void a(Db db, List<AbstractC0299hh> list) {
        if (!Q9.h.contains(db)) {
            list.add(this.f592a.s);
        }
        if (Q9.b.contains(db)) {
            return;
        }
        list.add(this.f592a.c);
    }
}
