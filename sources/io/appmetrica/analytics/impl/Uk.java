package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class Uk implements InterfaceC0346jd {
    public static final boolean a(SQLiteDatabase sQLiteDatabase) {
        return true;
    }

    public static void b(Context context) {
        C0496p7 c0496p7;
        Tk tk = new Tk();
        Sk sk = new Sk();
        Jn jn = new Jn(sk, sk, new Sa(false), new Kn() {
            @Override
            public final boolean a(SQLiteDatabase sQLiteDatabase) {
                return Uk.a(sQLiteDatabase);
            }
        });
        C0122al B = Na.I.B();
        synchronized (B) {
            C0547r7 c0547r7 = B.f895a;
            c0496p7 = new C0496p7(context, new C0522q7(c0547r7.f1183a, c0547r7.b, false).a(context, tk), jn, PublicLogger.getAnonymousInstance());
        }
        byte[] bArr = new C0233f3(new Vl(c0496p7), "binary_data").get("auto_inapp_collecting_info_data");
        if (bArr != null) {
            Na.I.B().c(context).insert("auto_inapp_collecting_info_data", bArr);
        }
    }

    @Override
    public final void a(Context context) {
        AbstractC0615tn abstractC0615tn = (AbstractC0615tn) C0563rn.a(Lm.class);
        ProtobufStateStorage<Object> a2 = abstractC0615tn.a(context, abstractC0615tn.b(context));
        Lm lm = (Lm) a2.read();
        Km a3 = lm.a(lm.m);
        a3.o = 0L;
        a2.save(new Lm(a3));
        b(context);
    }
}
