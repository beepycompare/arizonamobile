package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;
public final class Ii {
    public final HashMap f601a = new HashMap();
    public final B0 b;

    public Ii(B0 b0) {
        this.b = b0;
    }

    public static Ii a() {
        return Hi.f582a;
    }

    public final Ai a(Context context, String str) {
        Ai ai;
        Ai ai2 = (Ai) this.f601a.get(str);
        if (ai2 == null) {
            synchronized (this.f601a) {
                ai = (Ai) this.f601a.get(str);
                if (ai == null) {
                    IHandlerExecutor a2 = C0570s4.l().c.a();
                    this.b.getClass();
                    if (A0.e == null) {
                        ((U9) a2).b.post(new Gi(this, context));
                    }
                    ai = new Ai(context.getApplicationContext(), str, new B0());
                    this.f601a.put(str, ai);
                    ai.c(str);
                }
            }
            return ai;
        }
        return ai2;
    }
}
