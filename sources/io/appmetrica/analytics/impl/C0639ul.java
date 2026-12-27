package io.appmetrica.analytics.impl;

import okhttp3.internal.connection.RealConnection;
public final class C0639ul {
    public final ap f1240a;

    public C0639ul(ap apVar) {
        this.f1240a = apVar;
    }

    public final long a() {
        long optLong;
        ap apVar = this.f1240a;
        synchronized (apVar) {
            optLong = apVar.f898a.a().optLong("session_id", -1L);
        }
        long j = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
        if (optLong >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
            j = 1 + optLong;
        }
        this.f1240a.b(j);
        return j;
    }
}
