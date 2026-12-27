package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import androidx.core.view.InputDeviceCompat;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Map;
import java.util.Set;
public final class C0764zg {
    public final boolean f1323a;
    public final Qi b;
    public final C0659vf c;
    public final C0187d8 d;
    public final Gg e;
    public final Handler f;

    public C0764zg(Qi qi, C0659vf c0659vf, Handler handler) {
        this(qi, c0659vf, handler, c0659vf.s());
    }

    public final void a() {
        if (this.f1323a) {
            return;
        }
        Qi qi = this.b;
        Mg mg = new Mg(this.f, this);
        qi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver", mg);
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = Q9.f735a;
        Db db = Db.EVENT_TYPE_UNDEFINED;
        C0183d4 c0183d4 = new C0183d4("", "", (int) InputDeviceCompat.SOURCE_TOUCHSCREEN, 0, anonymousInstance);
        c0183d4.m = bundle;
        V4 v4 = qi.f741a;
        qi.a(Qi.a(c0183d4, v4), v4, 1, (Map) null);
    }

    public C0764zg(Qi qi, C0659vf c0659vf, Handler handler, boolean z) {
        this(qi, c0659vf, handler, z, new C0187d8(z), new Gg());
    }

    public C0764zg(Qi qi, C0659vf c0659vf, Handler handler, boolean z, C0187d8 c0187d8, Gg gg) {
        this.b = qi;
        this.c = c0659vf;
        this.f1323a = z;
        this.d = c0187d8;
        this.e = gg;
        this.f = handler;
    }

    public final void a(Bg bg) {
        String str = bg == null ? null : bg.f485a;
        if (this.f1323a) {
            return;
        }
        synchronized (this) {
            C0187d8 c0187d8 = this.d;
            this.e.getClass();
            c0187d8.d = Gg.a(str);
            c0187d8.a();
        }
    }

    public final synchronized void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        C0187d8 c0187d8 = this.d;
        c0187d8.c = deferredDeeplinkParametersListener;
        if (c0187d8.f948a) {
            c0187d8.a(1);
        } else {
            c0187d8.a();
        }
        this.c.u();
    }

    public final synchronized void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        C0187d8 c0187d8 = this.d;
        c0187d8.b = deferredDeeplinkListener;
        if (c0187d8.f948a) {
            c0187d8.a(1);
        } else {
            c0187d8.a();
        }
        this.c.u();
    }
}
