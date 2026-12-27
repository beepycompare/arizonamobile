package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
public final class C0473oa {
    public final C0666vm f1132a = new C0666vm();
    public C0525qa b = new C0525qa();

    public final synchronized void a(C0525qa c0525qa) {
        this.b = c0525qa;
    }

    public final synchronized void a(List list, HashMap hashMap) {
        Boolean bool;
        String str;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((String) it.next(), "appmetrica_lib_ssl_enabled") && (bool = this.b.f1167a) != null) {
                boolean booleanValue = bool.booleanValue();
                C0525qa c0525qa = this.b;
                IdentifierStatus identifierStatus = c0525qa.b;
                String str2 = c0525qa.c;
                if (booleanValue) {
                    str = "true";
                } else if (!booleanValue) {
                    str = "false";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                hashMap.put("appmetrica_lib_ssl_enabled", this.f1132a.a(new IdentifiersResult(str, identifierStatus, str2)));
            }
        }
    }
}
