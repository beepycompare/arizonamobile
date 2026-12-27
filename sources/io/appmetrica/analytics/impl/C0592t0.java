package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
public final class C0592t0 {
    public final Ao f1209a;
    public volatile Boolean b;
    public InterfaceC0190db c;
    public InterfaceC0215eb d;

    public C0592t0() {
        this(new Ao());
    }

    public final synchronized InterfaceC0190db a(Context context, C0312i4 c0312i4) {
        if (this.c == null) {
            if (a(context)) {
                this.c = new C0696x0();
            } else {
                this.c = new C0566s0(context, c0312i4);
            }
        }
        return this.c;
    }

    public C0592t0(Ao ao) {
        this.f1209a = ao;
    }

    public final boolean a(Context context) {
        Boolean bool = this.b;
        if (bool == null) {
            synchronized (this) {
                bool = this.b;
                if (bool == null) {
                    this.f1209a.getClass();
                    Boolean valueOf = Boolean.valueOf(AndroidUtils.isApiAchieved(24) && !Ao.a(context));
                    this.b = valueOf;
                    if (valueOf.booleanValue()) {
                        ImportantLogger.INSTANCE.info("AppMetrica", "User is locked. So use stubs. Events will not be sent.", new Object[0]);
                    }
                    bool = valueOf;
                }
            }
        }
        return bool.booleanValue();
    }
}
