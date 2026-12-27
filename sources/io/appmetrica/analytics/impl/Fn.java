package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueConstants;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class Fn extends Lambda implements Function0 {
    public final Gn f556a;

    public Fn(Gn gn) {
        super(0);
        this.f556a = gn;
    }

    @Override
    public final Object invoke() {
        HashMap hashMap = new HashMap();
        Gn gn = this.f556a;
        String a2 = gn.f571a.a();
        if (a2 != null) {
            String str = (String) hashMap.put(AdRevenueConstants.NATIVE_SUPPORTED_SOURCES_KEY, a2);
        }
        String a3 = gn.b.a();
        if (a3 != null) {
            hashMap.put(AdRevenueConstants.PLUGIN_SUPPORTED_SOURCES_KEY, a3);
        }
        return hashMap;
    }
}
