package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.StringCompanionObject;
public final class Gd extends AbstractC0299hh {
    public final ArrayList b;

    public Gd(C0442n5 c0442n5) {
        super(c0442n5);
        String b = c0442n5.a().b();
        b = b == null ? "empty" : b;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String.format("[ModulesEventHandler-%s]", Arrays.copyOf(new Object[]{b}, 1));
        LinkedHashMap a2 = Na.k().o().a(b);
        ArrayList arrayList = new ArrayList(a2.size());
        for (Map.Entry entry : a2.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getValue(), new C0605td(c0442n5, (String) entry.getKey())));
        }
        this.b = arrayList;
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        if (this.f1021a.t.c()) {
            ArrayList arrayList = this.b;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    C0605td c0605td = (C0605td) pair.component2();
                    if (((ModuleServiceEventHandler) pair.component1()).handle(new C0683wd(c0605td.b, c0605td.f1219a, new C0657vd(c0605td.e, c0605td.d, c0605td.c, c0236f6)), c0236f6)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
