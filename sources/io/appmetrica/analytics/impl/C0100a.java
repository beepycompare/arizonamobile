package io.appmetrica.analytics.impl;

import android.content.Context;
public final class C0100a {
    public final Context f881a;

    public C0100a(Context context) {
        this.f881a = context;
    }

    public final byte[] a() {
        try {
            return AbstractC0396lb.a(new StringBuilder(this.f881a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public final byte[] b() {
        try {
            return AbstractC0396lb.a(this.f881a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
