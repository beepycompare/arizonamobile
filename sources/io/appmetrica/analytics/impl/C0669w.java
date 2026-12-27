package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
public final class C0669w implements InterfaceC0695x {
    public final Context f1261a;

    public C0669w(Context context) {
        this.f1261a = context;
    }

    public final String a() {
        C0570s4 l = C0570s4.l();
        Context context = this.f1261a;
        C0292ha c0292ha = l.u;
        if (c0292ha == null) {
            synchronized (l) {
                c0292ha = l.u;
                if (c0292ha == null) {
                    c0292ha = new C0292ha(context);
                    l.u = c0292ha;
                }
            }
        }
        Bundle applicationMetaData = c0292ha.d.getApplicationMetaData(c0292ha.f1018a);
        if (applicationMetaData != null) {
            return applicationMetaData.getString("io.appmetrica.analytics.plugin_supported_ad_revenue_sources");
        }
        return null;
    }
}
