package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;
public final class C0167ce implements Consumer {
    public final C0324ih f933a;
    public final J0 b;
    public final C0399le c;

    public C0167ce(C0324ih c0324ih, J0 j0, C0399le c0399le) {
        this.f933a = c0324ih;
        this.b = j0;
        this.c = c0399le;
    }

    @Override
    public final void consume(String str) {
        C0324ih c0324ih = this.f933a;
        J0 j0 = this.b;
        String str2 = j0.f609a;
        String str3 = j0.b;
        Integer valueOf = Integer.valueOf(j0.d);
        J0 j02 = this.b;
        C0260g4 c0260g4 = new C0260g4(str2, str3, valueOf, j02.e, j02.c);
        C0399le c0399le = this.c;
        Db db = c0399le.b;
        I0 i0 = c0399le.f1086a;
        String str4 = i0.c;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(i0.f.f609a);
        long a2 = ((G6) c0399le.c).a(c0399le.f1086a);
        Set set = Q9.f735a;
        Bundle bundle = new Bundle();
        bundle.putString("payload_crash_id", str4);
        C0183d4 c0183d4 = new C0183d4("", "", db.f518a, orCreatePublicLogger);
        c0183d4.b(a2);
        if (str != null) {
            c0183d4.f(str);
        }
        c0183d4.m = bundle;
        c0183d4.c = c0399le.f1086a.f.f;
        c0324ih.a(c0260g4, c0183d4, new G4(new Bm(), new F4(), null));
    }
}
