package io.appmetrica.analytics.impl;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;
public abstract class AbstractServiceC0644v0 extends Service {
    public Y1 f1247a;

    @Override
    public IBinder onBind(Intent intent) {
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        return y1.a(intent);
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        y1.a(configuration);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        if (this.f1247a == null) {
            this.f1247a = new Y1(this, new C0670w0(this));
        }
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        y1.b();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        y1.c();
    }

    @Override
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        y1.b(intent);
    }

    @Override
    public int onStartCommand(Intent intent, int i, int i2) {
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        return y1.a(intent, i, i2);
    }

    @Override
    public boolean onUnbind(Intent intent) {
        Y1 y1 = this.f1247a;
        if (y1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("serviceDelegate");
            y1 = null;
        }
        return y1.c(intent);
    }
}
