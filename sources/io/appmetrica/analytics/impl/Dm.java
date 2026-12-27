package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.Map;
public final class Dm extends C0185d6 {
    public List d;
    public List e;
    public String f;
    public String g;
    public Map h;
    public I3 i;
    public List j;
    public boolean k;
    public boolean l;
    public String m;
    public long n;
    public final Fg o;
    public final Z7 p;

    public Dm() {
        this(Na.k().u(), new Z7());
    }

    public final long a(long j) {
        if (this.n == 0) {
            this.n = j;
        }
        return this.n;
    }

    public final I3 c() {
        return this.i;
    }

    public final Map<String, String> d() {
        return this.h;
    }

    public final String e() {
        return this.m;
    }

    public final String f() {
        return this.f;
    }

    public final long g() {
        return this.n;
    }

    public final String h() {
        return this.g;
    }

    public final List<String> i() {
        return this.j;
    }

    public final Fg j() {
        return this.o;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> k() {
        /*
            r8 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.List r1 = r8.d
            boolean r1 = io.appmetrica.analytics.impl.Oo.a(r1)
            if (r1 != 0) goto L12
            java.util.List r1 = r8.d
            r0.addAll(r1)
        L12:
            java.util.List r1 = r8.e
            boolean r1 = io.appmetrica.analytics.impl.Oo.a(r1)
            if (r1 != 0) goto L1f
            java.util.List r1 = r8.e
            r0.addAll(r1)
        L1f:
            io.appmetrica.analytics.impl.Z7 r8 = r8.p
            io.appmetrica.analytics.impl.vn r8 = r8.f875a
            java.lang.Object r8 = r8.a()
            java.lang.String[] r8 = (java.lang.String[]) r8
            r1 = 0
            r2 = 0
            if (r8 == 0) goto L55
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r8.length
            r5 = r1
        L34:
            if (r5 >= r4) goto L4a
            r6 = r8[r5]
            if (r6 == 0) goto L41
            boolean r7 = kotlin.text.StringsKt.isBlank(r6)
            if (r7 != 0) goto L41
            goto L42
        L41:
            r6 = r2
        L42:
            if (r6 == 0) goto L47
            r3.add(r6)
        L47:
            int r5 = r5 + 1
            goto L34
        L4a:
            boolean r8 = r3.isEmpty()
            if (r8 != 0) goto L51
            goto L52
        L51:
            r3 = r2
        L52:
            if (r3 == 0) goto L55
            goto L73
        L55:
            java.lang.String[] r8 = io.appmetrica.analytics.BuildConfig.DEFAULT_HOSTS
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r8.length
        L5d:
            if (r1 >= r4) goto L73
            r5 = r8[r1]
            if (r5 == 0) goto L6a
            boolean r6 = kotlin.text.StringsKt.isBlank(r5)
            if (r6 != 0) goto L6a
            goto L6b
        L6a:
            r5 = r2
        L6b:
            if (r5 == 0) goto L70
            r3.add(r5)
        L70:
            int r1 = r1 + 1
            goto L5d
        L73:
            r0.addAll(r3)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Dm.k():java.util.List");
    }

    public final List<String> l() {
        return this.e;
    }

    public final List<String> m() {
        return this.d;
    }

    public final boolean n() {
        return this.k;
    }

    public final boolean o() {
        return this.l;
    }

    @Override
    public final String toString() {
        return "StartupRequestConfig{mStartupHostsFromStartup=" + this.d + ", mStartupHostsFromClient=" + this.e + ", mDistributionReferrer='" + this.f + "', mInstallReferrerSource='" + this.g + "', mClidsFromClient=" + this.h + ", mNewCustomHosts=" + this.j + ", mHasNewCustomHosts=" + this.k + ", mSuccessfulStartup=" + this.l + ", mCountryInit='" + this.m + "', mFirstStartupTime=" + this.n + "} " + super.toString();
    }

    public Dm(Fg fg, Z7 z7) {
        this.i = new I3(null, EnumC0393l8.d);
        this.n = 0L;
        this.o = fg;
        this.p = z7;
    }

    public final void a(List<String> list) {
        this.j = list;
    }

    public final void a(boolean z) {
        this.k = z;
    }

    public final void a(String str) {
        this.m = str;
    }
}
