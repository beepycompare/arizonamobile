package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class C0771zn extends Z2 {
    public C0771zn(int i, String str) {
        this(i, str, PublicLogger.getAnonymousInstance());
    }

    public final int b() {
        return this.f872a;
    }

    public C0771zn(int i, String str, PublicLogger publicLogger) {
        super(i, str, publicLogger);
    }

    @Override
    public final String a(String str) {
        if (str != null) {
            int length = str.length();
            int i = this.f872a;
            if (length > i) {
                String substring = str.substring(0, i);
                this.c.warning("\"%s\" %s size exceeded limit of %d characters", this.b, str, Integer.valueOf(this.f872a));
                return substring;
            }
        }
        return str;
    }

    public final String a() {
        return this.b;
    }
}
