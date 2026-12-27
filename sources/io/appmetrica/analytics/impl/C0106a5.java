package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
public final class C0106a5 extends DatabaseScript {
    public final Z4 f888a = new Z4();
    public final Y4 b = new Y4();

    @Override
    public final void runScript(SQLiteDatabase sQLiteDatabase) {
        this.f888a.runScript(sQLiteDatabase);
        this.b.runScript(sQLiteDatabase);
    }
}
