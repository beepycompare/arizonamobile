package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
public final class Fh implements Runnable {
    public final Context f552a;
    public final C0236f6 b;
    public final Bundle c;
    public final C0544r4 d;

    public Fh(Context context, C0236f6 c0236f6, Bundle bundle, C0544r4 c0544r4) {
        this.f552a = context;
        this.b = c0236f6;
        this.c = bundle;
        this.d = c0544r4;
    }

    @Override
    public final void run() {
        try {
            Y3 a2 = Y3.a(this.f552a, this.c);
            if (a2 == null) {
                return;
            }
            C0260g4 a3 = C0260g4.a(a2);
            Fj v = Na.I.v();
            v.a(a2.b.getAppVersion(), a2.b.getAppBuildNumber());
            v.a(a2.b.getDeviceType());
            G4 g4 = new G4(new Bm(a2), new F4(a2.b, Ib.c(a2.f854a.f932a.getAsString("PROCESS_CFG_CLIDS"))), a2.f854a.b);
            this.d.a(a3, g4).a(this.b, g4);
        } catch (Throwable th) {
            C0535qk c0535qk = Oj.f710a;
            c0535qk.getClass();
            c0535qk.a(new Pj("Exception during processing event with type: " + this.b.d + " (" + this.b.e + "): " + th.getMessage(), th));
        }
    }
}
