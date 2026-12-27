package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
public final class U5 {
    public final C0462o f790a;
    public final IReporter b;
    public Context c;
    public final T5 d;

    public U5(C0462o c0462o) {
        this(c0462o, 0);
    }

    public final synchronized void a(Context context) {
        if (this.c == null) {
            Context applicationContext = context.getApplicationContext();
            this.f790a.a(applicationContext);
            this.f790a.registerListener(this.d, ActivityEvent.RESUMED, ActivityEvent.PAUSED);
            this.c = applicationContext;
        }
    }

    public U5(C0462o c0462o, IReporter iReporter) {
        this.f790a = c0462o;
        this.b = iReporter;
        this.d = new T5(this);
    }

    public U5(C0462o c0462o, int i) {
        this(c0462o, AbstractC0749z1.a());
    }

    public final synchronized Context a() {
        return this.c;
    }
}
