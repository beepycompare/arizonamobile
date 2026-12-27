package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
public final class C0472o9 {
    public static final Map h;
    public static final C0472o9 i;
    public final Xd f1131a;
    public final Wo b;
    public final R8 c;
    public final N9 d;
    public final InterfaceC0708xc e;
    public final InterfaceC0658ve f;
    public final InterfaceC0318ia g;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Aa.FIRST_OCCURRENCE, 1);
        hashMap.put(Aa.NON_FIRST_OCCURENCE, 0);
        hashMap.put(Aa.UNKNOWN, -1);
        h = Collections.unmodifiableMap(hashMap);
        i = new C0472o9(new C0585sj(), new Bn(), new De(), new C0559rj(), new Ga(), new Ha(), new Fa());
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0472o9(io.appmetrica.analytics.impl.C0446n9 r9) {
        /*
            r8 = this;
            io.appmetrica.analytics.impl.Xd r1 = io.appmetrica.analytics.impl.C0446n9.f(r9)
            io.appmetrica.analytics.impl.Wo r2 = io.appmetrica.analytics.impl.C0446n9.g(r9)
            io.appmetrica.analytics.impl.R8 r3 = io.appmetrica.analytics.impl.C0446n9.a(r9)
            io.appmetrica.analytics.impl.N9 r4 = io.appmetrica.analytics.impl.C0446n9.b(r9)
            io.appmetrica.analytics.impl.xc r5 = io.appmetrica.analytics.impl.C0446n9.c(r9)
            io.appmetrica.analytics.impl.ve r6 = io.appmetrica.analytics.impl.C0446n9.d(r9)
            io.appmetrica.analytics.impl.ia r7 = io.appmetrica.analytics.impl.C0446n9.e(r9)
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0472o9.<init>(io.appmetrica.analytics.impl.n9):void");
    }

    public final C0731y9 a(C0291h9 c0291h9, Eh eh) {
        C0731y9 c0731y9 = new C0731y9();
        C0705x9 a2 = this.f.a(c0291h9.l, c0291h9.m);
        C0601t9 a3 = this.e.a(c0291h9.g);
        if (a2 != null) {
            c0731y9.g = a2;
        }
        if (a3 != null) {
            c0731y9.f = a3;
        }
        String a4 = this.f1131a.a(c0291h9.f1014a);
        if (a4 != null) {
            c0731y9.d = a4;
        }
        c0731y9.e = this.b.a(c0291h9, eh);
        String str = c0291h9.j;
        if (str != null) {
            c0731y9.h = str;
        }
        Integer a5 = this.d.a(c0291h9);
        if (a5 != null) {
            c0731y9.c = a5.intValue();
        }
        Long l = c0291h9.c;
        if (l != null) {
            c0731y9.f1295a = l.longValue();
        }
        Long l2 = c0291h9.d;
        if (l2 != null) {
            c0731y9.n = l2.longValue();
        }
        Long l3 = c0291h9.e;
        if (l3 != null) {
            c0731y9.o = l3.longValue();
        }
        Long l4 = c0291h9.f;
        if (l4 != null) {
            c0731y9.b = l4.longValue();
        }
        Integer num = c0291h9.k;
        if (num != null) {
            c0731y9.i = num.intValue();
        }
        c0731y9.j = this.c.a(c0291h9.o);
        C0755z7 c0755z7 = c0291h9.g;
        c0731y9.k = c0755z7 != null ? new C0702x6().a(c0755z7.f1313a) : -1;
        String str2 = c0291h9.n;
        if (str2 != null) {
            c0731y9.l = str2.getBytes();
        }
        Aa aa = c0291h9.p;
        Integer num2 = aa != null ? (Integer) h.get(aa) : null;
        if (num2 != null) {
            c0731y9.m = num2.intValue();
        }
        G9 g9 = c0291h9.q;
        if (g9 != null) {
            int ordinal = g9.ordinal();
            if (ordinal == 0) {
                c0731y9.p = 0;
            } else if (ordinal == 1) {
                c0731y9.p = 1;
            } else if (ordinal == 2) {
                c0731y9.p = 2;
            }
        }
        Boolean bool = c0291h9.r;
        if (bool != null) {
            c0731y9.q = bool.booleanValue();
        }
        Integer num3 = c0291h9.s;
        if (num3 != null) {
            c0731y9.r = num3.intValue();
        }
        c0731y9.s = ((Fa) this.g).a(c0291h9.t);
        return c0731y9;
    }

    public C0472o9(Xd xd, Wo wo, R8 r8, N9 n9, InterfaceC0708xc interfaceC0708xc, InterfaceC0658ve interfaceC0658ve, InterfaceC0318ia interfaceC0318ia) {
        this.f1131a = xd;
        this.b = wo;
        this.c = r8;
        this.d = n9;
        this.e = interfaceC0708xc;
        this.f = interfaceC0658ve;
        this.g = interfaceC0318ia;
    }

    public static C0446n9 a() {
        return new C0446n9(i);
    }
}
