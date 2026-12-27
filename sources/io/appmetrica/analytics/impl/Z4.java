package io.appmetrica.analytics.impl;

import android.database.Cursor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
public final class Z4 extends DatabaseScript {
    public final String f870a = "sessions";
    public final int b = 200;
    public final String c = TtmlNode.ATTR_ID;
    public final String d = "start_time";
    public final String e = "report_request_parameters";
    public final String f = "server_time_offset";
    public final String g = ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY;
    public final String h = "obtained_before_first_sync";
    public final K7 i = new K7(null, 1, null);

    public final J7 a(Cursor cursor) {
        try {
            Long valueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.c)));
            int i = cursor.getInt(cursor.getColumnIndexOrThrow(this.g));
            Al al = Al.FOREGROUND;
            boolean z = true;
            if (i != 0) {
                al = Al.BACKGROUND;
                if (i != 1) {
                    al = null;
                }
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.e));
            Long valueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.d)));
            Long valueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f)));
            if (cursor.getInt(cursor.getColumnIndexOrThrow(this.h)) != 1) {
                z = false;
            }
            return new J7(valueOf, al, string, new I7(valueOf2, valueOf3, Boolean.valueOf(z)));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runScript(android.database.sqlite.SQLiteDatabase r12) {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r3 = r11.f870a     // Catch: java.lang.Throwable -> L5a
            int r2 = r11.b     // Catch: java.lang.Throwable -> L5a
            java.lang.String r10 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L5a
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r12
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5b
        L19:
            boolean r3 = r12.moveToNext()     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto L5e
            io.appmetrica.analytics.impl.J7 r3 = r11.a(r12)     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto L19
            java.lang.Long r4 = r3.f612a     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5c
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L19
            io.appmetrica.analytics.impl.Al r4 = r3.b     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L19
            java.lang.String r4 = r3.c     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L19
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L5c
            if (r4 != 0) goto L42
            goto L19
        L42:
            io.appmetrica.analytics.impl.I7 r4 = r3.d     // Catch: java.lang.Throwable -> L5c
            java.lang.Long r4 = r4.f594a     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5c
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L19
            io.appmetrica.analytics.impl.K7 r4 = r11.i     // Catch: java.lang.Throwable -> L5c
            android.content.ContentValues r3 = r4.fromModel(r3)     // Catch: java.lang.Throwable -> L5c
            r0.add(r3)     // Catch: java.lang.Throwable -> L5c
            goto L19
        L5a:
            r2 = r12
        L5b:
            r12 = r1
        L5c:
            if (r12 == 0) goto L61
        L5e:
            r12.close()
        L61:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r3 = "DROP TABLE IF EXISTS "
            r12.<init>(r3)
            java.lang.String r11 = r11.f870a
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r11 = r11.toString()
            r2.execSQL(r11)
            java.lang.String r11 = "CREATE TABLE IF NOT EXISTS sessions (id INTEGER,type INTEGER,report_request_parameters TEXT,session_description BLOB )"
            r2.execSQL(r11)
            java.util.Iterator r11 = r0.iterator()
        L7e:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L90
            java.lang.Object r12 = r11.next()
            android.content.ContentValues r12 = (android.content.ContentValues) r12
            java.lang.String r0 = "sessions"
            r2.insertOrThrow(r0, r1, r12)     // Catch: java.lang.Throwable -> L7e
            goto L7e
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Z4.runScript(android.database.sqlite.SQLiteDatabase):void");
    }
}
