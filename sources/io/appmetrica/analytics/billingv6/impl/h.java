package io.appmetrica.analytics.billingv6.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class h extends Lambda implements Function0 {
    public final Map f300a;
    public final Map b;
    public final i c;

    public h(LinkedHashMap linkedHashMap, Map map, i iVar) {
        super(0);
        this.f300a = linkedHashMap;
        this.b = map;
        this.c = iVar;
    }

    @Override
    public final Object invoke() {
        Map map = this.f300a;
        Map map2 = this.b;
        i iVar = this.c;
        m.a(map, map2, iVar.d, iVar.c.getBillingInfoManager());
        return Unit.INSTANCE;
    }
}
