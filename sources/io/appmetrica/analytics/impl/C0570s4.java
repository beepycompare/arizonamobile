package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import java.io.File;
import kotlin.text.StringsKt;
public final class C0570s4 {
    public static volatile C0570s4 y;
    public final J6 f1196a;
    public final V7 b;
    public final C0312i4 c;
    public final S1 d;
    public final C0462o e;
    public final Bl f;
    public final U5 g;
    public final C0410m h;
    public final Nn i;
    public Vd j;
    public final C0592t0 k;
    public volatile C0493p4 l;
    public final C0579sd m;
    public volatile C0659vf n;
    public volatile C0659vf o;
    public Cj p;
    public final B0 q;
    public final X1 r;
    public final C0758za s;
    public volatile C0179d0 t;
    public volatile C0292ha u;
    public volatile Y7 v;
    public volatile C0596t4 w;
    public volatile C0744ym x;

    public C0570s4(J6 j6, C0462o c0462o, C0312i4 c0312i4) {
        this(j6, c0462o, c0312i4, new C0410m(c0462o));
    }

    public static C0570s4 l() {
        if (y == null) {
            synchronized (C0570s4.class) {
                if (y == null) {
                    y = new C0570s4(new J6(), new C0462o(), new C0312i4());
                }
            }
        }
        return y;
    }

    public final C0462o a() {
        return this.e;
    }

    public final C0659vf b(Context context) {
        C0659vf c0659vf;
        C0659vf c0659vf2 = this.n;
        if (c0659vf2 == null) {
            synchronized (this) {
                c0659vf = this.n;
                if (c0659vf == null) {
                    C0596t4 e = e(context);
                    new C0415m4(c(context)).a(context);
                    C0659vf c0659vf3 = new C0659vf(e.a(context));
                    this.n = c0659vf3;
                    c0659vf = c0659vf3;
                }
            }
            return c0659vf;
        }
        return c0659vf2;
    }

    public final C0592t0 c() {
        return this.k;
    }

    public final C0744ym d(Context context) {
        C0744ym c0744ym;
        C0744ym c0744ym2 = this.x;
        if (c0744ym2 == null) {
            synchronized (this) {
                c0744ym = this.x;
                if (c0744ym == null) {
                    c0744ym = new C0744ym(context, b(context));
                    this.x = c0744ym;
                }
            }
            return c0744ym;
        }
        return c0744ym2;
    }

    public final S1 e() {
        return this.d;
    }

    public final X1 f() {
        return this.r;
    }

    public final C0312i4 g() {
        return this.c;
    }

    public final U5 h() {
        return this.g;
    }

    public final J6 i() {
        return this.f1196a;
    }

    public final V7 j() {
        return this.b;
    }

    public final C0758za k() {
        return this.s;
    }

    public final C0493p4 m() {
        C0493p4 c0493p4;
        C0493p4 c0493p42 = this.l;
        if (c0493p42 == null) {
            synchronized (this) {
                c0493p4 = this.l;
                if (c0493p4 == null) {
                    c0493p4 = new C0493p4();
                    this.l = c0493p4;
                }
            }
            return c0493p4;
        }
        return c0493p42;
    }

    public final J6 n() {
        return this.f1196a;
    }

    public final Bl o() {
        return this.f;
    }

    public C0570s4(J6 j6, C0462o c0462o, C0312i4 c0312i4, C0410m c0410m) {
        this(j6, new V7(), c0312i4, c0410m, new S1(), c0462o, new Bl(c0462o, c0410m), new U5(c0462o), new Nn(), new C0592t0());
    }

    public final synchronized Vd a(Context context) {
        if (this.j == null) {
            this.j = new Vd(context, new Po());
        }
        return this.j;
    }

    public final C0659vf c(Context context) {
        C0659vf c0659vf;
        C0659vf c0659vf2 = this.o;
        if (c0659vf2 == null) {
            synchronized (this) {
                c0659vf = this.o;
                if (c0659vf == null) {
                    C0659vf c0659vf3 = new C0659vf(e(context).b(context));
                    this.o = c0659vf3;
                    c0659vf = c0659vf3;
                }
            }
            return c0659vf;
        }
        return c0659vf2;
    }

    public final C0596t4 e(Context context) {
        C0596t4 c0596t4;
        File file;
        C0596t4 c0596t42 = this.w;
        if (c0596t42 == null) {
            synchronized (this) {
                c0596t4 = this.w;
                if (c0596t4 == null) {
                    String readSystemProperty = SystemPropertiesHelper.readSystemProperty("ro.yndx.metrica.db.dir");
                    String readSystemProperty2 = SystemPropertiesHelper.readSystemProperty("debug.yndx.iaa.db.dir");
                    if (StringsKt.isBlank(readSystemProperty)) {
                        readSystemProperty = readSystemProperty2;
                    }
                    if (!StringsKt.isBlank(readSystemProperty)) {
                        file = new File(readSystemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                        }
                        c0596t4 = new C0596t4(file);
                        this.w = c0596t4;
                    }
                    file = null;
                    c0596t4 = new C0596t4(file);
                    this.w = c0596t4;
                }
            }
            return c0596t4;
        }
        return c0596t42;
    }

    public C0570s4(J6 j6, V7 v7, C0312i4 c0312i4, C0410m c0410m, S1 s1, C0462o c0462o, Bl bl, U5 u5, Nn nn, C0592t0 c0592t0) {
        this.m = new C0579sd();
        this.q = new B0();
        this.r = new X1();
        this.s = new C0758za();
        new U7();
        this.v = new Y7();
        this.f1196a = j6;
        this.b = v7;
        this.c = c0312i4;
        this.h = c0410m;
        this.d = s1;
        this.e = c0462o;
        this.f = bl;
        this.g = u5;
        this.i = nn;
        this.k = c0592t0;
    }

    public final B0 d() {
        return this.q;
    }

    public final C0179d0 b() {
        C0179d0 c0179d0;
        C0179d0 c0179d02 = this.t;
        if (c0179d02 == null) {
            synchronized (this) {
                c0179d0 = this.t;
                if (c0179d0 == null) {
                    c0179d0 = new C0179d0(this.q, this.f, this.c);
                    this.t = c0179d0;
                }
            }
            return c0179d0;
        }
        return c0179d02;
    }
}
