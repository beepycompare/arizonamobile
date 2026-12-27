package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class ip implements Consumer {
    public final String f1049a = "WebView interface setup is successful.";

    @Override
    public final void consume(Object obj) {
        ((PublicLogger) obj).info(this.f1049a, new Object[0]);
    }
}
