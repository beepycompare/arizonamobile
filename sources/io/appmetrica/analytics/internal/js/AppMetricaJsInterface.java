package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0645v1;
public class AppMetricaJsInterface {
    private final C0645v1 f1336a;

    public AppMetricaJsInterface(C0645v1 c0645v1) {
        this.f1336a = c0645v1;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.f1336a.d(str, str2);
    }
}
