package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class kp implements Consumer {
    public final Throwable f1075a;
    public final String b = "WebView interface setup failed because of an exception.";

    public kp(Throwable th) {
        this.f1075a = th;
    }

    @Override
    public final void consume(Object obj) {
        ((PublicLogger) obj).error(this.f1075a, this.b, new Object[0]);
    }
}
