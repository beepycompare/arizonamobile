package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;
public final class Bc implements Q6 {
    public final Context f479a;
    public final String b;
    public final Jn c;
    public final C0628ua d;
    public C0496p7 e;

    public Bc(Context context, String str, Jn jn) {
        this(context, str, new C0628ua(str), jn);
    }

    @Override
    public final synchronized SQLiteDatabase a() {
        C0496p7 c0496p7;
        try {
            this.d.a();
            c0496p7 = new C0496p7(this.f479a, this.b, this.c, PublicLogger.getAnonymousInstance());
            this.e = c0496p7;
        } catch (Throwable unused) {
            return null;
        }
        return c0496p7.getWritableDatabase();
    }

    public Bc(Context context, String str, C0628ua c0628ua, Jn jn) {
        this.f479a = context;
        this.b = str;
        this.d = c0628ua;
        this.c = jn;
    }

    @Override
    public final synchronized void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        Oo.a((Closeable) this.e);
        this.d.b();
        this.e = null;
    }
}
