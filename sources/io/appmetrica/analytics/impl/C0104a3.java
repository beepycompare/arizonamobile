package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;
public final class C0104a3 implements BiConsumer {
    public final C0130b3 f887a;

    public C0104a3(C0130b3 c0130b3) {
        this.f887a = c0130b3;
    }

    @Override
    public final void consume(Object obj, Object obj2) {
        Context context = (Context) obj;
        Intent intent = (Intent) obj2;
        synchronized (this.f887a) {
            C0130b3 c0130b3 = this.f887a;
            c0130b3.b = intent;
            Iterator it = c0130b3.f906a.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).consume(intent);
            }
        }
    }
}
