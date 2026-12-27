package io.appmetrica.analytics.impl;

import java.util.Set;
public final class C0763zf extends Yd implements ep {
    public static final C0737yf d = new C0737yf("LOCATION_TRACKING_ENABLED", null);
    public static final C0737yf e = new C0737yf("PREF_KEY_OFFSET", null);
    public static final C0737yf f = new C0737yf("UNCHECKED_TIME", null);
    public static final C0737yf g = new C0737yf("STATISTICS_RESTRICTED_IN_MAIN", null);
    public static final C0737yf h = new C0737yf("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);
    public static final C0737yf i = new C0737yf("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);
    public static final C0737yf j = new C0737yf("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);
    public static final C0737yf k = new C0737yf("LAST_REPORT_SEND_ATTEMPT_TIME", null);
    public static final C0737yf l = new C0737yf("LAST_LOCATION_SEND_ATTEMPT_TIME", null);
    public static final C0737yf m = new C0737yf("LAST_STARTUP_SEND_ATTEMPT_TIME", null);
    public static final C0737yf n = new C0737yf("SATELLITE_PRELOAD_INFO_CHECKED", null);
    public static final C0737yf o = new C0737yf("SATELLITE_CLIDS_CHECKED", null);
    public static final C0737yf p = new C0737yf("VITAL_DATA", null);
    public static final C0737yf q = new C0737yf("LAST_KOTLIN_VERSION_SEND_TIME", null);
    public static final C0737yf r = new C0737yf("ADV_IDENTIFIERS_TRACKING_ENABLED", null);

    public C0763zf(InterfaceC0344jb interfaceC0344jb) {
        super(interfaceC0344jb);
    }

    public final long a(int i2) {
        return this.f1286a.getLong(e.b, i2);
    }

    public final C0763zf b(long j2) {
        return (C0763zf) d(e.b, j2);
    }

    public final void c(boolean z) {
        d(g.b, z).flushAsync();
    }

    public final C0763zf d(boolean z) {
        return (C0763zf) d(f.b, z);
    }

    public final boolean e() {
        return this.f1286a.getBoolean(d.b, false);
    }

    public final void f(boolean z) {
        d(d.b, z).flushAsync();
    }

    @Override
    public final void flushAsync() {
        this.f1286a.flushAsync();
    }

    public final void g() {
        d(o.b, true).flushAsync();
    }

    public final void h() {
        d(n.b, true).flushAsync();
    }

    public final boolean i() {
        return this.f1286a.getBoolean(n.b, false);
    }

    public final boolean j() {
        return this.f1286a.getBoolean(o.b, false);
    }

    public final C0763zf a(long j2) {
        return (C0763zf) d(q.b, j2);
    }

    public final boolean b(boolean z) {
        return this.f1286a.getBoolean(f.b, z);
    }

    @Override
    public final Set<String> c() {
        return this.f1286a.b();
    }

    public final Boolean d() {
        C0737yf c0737yf = g;
        if (this.f1286a.a(c0737yf.b)) {
            return Boolean.valueOf(this.f1286a.getBoolean(c0737yf.b, true));
        }
        return null;
    }

    public final void e(boolean z) {
        d(r.b, z).flushAsync();
    }

    public final long f() {
        return this.f1286a.getLong(q.b, 0L);
    }

    @Override
    public final String g(String str) {
        return new C0737yf(str, null).b;
    }

    @Override
    public final void a(String str) {
        d(p.b, str).flushAsync();
    }

    @Override
    public final String b() {
        return this.f1286a.getString(p.b, null);
    }

    @Override
    public final void a() {
        super.a();
    }

    public final C0763zf b(EnumC0632ue enumC0632ue, int i2) {
        C0737yf c0737yf;
        int ordinal = enumC0632ue.ordinal();
        if (ordinal == 0) {
            c0737yf = h;
        } else if (ordinal != 1) {
            c0737yf = ordinal != 2 ? null : j;
        } else {
            c0737yf = i;
        }
        return c0737yf != null ? (C0763zf) d(c0737yf.b, i2) : this;
    }

    public final boolean a(boolean z) {
        return this.f1286a.getBoolean(r.b, z);
    }

    public final int a(EnumC0632ue enumC0632ue, int i2) {
        C0737yf c0737yf;
        int ordinal = enumC0632ue.ordinal();
        if (ordinal == 0) {
            c0737yf = h;
        } else if (ordinal != 1) {
            c0737yf = ordinal != 2 ? null : j;
        } else {
            c0737yf = i;
        }
        if (c0737yf == null) {
            return i2;
        }
        return this.f1286a.getInt(c0737yf.b, i2);
    }

    public final C0763zf b(EnumC0632ue enumC0632ue, long j2) {
        C0737yf c0737yf;
        int ordinal = enumC0632ue.ordinal();
        if (ordinal == 0) {
            c0737yf = k;
        } else if (ordinal != 1) {
            c0737yf = ordinal != 2 ? null : m;
        } else {
            c0737yf = l;
        }
        return c0737yf != null ? (C0763zf) d(c0737yf.b, j2) : this;
    }

    public final long a(EnumC0632ue enumC0632ue, long j2) {
        C0737yf c0737yf;
        int ordinal = enumC0632ue.ordinal();
        if (ordinal == 0) {
            c0737yf = k;
        } else if (ordinal != 1) {
            c0737yf = ordinal != 2 ? null : m;
        } else {
            c0737yf = l;
        }
        if (c0737yf == null) {
            return j2;
        }
        return this.f1286a.getLong(c0737yf.b, j2);
    }
}
