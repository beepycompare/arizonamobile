package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
public final class C0676w6 implements Consumer {
    public final Executor f1263a;
    public final C0376kh b;

    public C0676w6(Context context, InterfaceC0598t6 interfaceC0598t6, Db db, Fl fl, Executor executor, String str, D6 d6) {
        this.f1263a = executor;
        this.b = new C0376kh(context, interfaceC0598t6, db, fl, d6);
    }

    @Override
    public final void consume(File file) {
        if (file == null) {
            return;
        }
        Executor executor = this.f1263a;
        C0376kh c0376kh = this.b;
        Pb pb = c0376kh.d;
        Consumer consumer = c0376kh.f;
        Context context = c0376kh.f1070a;
        if (C0654va.c == null) {
            synchronized (Reflection.getOrCreateKotlinClass(C0654va.class)) {
                if (C0654va.c == null) {
                    C0654va.c = new C0654va(context);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        C0654va c0654va = C0654va.c;
        if (c0654va == null) {
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            c0654va = null;
        }
        executor.execute(new RunnableC0634ug(file, pb, pb, consumer, c0654va, c0376kh.b));
    }
}
