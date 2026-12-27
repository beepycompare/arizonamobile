package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
public final class Qo implements InterfaceC0422mb {
    @Override
    public final String a(Context context) {
        Lm lm;
        try {
            InterfaceC0589sn a2 = C0563rn.a(Lm.class);
            if (a2 != null) {
                AbstractC0615tn abstractC0615tn = (AbstractC0615tn) a2;
                ProtobufStateStorage<Object> a3 = abstractC0615tn.a(context, abstractC0615tn.a(context));
                if (a3 == null || (lm = (Lm) a3.read()) == null) {
                    return null;
                }
                return lm.f655a;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
