package io.appmetrica.analytics.impl;

import android.content.Context;
public final class C0100a {
    public final Context f884a;

    public C0100a(Context context) {
        this.f884a = context;
    }

    public final byte[] a() {
        try {
            return AbstractC0396lb.a(new StringBuilder(this.f884a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public final byte[] b() {
        try {
            return AbstractC0396lb.a(this.f884a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
