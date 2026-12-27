package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.miami.game.core.firebase.notification.NotificationStatsStore;
import io.appmetrica.analytics.coreutils.internal.db.DBUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
public final class C0160c7 {
    public final ReentrantReadWriteLock.ReadLock f926a;
    public final ReentrantReadWriteLock.WriteLock b;
    public final C0496p7 c;
    public final Context d;
    public final C0442n5 e;
    public final AtomicLong f;
    public final ArrayList g;
    public final Z6 h;
    public final C0677w7 i;
    public final C0414m3 j;

    public C0160c7(C0442n5 c0442n5, C0496p7 c0496p7, Z6 z6, C0677w7 c0677w7) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f926a = reentrantReadWriteLock.readLock();
        this.b = reentrantReadWriteLock.writeLock();
        AtomicLong atomicLong = new AtomicLong();
        this.f = atomicLong;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        this.c = c0496p7;
        this.d = c0442n5.getContext();
        this.e = c0442n5;
        this.h = z6;
        this.i = c0677w7;
        atomicLong.set(b());
        this.j = new C0414m3(new X8(c0496p7, c0442n5, atomicLong, arrayList, z6, reentrantReadWriteLock), Na.k().w().e());
    }

    public final long a() {
        this.f926a.lock();
        try {
            return this.f.get();
        } finally {
            this.f926a.unlock();
        }
    }

    public final long b() {
        long j;
        SQLiteDatabase readableDatabase;
        this.f926a.lock();
        try {
            readableDatabase = this.c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        if (readableDatabase != null) {
            j = DBUtils.queryRowsCount(readableDatabase, NotificationStatsStore.KEY_EVENTS);
            this.f926a.unlock();
            return j;
        }
        j = 0;
        this.f926a.unlock();
        return j;
    }

    public final void c() {
        Cursor cursor;
        Cursor cursor2;
        this.f926a.lock();
        Cursor cursor3 = null;
        try {
            SQLiteDatabase readableDatabase = this.c.getReadableDatabase();
            if (readableDatabase != null) {
                cursor2 = readableDatabase.query(true, "sessions", new String[]{TtmlNode.ATTR_ID}, null, null, null, null, "id ASC", null);
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("All sessions in db: ");
                    while (cursor2.moveToNext()) {
                        stringBuffer.append(cursor2.getString(0)).append(", ");
                    }
                    cursor3 = readableDatabase.query(true, NotificationStatsStore.KEY_EVENTS, new String[]{"session_id"}, null, null, null, null, "session_id ASC", null);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("All sessions in reports db: ");
                    while (cursor3.moveToNext()) {
                        stringBuffer2.append(cursor3.getString(0)).append(", ");
                    }
                } catch (Throwable unused) {
                    cursor = cursor3;
                    cursor3 = cursor2;
                    cursor2 = cursor3;
                    cursor3 = cursor;
                    this.f926a.unlock();
                    Oo.a(cursor2);
                    Oo.a(cursor3);
                }
            } else {
                cursor2 = null;
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
        this.f926a.unlock();
        Oo.a(cursor2);
        Oo.a(cursor3);
    }

    public final long a(Set set) {
        long j;
        SQLiteDatabase readableDatabase;
        String[] strArr;
        String str;
        this.f926a.lock();
        try {
            readableDatabase = this.c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        if (readableDatabase != null) {
            if (set.isEmpty()) {
                strArr = null;
                str = null;
            } else {
                StringBuilder sb = new StringBuilder("type IN (");
                strArr = new String[set.size()];
                Iterator it = set.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append("?");
                    strArr[i] = String.valueOf(num);
                    i++;
                }
                sb.append(")");
                str = sb.toString();
            }
            j = DatabaseUtils.queryNumEntries(readableDatabase, NotificationStatsStore.KEY_EVENTS, str, strArr);
            this.f926a.unlock();
            return j;
        }
        j = 0;
        this.f926a.unlock();
        return j;
    }

    public final void a(InterfaceC0420m9 interfaceC0420m9) {
        this.g.add(interfaceC0420m9);
    }

    public final void a(ContentValues contentValues) {
        if (contentValues == null) {
            return;
        }
        this.b.lock();
        try {
            SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValues);
            }
        } catch (Throwable unused) {
        }
        this.b.unlock();
    }

    public final X6 a(SQLiteDatabase sQLiteDatabase, String str, C0380kl c0380kl) {
        return this.h.a(sQLiteDatabase, str, new String[]{Long.toString(c0380kl.f1074a), Integer.toString(c0380kl.b), Long.toString(c0380kl.c)}, 1, this.e.b.b, c0380kl.d);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0691wl a(long r14, io.appmetrica.analytics.impl.Al r16) {
        /*
            r13 = this;
            java.lang.String r0 = "report_request_parameters"
            android.content.ContentValues r1 = new android.content.ContentValues
            r1.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r13.f926a
            r2.lock()
            r2 = 0
            io.appmetrica.analytics.impl.p7 r3 = r13.c     // Catch: java.lang.Throwable -> L4d
            android.database.sqlite.SQLiteDatabase r4 = r3.getReadableDatabase()     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L4d
            java.lang.String r5 = "sessions"
            r3 = 1
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L4d
            r7 = 0
            r6[r7] = r0     // Catch: java.lang.Throwable -> L4d
            r8 = r7
            java.lang.String r7 = "id = ? AND type = ?"
            r9 = 2
            java.lang.String[] r9 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L4d
            java.lang.String r10 = java.lang.String.valueOf(r14)     // Catch: java.lang.Throwable -> L4d
            r9[r8] = r10     // Catch: java.lang.Throwable -> L4d
            r8 = r16
            int r8 = r8.f467a     // Catch: java.lang.Throwable -> L4d
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L4d
            r9[r3] = r8     // Catch: java.lang.Throwable -> L4d
            java.lang.String r12 = "1"
            r8 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r3 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4d
            boolean r4 = r3.moveToNext()     // Catch: java.lang.Throwable -> L4e
            if (r4 == 0) goto L4e
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L4e
            r4.<init>()     // Catch: java.lang.Throwable -> L4e
            android.database.DatabaseUtils.cursorRowToContentValues(r3, r4)     // Catch: java.lang.Throwable -> L4e
            r1 = r4
            goto L4e
        L4d:
            r3 = r2
        L4e:
            io.appmetrica.analytics.impl.Oo.a(r3)
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r13 = r13.f926a
            r13.unlock()
            java.lang.String r13 = r1.getAsString(r0)     // Catch: java.lang.Throwable -> L6b
            boolean r0 = io.appmetrica.analytics.coreutils.internal.StringUtils.isNullOrEmpty(r13)     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L6b
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6b
            r0.<init>(r13)     // Catch: java.lang.Throwable -> L6b
            io.appmetrica.analytics.impl.wl r13 = new io.appmetrica.analytics.impl.wl     // Catch: java.lang.Throwable -> L6b
            r13.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            return r13
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0160c7.a(long, io.appmetrica.analytics.impl.Al):io.appmetrica.analytics.impl.wl");
    }

    public static String a(LinkedHashMap linkedHashMap) {
        StringBuilder sb = new StringBuilder("id >= ?");
        for (String str : linkedHashMap.keySet()) {
            sb.append(sb.length() > 0 ? " AND " : "");
            sb.append(str).append(" = ? ");
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }
}
