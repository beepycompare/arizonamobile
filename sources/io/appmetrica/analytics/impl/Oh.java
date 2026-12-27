package io.appmetrica.analytics.impl;
public final class Oh {
    public final C0160c7 f711a;
    public final C0665vl b;
    public final ap c;

    public Oh(C0442n5 c0442n5) {
        this.f711a = c0442n5.i();
        this.b = c0442n5.s();
        this.c = c0442n5.u();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List a(java.util.LinkedHashMap r13) {
        /*
            r12 = this;
            io.appmetrica.analytics.impl.c7 r12 = r12.f711a
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r12.f929a
            r0.lock()
            r0 = 1
            r1 = 0
            io.appmetrica.analytics.impl.p7 r2 = r12.c     // Catch: java.lang.Throwable -> L5d
            android.database.sqlite.SQLiteDatabase r3 = r2.getReadableDatabase()     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L5d
            java.lang.String r4 = "sessions"
            java.lang.String r6 = io.appmetrica.analytics.impl.C0160c7.a(r13)     // Catch: java.lang.Throwable -> L5d
            java.lang.String[] r2 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L5d
            r7 = 0
            java.lang.String r5 = java.lang.Long.toString(r7)     // Catch: java.lang.Throwable -> L5d
            r7 = 0
            r2[r7] = r5     // Catch: java.lang.Throwable -> L5d
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5d
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch: java.lang.Throwable -> L5d
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L5d
            java.util.Set r13 = r13.entrySet()     // Catch: java.lang.Throwable -> L5d
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Throwable -> L5d
        L33:
            boolean r2 = r13.hasNext()     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L49
            java.lang.Object r2 = r13.next()     // Catch: java.lang.Throwable -> L5d
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L5d
            r5.add(r2)     // Catch: java.lang.Throwable -> L5d
            goto L33
        L49:
            java.lang.String[] r13 = new java.lang.String[r7]     // Catch: java.lang.Throwable -> L5d
            java.lang.Object[] r13 = r5.toArray(r13)     // Catch: java.lang.Throwable -> L5d
            r7 = r13
            java.lang.String[] r7 = (java.lang.String[]) r7     // Catch: java.lang.Throwable -> L5d
            java.lang.String r10 = "id ASC"
            r11 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r13 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L5d
            goto L5e
        L5d:
            r13 = r1
        L5e:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r12 = r12.f929a
            r12.unlock()
            if (r13 != 0) goto L6a
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
            return r12
        L6a:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L6f:
            boolean r2 = r13.moveToNext()     // Catch: java.lang.Throwable -> L90
            if (r2 == 0) goto L8a
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L90
            r2.<init>()     // Catch: java.lang.Throwable -> L90
            io.appmetrica.analytics.coreutils.internal.db.DBUtils.cursorRowToContentValues(r13, r2)     // Catch: java.lang.Throwable -> L90
            io.appmetrica.analytics.impl.K7 r3 = new io.appmetrica.analytics.impl.K7     // Catch: java.lang.Throwable -> L90
            r3.<init>(r1, r0, r1)     // Catch: java.lang.Throwable -> L90
            io.appmetrica.analytics.impl.J7 r2 = r3.toModel(r2)     // Catch: java.lang.Throwable -> L90
            r12.add(r2)     // Catch: java.lang.Throwable -> L90
            goto L6f
        L8a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L90
            kotlin.io.CloseableKt.closeFinally(r13, r1)     // Catch: java.lang.Throwable -> L98
            goto L98
        L90:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L93
        L93:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r13, r1)     // Catch: java.lang.Throwable -> L98
            throw r0     // Catch: java.lang.Throwable -> L98
        L98:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Oh.a(java.util.LinkedHashMap):java.util.List");
    }

    public final int a() {
        int optInt;
        ap apVar = this.c;
        synchronized (apVar) {
            optInt = apVar.f901a.a().optInt("report_request_id", -1);
        }
        return optInt + 1;
    }
}
