package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import java.util.HashMap;
public final class C0459nm extends HashMap {
    public C0459nm() {
        put(EnumC0407lm.UNKNOWN, StartupParamsCallback.Reason.UNKNOWN);
        put(EnumC0407lm.NETWORK, StartupParamsCallback.Reason.NETWORK);
        put(EnumC0407lm.PARSE, StartupParamsCallback.Reason.INVALID_RESPONSE);
    }
}
