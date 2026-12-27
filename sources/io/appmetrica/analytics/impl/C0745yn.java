package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class C0745yn implements Ho {
    public final ArrayList f1309a;

    public C0745yn(String str, List<String> list, int i, InterfaceC0487oo interfaceC0487oo, Vo vo, W2 w2) {
        List take = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toSet(list)), i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
        int i2 = 0;
        for (Object obj : take) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new An(str + '_' + i2, (String) obj, interfaceC0487oo, vo, w2));
            i2 = i3;
        }
        this.f1309a = arrayList;
    }

    @Override
    public final void a(Go go) {
        Iterator it = this.f1309a.iterator();
        while (it.hasNext()) {
            ((An) it.next()).a(go);
        }
    }

    @Override
    public final void a(PublicLogger publicLogger) {
        Iterator it = this.f1309a.iterator();
        while (it.hasNext()) {
            ((An) it.next()).e = publicLogger;
        }
    }
}
