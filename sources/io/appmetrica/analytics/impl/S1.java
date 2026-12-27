package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import org.json.JSONObject;
public final class S1 {
    public final C0680wa f762a;
    public boolean b;

    public S1() {
        this(new C0680wa());
    }

    public final synchronized long a(Context context) {
        String a2;
        try {
            this.f762a.getClass();
            a2 = AbstractC0396lb.a(FileUtils.getFileFromAppStorage(context, "metrica_service_settings.dat"));
        } catch (Throwable unused) {
        }
        return TextUtils.isEmpty(a2) ? 0L : new JSONObject(a2).optLong("delay");
    }

    public final void b(Context context) {
        synchronized (this) {
        }
        if (this.b) {
            return;
        }
        long a2 = a(context);
        if (a2 > 0) {
            try {
                Thread.sleep(a2);
            } catch (Throwable unused) {
            }
        }
        this.b = true;
    }

    public S1(C0680wa c0680wa) {
        this.b = false;
        this.f762a = c0680wa;
    }
}
