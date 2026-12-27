package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0645v1;
public class AppMetricaInitializerJsInterface {
    private final C0645v1 f1335a;

    public AppMetricaInitializerJsInterface(C0645v1 c0645v1) {
        this.f1335a = c0645v1;
    }

    @JavascriptInterface
    public void init(String str) {
        this.f1335a.c(str);
    }
}
