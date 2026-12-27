package io.appmetrica.analytics.impl;

import android.content.Context;
public abstract class Wi {
    protected final Context f831a;
    public final String b;
    public final String c;

    public Wi(Context context, String str, String str2) {
        this.f831a = context;
        this.b = str;
        this.c = str2;
    }

    public final Object a() {
        int identifier = this.f831a.getResources().getIdentifier(this.b, this.c, this.f831a.getPackageName());
        if (identifier != 0) {
            try {
                return a(identifier);
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    public abstract Object a(int i);
}
