package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import io.appmetrica.analytics.internal.AppMetricaService;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import java.util.HashMap;
public final class C0225el implements ServiceWakeLock {
    public final Context f975a;
    public final C0200dl b;
    public final HashMap c = new HashMap();

    public C0225el(Context context, C0200dl c0200dl) {
        this.f975a = context;
        this.b = c0200dl;
    }

    public final String a(String str) {
        return "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK." + str;
    }

    @Override
    public final synchronized boolean acquireWakeLock(String str) {
        if (this.c.get(str) == null) {
            HashMap hashMap = this.c;
            C0200dl c0200dl = this.b;
            Context context = this.f975a;
            String a2 = a(str);
            c0200dl.f955a.getClass();
            Intent intent = new Intent(context, AppMetricaService.class);
            intent.setAction(a2);
            ServiceConnectionC0174cl serviceConnectionC0174cl = new ServiceConnectionC0174cl();
            try {
                context.bindService(intent, serviceConnectionC0174cl, 1);
            } catch (Throwable unused) {
                serviceConnectionC0174cl = null;
            }
            hashMap.put(str, serviceConnectionC0174cl);
        }
        return this.c.get(str) != null;
    }

    @Override
    public final synchronized void releaseWakeLock(String str) {
        ServiceConnection serviceConnection = (ServiceConnection) this.c.get(str);
        if (serviceConnection != null) {
            C0200dl c0200dl = this.b;
            a(str);
            Context context = this.f975a;
            c0200dl.getClass();
            try {
                context.unbindService(serviceConnection);
            } catch (Throwable unused) {
            }
            ServiceConnection serviceConnection2 = (ServiceConnection) this.c.remove(str);
        }
    }
}
