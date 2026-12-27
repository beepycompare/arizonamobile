package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
public final class Mb {
    public final C0568s2 f669a = new C0568s2();
    public final A6 b = new A6();
    public C0177co c;
    public boolean d;
    public boolean e;

    public final synchronized void a(Context context, AppMetricaConfig appMetricaConfig, InterfaceC0551rb interfaceC0551rb) {
        if (this.e) {
            return;
        }
        CollectionsKt.addAll(this.b.f459a, new InterfaceC0293hb[]{this.f669a.a(context, appMetricaConfig, interfaceC0551rb)});
        this.e = true;
    }

    public final synchronized void b() {
        if (this.d) {
            return;
        }
        A6 a6 = this.b;
        ArrayList arrayList = C0570s4.l().i.f698a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            a6.f459a.addAll(arrayList2);
            this.d = true;
            return;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final synchronized void c() {
        if (this.c != null) {
            return;
        }
        C0129b2 c0129b2 = new C0129b2(this.b);
        this.c = new C0177co(c0129b2);
        C0151bo c0151bo = new C0151bo();
        c0151bo.f920a.add(c0129b2);
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            c0151bo.f920a.add(defaultUncaughtExceptionHandler);
        }
        Thread.setDefaultUncaughtExceptionHandler(c0151bo);
    }

    public final synchronized void a() {
        this.b.f459a.clear();
        this.d = false;
        this.e = false;
    }
}
