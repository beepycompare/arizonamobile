package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
public final class Vl implements Q6 {
    public final C0496p7 f816a;

    public Vl(C0496p7 c0496p7) {
        this.f816a = c0496p7;
    }

    @Override
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    @Override
    public final SQLiteDatabase a() {
        try {
            return this.f816a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }
}
