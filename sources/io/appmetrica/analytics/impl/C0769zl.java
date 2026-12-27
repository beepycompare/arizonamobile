package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class C0769zl {
    public static final String d = "SESSION_SLEEP_START";
    public static final String e = "SESSION_LAST_EVENT_OFFSET";
    public static final String f = "SESSION_ID";
    public static final String g = "SESSION_COUNTER_ID";
    public static final String h = "SESSION_INIT_TIME";
    public static final String i = "SESSION_CREATION_CURRENT_TIME";
    public static final String j = "SESSION_IS_ALIVE_REPORT_NEEDED";
    public static final String k = "SESSION_CRASHED";
    public final String f1325a;
    protected final C0685wf b;
    public Hb c;

    public C0769zl(C0685wf c0685wf, String str) {
        this.b = c0685wf;
        this.f1325a = str;
        Hb hb = new Hb();
        try {
            String h2 = c0685wf.h(str);
            if (!StringUtils.isNullOrEmpty(h2)) {
                hb = new Hb(h2);
            }
        } catch (Throwable unused) {
        }
        this.c = hb;
    }

    public final C0769zl a(long j2) {
        a(i, Long.valueOf(j2));
        return this;
    }

    public final C0769zl b(long j2) {
        a(h, Long.valueOf(j2));
        return this;
    }

    public final Long c() {
        return this.c.b(i);
    }

    public final Long d() {
        return this.c.b(h);
    }

    public final C0769zl e(long j2) {
        a(f, Long.valueOf(j2));
        return this;
    }

    public final Long f() {
        return this.c.b(g);
    }

    public final Long g() {
        return this.c.b(f);
    }

    public final Long h() {
        return this.c.b(d);
    }

    public final boolean i() {
        return this.c.length() > 0;
    }

    public final Boolean j() {
        return this.c.a(j);
    }

    public final Boolean k() {
        return this.c.a(k);
    }

    public final C0769zl a(boolean z) {
        a(j, Boolean.valueOf(z));
        return this;
    }

    public final C0769zl b(boolean z) {
        a(k, Boolean.valueOf(z));
        return this;
    }

    public final C0769zl c(long j2) {
        a(e, Long.valueOf(j2));
        return this;
    }

    public final C0769zl d(long j2) {
        a(g, Long.valueOf(j2));
        return this;
    }

    public final Long e() {
        return this.c.b(e);
    }

    public final C0769zl f(long j2) {
        a(d, Long.valueOf(j2));
        return this;
    }

    public final void a() {
        this.b.e(this.f1325a, this.c.toString());
    }

    public final void b() {
        this.c = new Hb();
        a();
    }

    public final void a(String str, Object obj) {
        try {
            this.c.put(str, obj);
        } catch (Throwable unused) {
        }
    }
}
