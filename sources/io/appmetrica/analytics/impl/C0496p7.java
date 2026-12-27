package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;
public final class C0496p7 extends SQLiteOpenHelper implements Closeable {
    public final String f1148a;
    public final PublicLogger b;
    public final Jn c;

    public C0496p7(Context context, String str, Jn jn, PublicLogger publicLogger) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, M5.b);
        this.c = jn;
        this.f1148a = str;
        this.b = publicLogger;
    }

    @Override
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.b.error(th, "Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f1148a);
            C0535qk c0535qk = Oj.f710a;
            c0535qk.getClass();
            c0535qk.a(new Pj("db_read_error", th));
            return null;
        }
    }

    @Override
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.b.error(th, "Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f1148a);
            C0535qk c0535qk = Oj.f710a;
            c0535qk.getClass();
            c0535qk.a(new Pj("db_write_error", th));
            return null;
        }
    }

    @Override
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.c.f623a.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Jn jn = this.c;
        if (i > i2) {
            try {
                jn.b.runScript(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            try {
                jn.f623a.runScript(sQLiteDatabase);
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        jn.getClass();
    }

    @Override
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        Jn jn = this.c;
        jn.getClass();
        try {
            Kn kn = jn.d;
            if (kn == null || kn.a(sQLiteDatabase)) {
                return;
            }
            try {
                jn.b.runScript(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            jn.f623a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r4, int r5, int r6) {
        /*
            r3 = this;
            io.appmetrica.analytics.impl.Jn r3 = r3.c
            r3.getClass()
            r0 = 1
            if (r6 <= r5) goto L34
            int r5 = r5 + r0
        L9:
            if (r5 > r6) goto L32
            io.appmetrica.analytics.impl.Sa r1 = r3.c     // Catch: java.lang.Throwable -> L34
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L34
            java.util.HashMap r1 = r1.f767a     // Catch: java.lang.Throwable -> L34
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L34
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L2f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L34
        L1f:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L34
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r2 = (io.appmetrica.analytics.coreapi.internal.db.DatabaseScript) r2     // Catch: java.lang.Throwable -> L34
            r2.runScript(r4)     // Catch: java.lang.Throwable -> L34
            goto L1f
        L2f:
            int r5 = r5 + 1
            goto L9
        L32:
            r5 = 0
            goto L35
        L34:
            r5 = r0
        L35:
            io.appmetrica.analytics.impl.Kn r6 = r3.d
            boolean r6 = r6.a(r4)
            r6 = r6 ^ r0
            r5 = r5 | r6
            if (r5 == 0) goto L49
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r5 = r3.b
            r5.runScript(r4)     // Catch: java.lang.Throwable -> L44
        L44:
            io.appmetrica.analytics.coreapi.internal.db.DatabaseScript r3 = r3.f623a
            r3.runScript(r4)     // Catch: java.lang.Throwable -> L49
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0496p7.onUpgrade(android.database.sqlite.SQLiteDatabase, int, int):void");
    }
}
