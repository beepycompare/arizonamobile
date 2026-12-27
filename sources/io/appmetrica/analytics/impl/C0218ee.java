package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
public final class C0218ee implements ProtobufConverter {
    public static final C0193de f967a = new C0193de();
    public static final Map b = MapsKt.mapOf(TuplesKt.to(NativeCrashSource.UNKNOWN, 0), TuplesKt.to(NativeCrashSource.CRASHPAD, 3));

    @Override
    public final C0391l6 fromModel(C0373ke c0373ke) {
        C0391l6 c0391l6 = new C0391l6();
        c0391l6.f = 1;
        C0365k6 c0365k6 = new C0365k6();
        c0365k6.f1067a = c0373ke.f1068a;
        C0469o6 c0469o6 = new C0469o6();
        Integer num = (Integer) b.get(c0373ke.b.f1018a);
        if (num != null) {
            c0469o6.f1130a = num.intValue();
        }
        String str = c0373ke.b.b;
        if (str == null) {
            str = "";
        }
        c0469o6.b = str;
        c0365k6.b = c0469o6;
        c0391l6.g = c0365k6;
        return c0391l6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0391l6 c0391l6 = (C0391l6) obj;
        throw new UnsupportedOperationException();
    }

    public final C0373ke a(C0391l6 c0391l6) {
        throw new UnsupportedOperationException();
    }
}
