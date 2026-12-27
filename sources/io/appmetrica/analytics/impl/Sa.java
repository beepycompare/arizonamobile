package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
public final class Sa {
    public final HashMap f767a;
    public final boolean b;

    public Sa() {
        this(false);
    }

    public final void a(Object obj, Object obj2) {
        ArrayList arrayList;
        Collection collection = (Collection) this.f767a.get(obj);
        if (collection == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(collection);
        }
        arrayList.add(obj2);
        Collection collection2 = (Collection) this.f767a.put(obj, arrayList);
    }

    public final String toString() {
        return this.f767a.toString();
    }

    public Sa(boolean z) {
        this.f767a = new HashMap();
        this.b = z;
    }
}
