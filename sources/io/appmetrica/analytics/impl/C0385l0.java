package io.appmetrica.analytics.impl;

import android.util.Pair;
public final class C0385l0 {
    public C0269gd f1079a;
    public long b;
    public boolean c;
    public final Wl d;

    public C0385l0(String str, long j, Wl wl) {
        this.b = j;
        try {
            this.f1079a = new C0269gd(str);
        } catch (Throwable unused) {
            this.f1079a = new C0269gd();
        }
        this.d = wl;
    }

    public final synchronized void a(Pair pair) {
        if (this.d.b(this.f1079a, (String) pair.first, (String) pair.second)) {
            this.c = true;
        }
    }

    public final synchronized String toString() {
        return "Map size " + this.f1079a.size() + ". Is changed " + this.c + ". Current revision " + this.b;
    }

    public final synchronized C0359k0 a() {
        if (this.c) {
            this.b++;
            this.c = false;
        }
        return new C0359k0(Ib.b(this.f1079a), this.b);
    }
}
