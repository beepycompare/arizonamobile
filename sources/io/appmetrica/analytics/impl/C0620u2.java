package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;
public final class C0620u2 extends AbstractC0299hh {
    public final ap b;
    public final C0768zk c;

    public C0620u2(C0442n5 c0442n5) {
        this(c0442n5, c0442n5.u(), C0768zk.c());
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0442n5 c0442n5 = this.f1021a;
        if (!this.b.c() && !this.b.d()) {
            if (((Eh) c0442n5.k.a()).e) {
                C0768zk c0768zk = this.c;
                synchronized (c0768zk) {
                    c0768zk.b.d(false);
                }
            }
            C0265g9 c0265g9 = this.f1021a.l;
            if (c0265g9.c == null) {
                c0265g9.a();
            }
            C0317i9 c0317i9 = c0265g9.c;
            c0317i9.getClass();
            c0317i9.b = new HashSet();
            c0317i9.d = 0;
            C0317i9 c0317i92 = c0265g9.c;
            c0317i92.f1034a = true;
            C0394l9 c0394l9 = c0265g9.b;
            IBinaryDataHelper iBinaryDataHelper = c0394l9.c;
            C0368k9 c0368k9 = c0394l9.b;
            c0394l9.f1081a.getClass();
            iBinaryDataHelper.insert("event_hashes", c0368k9.toByteArray((C0368k9) C0342j9.a(c0317i92)));
        }
        return false;
    }

    public C0620u2(C0442n5 c0442n5, ap apVar, C0768zk c0768zk) {
        super(c0442n5);
        this.b = apVar;
        this.c = c0768zk;
    }
}
