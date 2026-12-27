package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
public final class L4 implements InterfaceC0674w4 {
    public final Context f644a;
    public final N4 b;
    public final ResultReceiver c;

    public L4(Context context, N4 n4, G4 g4) {
        this.f644a = context;
        this.b = n4;
        this.c = g4.c;
        n4.a(this);
    }

    @Override
    public final void a(C0236f6 c0236f6, G4 g4) {
        this.b.a(g4.b);
        this.b.a(c0236f6, this);
    }

    public final N4 b() {
        return this.b;
    }

    public final Context c() {
        return this.f644a;
    }

    public final ResultReceiver d() {
        return this.c;
    }

    public final void a(C0337j4 c0337j4) {
        T6.a(this.c, c0337j4);
    }

    @Override
    public final void a() {
        this.b.b(this);
    }
}
