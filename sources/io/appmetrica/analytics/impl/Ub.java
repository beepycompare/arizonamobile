package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.buffering.BatchProcessor;
import io.appmetrica.analytics.coreutils.internal.buffering.DeferredBatchExecutor;
import io.appmetrica.analytics.coreutils.internal.buffering.MapMergingBuffer;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
public final class Ub implements InterfaceC0344jb, Closeable {
    public static final Tb g = new Tb();
    public final String f793a;
    public final Q6 b;
    public final LinkedHashMap c = new LinkedHashMap();
    public final Object d = new Object();
    public volatile boolean e;
    public final DeferredBatchExecutor f;

    public Ub(String str, Q6 q6, IHandlerExecutor iHandlerExecutor) {
        this.f793a = str;
        this.b = q6;
        this.f = new DeferredBatchExecutor(iHandlerExecutor, new MapMergingBuffer(), new BatchProcessor() {
            @Override
            public final void processBatch(List list) {
                Ub.a(Ub.this, list);
            }
        }, 1000L, "[KeyValueTableDbHelper-(" + str + ")]");
        iHandlerExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                Ub.a(Ub.this);
            }
        });
    }

    public static final void a(Ub ub, List list) {
        SQLiteDatabase sQLiteDatabase;
        Map map = (Map) CollectionsKt.first((List<? extends Object>) list);
        ub.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", (String) entry.getKey());
            if (value == ub) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, (Integer) 5);
            }
            arrayList.add(contentValues);
        }
        ContentValues[] contentValuesArr = (ContentValues[]) arrayList.toArray(new ContentValues[0]);
        if (contentValuesArr == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase2 = null;
        try {
            sQLiteDatabase = ub.b.a();
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.beginTransaction();
                    Iterator it = ArrayIteratorKt.iterator(contentValuesArr);
                    while (it.hasNext()) {
                        ContentValues contentValues2 = (ContentValues) it.next();
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabase.delete(ub.f793a, "key = ?", new String[]{contentValues2.getAsString("key")});
                        } else {
                            sQLiteDatabase.insertWithOnConflict(ub.f793a, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    Oo.a(sQLiteDatabase);
                } catch (Throwable unused) {
                    sQLiteDatabase2 = sQLiteDatabase;
                    sQLiteDatabase = sQLiteDatabase2;
                    ub.b.a(sQLiteDatabase);
                }
            }
        } catch (Throwable unused2) {
        }
        ub.b.a(sQLiteDatabase);
    }

    public final float b(String str, float f) {
        Object b = b(str);
        return b instanceof Float ? ((Number) b).floatValue() : f;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r15 = this;
            java.lang.String r0 = "type"
            java.lang.String r1 = "value"
            java.lang.String r2 = "key"
            r3 = 0
            io.appmetrica.analytics.impl.Q6 r4 = r15.b     // Catch: java.lang.Throwable -> L9c
            android.database.sqlite.SQLiteDatabase r5 = r4.a()     // Catch: java.lang.Throwable -> L9c
            if (r5 == 0) goto L9d
            java.lang.String r6 = r15.f793a     // Catch: java.lang.Throwable -> L9b
            r4 = 3
            java.lang.String[] r7 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L9b
            r8 = 0
            r7[r8] = r2     // Catch: java.lang.Throwable -> L9b
            r13 = 1
            r7[r13] = r1     // Catch: java.lang.Throwable -> L9b
            r14 = 2
            r7[r14] = r0     // Catch: java.lang.Throwable -> L9b
            r11 = 0
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r6 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L9b
            if (r6 == 0) goto L9d
        L2a:
            boolean r7 = r6.moveToNext()     // Catch: java.lang.Throwable -> L93
            if (r7 == 0) goto L8d
            int r7 = r6.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L93
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.Throwable -> L93
            int r8 = r6.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L93
            java.lang.String r8 = r6.getString(r8)     // Catch: java.lang.Throwable -> L93
            int r9 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L93
            int r9 = r6.getInt(r9)     // Catch: java.lang.Throwable -> L93
            if (r7 == 0) goto L2a
            int r10 = r7.length()     // Catch: java.lang.Throwable -> L93
            if (r10 != 0) goto L51
            goto L2a
        L51:
            if (r9 == r13) goto L6d
            if (r9 == r14) goto L68
            if (r9 == r4) goto L63
            r10 = 4
            if (r9 == r10) goto L85
            r10 = 5
            if (r9 == r10) goto L5e
            goto L84
        L5e:
            java.lang.Float r8 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseFloat(r8)     // Catch: java.lang.Throwable -> L93
            goto L85
        L63:
            java.lang.Long r8 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseLong(r8)     // Catch: java.lang.Throwable -> L93
            goto L85
        L68:
            java.lang.Integer r8 = io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils.parseInt(r8)     // Catch: java.lang.Throwable -> L93
            goto L85
        L6d:
            java.lang.String r9 = "true"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)     // Catch: java.lang.Throwable -> L93
            if (r9 == 0) goto L79
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L93
            goto L85
        L79:
            java.lang.String r9 = "false"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L84
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L93
            goto L85
        L84:
            r8 = r3
        L85:
            if (r8 == 0) goto L2a
            java.util.LinkedHashMap r9 = r15.c     // Catch: java.lang.Throwable -> L93
            r9.put(r7, r8)     // Catch: java.lang.Throwable -> L93
            goto L2a
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L93
            kotlin.io.CloseableKt.closeFinally(r6, r3)     // Catch: java.lang.Throwable -> L9b
            goto L9d
        L93:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L96
        L96:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r1)     // Catch: java.lang.Throwable -> L9b
            throw r0     // Catch: java.lang.Throwable -> L9b
        L9b:
            r3 = r5
        L9c:
            r5 = r3
        L9d:
            io.appmetrica.analytics.impl.Q6 r15 = r15.b
            r15.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Ub.c():void");
    }

    @Override
    public final void close() {
        this.f.flush();
    }

    public final void d() {
        if (this.e) {
            return;
        }
        try {
            Object obj = this.d;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
            obj.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override
    public final void flushAsync() {
        this.f.flushAsync();
    }

    @Override
    public final boolean getBoolean(String str, boolean z) {
        Object b = b(str);
        return b instanceof Boolean ? ((Boolean) b).booleanValue() : z;
    }

    @Override
    public final int getInt(String str, int i) {
        Object b = b(str);
        return b instanceof Integer ? ((Number) b).intValue() : i;
    }

    @Override
    public final long getLong(String str, long j) {
        Object b = b(str);
        return b instanceof Long ? ((Number) b).longValue() : j;
    }

    @Override
    public final String getString(String str, String str2) {
        Object b = b(str);
        return b instanceof String ? (String) b : str2;
    }

    @Override
    public final InterfaceC0344jb remove(String str) {
        synchronized (this.d) {
            d();
            this.c.remove(str);
        }
        DeferredBatchExecutor.submit$default(this.f, MapsKt.mapOf(TuplesKt.to(str, this)), false, 2, null);
        return this;
    }

    @Override
    public final Set<String> b() {
        HashSet hashSet;
        synchronized (this.d) {
            hashSet = new HashSet(this.c.keySet());
        }
        return hashSet;
    }

    public final Object b(String str) {
        Object obj;
        synchronized (this.d) {
            d();
            obj = this.c.get(str);
        }
        return obj;
    }

    public static final void a(Ub ub) {
        synchronized (ub.d) {
            ub.c();
            ub.e = true;
            Object obj = ub.d;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
            obj.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override
    public final void a() {
        this.f.flush();
    }

    @Override
    public final InterfaceC0344jb a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, long j) {
        a(str, Long.valueOf(j));
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, int i) {
        a(str, Integer.valueOf(i));
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, boolean z) {
        a(str, Boolean.valueOf(z));
        return this;
    }

    @Override
    public final InterfaceC0344jb a(String str, float f) {
        a(str, Float.valueOf(f));
        return this;
    }

    @Override
    public final boolean a(String str) {
        boolean containsKey;
        synchronized (this.d) {
            d();
            containsKey = this.c.containsKey(str);
        }
        return containsKey;
    }

    public final void a(String str, Object obj) {
        synchronized (this.d) {
            d();
            this.c.put(str, obj);
            Unit unit = Unit.INSTANCE;
        }
        DeferredBatchExecutor.submit$default(this.f, MapsKt.mapOf(TuplesKt.to(str, obj)), false, 2, null);
    }
}
