package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.appsetid.internal.AppSetIdListener;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
public final class C0413m2 implements AppSetIdListener {
    public final C0439n2 f1096a;

    public C0413m2(C0439n2 c0439n2) {
        this.f1096a = c0439n2;
    }

    @Override
    public final void onAppSetIdRetrieved(String str, AppSetIdScope appSetIdScope) {
        this.f1096a.c = new AppSetId(str, appSetIdScope);
        this.f1096a.d.countDown();
    }

    @Override
    public final void onFailure(Throwable th) {
        this.f1096a.d.countDown();
    }
}
