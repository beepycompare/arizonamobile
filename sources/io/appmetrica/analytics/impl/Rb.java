package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
public final class Rb implements Runnable {
    public final WeakReference f748a;
    public final WeakReference b;

    public Rb(Handler handler, V2 v2) {
        this.f748a = new WeakReference(handler);
        this.b = new WeakReference(v2);
    }

    @Override
    public final void run() {
        Handler handler = (Handler) this.f748a.get();
        V2 v2 = (V2) this.b.get();
        if (handler == null || v2 == null) {
            return;
        }
        boolean f = v2.b.f();
        if (!f) {
            PublicLogger publicLogger = v2.c;
            Set set = Q9.f732a;
            Db db = Db.EVENT_TYPE_UNDEFINED;
            C0183d4 c0183d4 = new C0183d4("", "", 3, 0, publicLogger);
            Qi qi = v2.h;
            Zh zh = v2.b;
            qi.getClass();
            qi.a(Qi.a(c0183d4, zh), zh, 1, (Map) null);
        }
        if (f) {
            return;
        }
        Qb.a(handler, v2, this);
    }
}
