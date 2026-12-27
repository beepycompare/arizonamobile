package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;
public final class C0376kh {
    public final Context f1070a;
    public final Fl b;
    public final D6 c;
    public final Pb d = new Pb();
    public final G4 e = new G4(new Bm(), new F4(), null);
    public final Consumer f;

    public C0376kh(Context context, final InterfaceC0598t6 interfaceC0598t6, final Db db, Fl fl, D6 d6) {
        this.f1070a = context;
        this.b = fl;
        this.c = d6;
        this.f = new Consumer() {
            @Override
            public final void consume(Object obj) {
                C0376kh.a(Db.this, this, interfaceC0598t6, (Lb) obj);
            }
        };
    }

    public static final void a(Db db, C0376kh c0376kh, InterfaceC0598t6 interfaceC0598t6, Lb lb) {
        String str = lb.h;
        C0260g4 c0260g4 = new C0260g4(str, lb.e, lb.f, lb.g, lb.i);
        String str2 = lb.b;
        byte[] bArr = lb.f648a;
        int i = lb.c;
        HashMap hashMap = lb.d;
        String str3 = lb.j;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str);
        long a2 = ((C0602ta) c0376kh.c).a(lb);
        Set set = Q9.f732a;
        C0183d4 c0183d4 = new C0183d4(bArr, str2, db.f515a, orCreatePublicLogger);
        c0183d4.b(a2);
        c0183d4.q = hashMap;
        c0183d4.g = i;
        c0183d4.c = str3;
        ((C0324ih) interfaceC0598t6).a(c0260g4, c0183d4, c0376kh.e);
    }
}
