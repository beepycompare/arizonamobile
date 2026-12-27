package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;
public final class C0657vd implements ModuleEventServiceHandlerReporter {
    public final String f1252a;
    public final boolean b;
    public final E9 c;
    public final C0236f6 d;

    public C0657vd(String str, boolean z, E9 e9, C0236f6 c0236f6) {
        this.f1252a = str;
        this.b = z;
        this.c = e9;
        this.d = c0236f6;
    }

    @Override
    public final String getApiKey() {
        return this.f1252a;
    }

    @Override
    public final boolean isMain() {
        return this.b;
    }

    @Override
    public final void report(CounterReportApi counterReportApi) {
        C0236f6 d = C0236f6.d(this.d);
        d.d = counterReportApi.getType();
        d.e = counterReportApi.getCustomType();
        d.setName(counterReportApi.getName());
        String value = counterReportApi.getValue();
        if (value != null) {
            d.setValue(value);
        }
        byte[] valueBytes = counterReportApi.getValueBytes();
        if (valueBytes != null) {
            d.setValueBytes(valueBytes);
        }
        d.g = counterReportApi.getBytesTruncated();
        E9 e9 = this.c;
        e9.a(d, C0665vl.a(e9.c.b(d), d.i));
    }
}
