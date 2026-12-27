package io.appmetrica.analytics.impl;

import android.content.Context;
public abstract class Wd {
    public static R9 f829a;

    public static final synchronized R9 a(Context context) {
        R9 r9;
        synchronized (Wd.class) {
            r9 = f829a;
            if (r9 == null) {
                r9 = new R9(context, "uuid.dat");
                f829a = r9;
            }
        }
        return r9;
    }
}
