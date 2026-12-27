package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
public final class C0324ih implements InterfaceC0598t6 {
    public final Context f1038a;
    public final C0544r4 b;
    public final IHandlerExecutor c = Na.k().w().f();

    public C0324ih(Context context, C0544r4 c0544r4) {
        this.f1038a = context;
        this.b = c0544r4;
    }

    public final void a(C0236f6 c0236f6, Bundle bundle) {
        if (c0236f6.m()) {
            return;
        }
        this.c.execute(new Fh(this.f1038a, c0236f6, bundle, this.b));
    }

    public final void a(C0260g4 c0260g4, C0236f6 c0236f6, G4 g4) {
        this.b.a(c0260g4, g4).a(c0236f6, g4);
        this.b.a(c0260g4.b, c0260g4.c, c0260g4.d);
    }
}
