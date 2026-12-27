package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
public final class j implements b {
    public final f f409a;

    public j(f fVar) {
        this.f409a = fVar;
    }

    @Override
    public final c a(Context context) {
        c cVar;
        try {
            try {
                try {
                    m mVar = (m) ((o) this.f409a.a(context));
                    cVar = new c(IdentifierStatus.OK, new a("huawei", mVar.a(), Boolean.valueOf(mVar.b())), null, 4);
                    this = this.f409a;
                } catch (Throwable unused) {
                }
            } catch (g e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown exception during binding huawei services";
                }
                cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message);
                this = this.f409a;
                this.b(context);
                return cVar;
            } catch (Throwable th) {
                cVar = new c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, "exception while fetching hoaid: " + th.getMessage());
                this = this.f409a;
                this.b(context);
                return cVar;
            }
            this.b(context);
            return cVar;
        } catch (Throwable th2) {
            try {
                this.f409a.b(context);
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j() {
        /*
            r4 = this;
            io.appmetrica.analytics.identifiers.impl.f r0 = new io.appmetrica.analytics.identifiers.impl.f
            android.content.Intent r1 = io.appmetrica.analytics.identifiers.impl.k.a()
            io.appmetrica.analytics.identifiers.impl.i r2 = io.appmetrica.analytics.identifiers.impl.i.f408a
            java.lang.String r3 = "huawei"
            r0.<init>(r1, r2, r3)
            r4.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.identifiers.impl.j.<init>():void");
    }
}
