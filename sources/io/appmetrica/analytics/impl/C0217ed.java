package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;
public class C0217ed {
    public final Map f969a;
    public final Object b;

    public C0217ed(Object obj) {
        this(new HashMap(), obj);
    }

    public final void a(Object obj, Object obj2) {
        this.f969a.put(obj, obj2);
    }

    public C0217ed(HashMap hashMap, Object obj) {
        this.f969a = hashMap;
        this.b = obj;
    }

    public final Object a(Object obj) {
        Object obj2 = this.f969a.get(obj);
        return obj2 == null ? this.b : obj2;
    }
}
