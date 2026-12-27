package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
public final class Rk implements InterfaceC0346jd {
    @Override
    public final void a(Context context) {
        AbstractC0615tn abstractC0615tn = (AbstractC0615tn) C0563rn.a(Lm.class);
        ProtobufStateStorage<Object> a2 = abstractC0615tn.a(context, abstractC0615tn.b(context));
        Lm lm = (Lm) a2.read();
        Km a3 = lm.a(lm.m);
        a3.o = 0L;
        a2.save(new Lm(a3));
    }
}
