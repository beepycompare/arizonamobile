package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.BiFunction;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
public final class C0280go {
    public final InterfaceC0254fo f1007a;
    public final BiFunction b;
    public final InterfaceC0195dg c;

    public C0280go() {
        this(new Cdo(), new Ia(), C0570s4.l().n());
    }

    public final ArrayList a(Thread thread, Thread thread2) {
        Map map;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new C0228eo());
        try {
            map = this.f1007a.c();
        } catch (SecurityException unused) {
            map = null;
        }
        if (map != null) {
            treeMap.putAll(map);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add((Zn) this.b.apply(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }

    public C0280go(InterfaceC0254fo interfaceC0254fo, Ia ia, J6 j6) {
        this.f1007a = interfaceC0254fo;
        this.b = ia;
        this.c = j6;
    }
}
