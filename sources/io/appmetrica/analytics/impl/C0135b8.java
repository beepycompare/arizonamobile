package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;
public final class C0135b8 {
    public final Map f911a;
    public final String b;
    public final String c;

    public C0135b8(String str, HashMap hashMap, String str2) {
        this.b = str;
        this.f911a = hashMap;
        this.c = str2;
    }

    public final String toString() {
        return "DeferredDeeplinkState{mParameters=" + this.f911a + ", mDeeplink='" + this.b + "', mUnparsedReferrer='" + this.c + "'}";
    }
}
