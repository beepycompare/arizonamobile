package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.Map;
public final class C0536ql {
    public final String f1176a;
    public final C0406ll b;
    public final C0510pl c;
    public final IBinaryDataHelper d;

    public C0536ql(Context context, C0261g5 c0261g5) {
        c0261g5.a();
        this.f1176a = "session_extras";
        this.b = new C0406ll();
        this.c = new C0510pl();
        this.d = Na.k().B().a(context, c0261g5);
    }

    public final Map a() {
        try {
            byte[] bArr = this.d.get(this.f1176a);
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    return this.b.toModel(this.c.toState(bArr));
                }
            }
        } catch (Throwable unused) {
        }
        C0406ll c0406ll = this.b;
        this.c.getClass();
        return c0406ll.toModel(new C0458nl());
    }
}
