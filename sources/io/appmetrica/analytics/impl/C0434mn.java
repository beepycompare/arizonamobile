package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
public final class C0434mn extends AbstractC0615tn {
    @Override
    public final IBinaryDataHelper a(Context context) {
        return Na.I.B().b(context);
    }

    @Override
    public final IBinaryDataHelper b(Context context) {
        IBinaryDataHelper a2;
        C0122al B = Na.I.B();
        synchronized (B) {
            a2 = B.a(context);
        }
        return a2;
    }

    @Override
    public final ProtobufStateStorage a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArr;
        byte[] bArr2;
        C0387l2 c0387l2 = new C0387l2();
        try {
            bArr = AbstractC0396lb.a(context.getPackageName());
        } catch (Throwable unused) {
            bArr = new byte[16];
        }
        try {
            bArr2 = AbstractC0396lb.a(new StringBuilder(context.getPackageName()).reverse().toString());
        } catch (Throwable unused2) {
            bArr2 = new byte[16];
        }
        return new C0453ng("app_permissions_state", iBinaryDataHelper, new T8(c0387l2, new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bArr, bArr2)), new C0284h2(new I2()));
    }
}
