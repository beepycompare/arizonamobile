package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator;
public final class Z3 implements ModuleClientActivator {
    @Override
    public final void activate(Context context) {
        C0179d0 b = C0570s4.l().b();
        b.c.a().executeDelayed(new C0153c0(b, context), b.d);
    }
}
