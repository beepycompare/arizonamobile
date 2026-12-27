package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import kotlin.io.CloseableKt;
import kotlin.text.StringsKt;
public final class C0138bb implements Hg {
    public final Context f910a;
    public final String b = "huawei";

    public C0138bb(Context context) {
        this.f910a = context;
    }

    @Override
    public final String a() {
        return this.b;
    }

    public static final void a(Dg dg, C0138bb c0138bb) {
        Lg jg;
        Cursor query;
        Context context = c0138bb.f910a;
        try {
            query = context.getContentResolver().query(Uri.parse("content://com.huawei.appmarket.commondata/item/5"), null, null, new String[]{context.getPackageName()}, null);
        } catch (Throwable th) {
            jg = new Jg("Failed to get referrer from huawei content provider", th);
        }
        if (query != null) {
            if (query.moveToFirst()) {
                String string = query.getString(0);
                if (string != null && !StringsKt.isBlank(string)) {
                    jg = new Kg(new Bg(string, query.getLong(1), query.getLong(2), 3));
                    CloseableKt.closeFinally(query, null);
                    dg.a(jg);
                    return;
                }
                throw new IllegalStateException("Referrer is empty".toString());
            }
            throw new IllegalStateException("Cursor is empty".toString());
        }
        throw new IllegalStateException("Not found content provider".toString());
    }

    @Override
    public final void a(final Dg dg) {
        Mk mk = Na.I.d;
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                C0138bb.a(Dg.this, this);
            }
        };
        mk.f672a.getClass();
        new InterruptionSafeThread(runnable, "IAA-SHMSR-" + Zd.f875a.incrementAndGet()).start();
    }
}
