package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.IReporter;
import java.util.HashMap;
public final class C0350jh extends AbstractC0299hh {
    public final IReporter b;

    public C0350jh(C0442n5 c0442n5, IReporter iReporter) {
        super(c0442n5);
        this.b = iReporter;
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0295hd c0295hd = (C0295hd) C0295hd.c.get(c0236f6.d);
        HashMap hashMap = new HashMap();
        hashMap.put("type", c0295hd.f1020a);
        hashMap.put("delivery_method", c0295hd.b);
        this.b.reportEvent("crash_saved", hashMap);
        return false;
    }
}
