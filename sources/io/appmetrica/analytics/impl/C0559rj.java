package io.appmetrica.analytics.impl;

import java.util.Map;
public final class C0559rj implements N9 {
    @Override
    public final Integer a(C0291h9 c0291h9) {
        Db db = c0291h9.h;
        if (db == null) {
            Map map = AbstractC0531qg.f1168a;
            return null;
        }
        return (Integer) AbstractC0531qg.c.get(db);
    }
}
