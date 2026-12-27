package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
public abstract class AbstractC0694wo {
    public static final C0616to a(Throwable th, X x, List list, String str, Boolean bool) {
        ArrayList arrayList = null;
        C0357jo a2 = th != null ? AbstractC0383ko.a(th, 1, 0) : null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0252fm((StackTraceElement) it.next()));
            }
        }
        return new C0616to(a2, x, arrayList, null, null, null, str, bool);
    }
}
