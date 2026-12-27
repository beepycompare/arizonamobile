package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
public final class N1 implements C1 {
    public final ICommonExecutor f681a;
    public final C1 b;
    public boolean c;

    public N1(C1 c1) {
        this(Na.k().w().b(), c1);
    }

    @Override
    public final void a(Intent intent, int i) {
        this.f681a.execute(new F1(this, intent, i));
    }

    @Override
    public final void b(Intent intent) {
        this.f681a.execute(new J1(this, intent));
    }

    @Override
    public final void c(Intent intent) {
        this.f681a.execute(new I1(this, intent));
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.f681a.execute(new D1(this, configuration));
    }

    @Override
    public final synchronized void onCreate() {
        this.c = true;
        this.f681a.execute(new E1(this));
    }

    @Override
    public final void onDestroy() {
        this.f681a.removeAll();
        synchronized (this) {
            this.c = false;
        }
        this.b.onDestroy();
    }

    @Override
    public final void pauseUserSession(Bundle bundle) {
        this.f681a.execute(new M1(this, bundle));
    }

    @Override
    public final void reportData(int i, Bundle bundle) {
        this.f681a.execute(new K1(this, i, bundle));
    }

    @Override
    public final void resumeUserSession(Bundle bundle) {
        this.f681a.execute(new L1(this, bundle));
    }

    @Override
    public final void a(Intent intent, int i, int i2) {
        this.f681a.execute(new G1(this, intent, i, i2));
    }

    public N1(IHandlerExecutor iHandlerExecutor, C1 c1) {
        this.c = false;
        this.f681a = iHandlerExecutor;
        this.b = c1;
    }

    @Override
    public final void a(Intent intent) {
        this.f681a.execute(new H1(this, intent));
    }
}
