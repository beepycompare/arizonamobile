package io.appmetrica.analytics.impl;

import java.util.HashMap;
public final class Ph {
    public final C0236f6 f725a;
    public final boolean b;
    public final int c;
    public final HashMap d;
    public final Zh e;

    public Ph(C0236f6 c0236f6, boolean z, int i, HashMap hashMap, Zh zh) {
        this.f725a = c0236f6;
        this.b = z;
        this.c = i;
        this.d = hashMap;
        this.e = zh;
    }

    public final String toString() {
        return "ReportToSend(report=" + this.f725a + ", serviceDataReporterType=" + this.c + ", environment=" + this.e + ", isCrashReport=" + this.b + ", trimmedFields=" + this.d + ')';
    }
}
