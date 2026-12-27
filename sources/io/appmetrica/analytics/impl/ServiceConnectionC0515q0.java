package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.appmetrica.analytics.internal.IAppMetricaService;
public final class ServiceConnectionC0515q0 implements ServiceConnection {
    public final C0540r0 f1162a;

    public ServiceConnectionC0515q0(C0540r0 c0540r0) {
        this.f1162a = c0540r0;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f1162a) {
            this.f1162a.d = IAppMetricaService.Stub.asInterface(iBinder);
            this.f1162a.e.countDown();
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f1162a) {
            this.f1162a.d = null;
        }
    }
}
