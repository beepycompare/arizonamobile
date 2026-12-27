package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
public final class C0596t4 {
    public final C0547r7 f1213a;
    public Ub b;
    public Vb c;
    public Bc d;

    public C0596t4(File file) {
        this.f1213a = new C0547r7(file);
    }

    public final synchronized InterfaceC0344jb a(Context context) {
        Vb vb;
        vb = this.c;
        if (vb == null) {
            vb = new Vb(c(context));
            this.c = vb;
        }
        return vb;
    }

    public final synchronized InterfaceC0344jb b(Context context) {
        return c(context);
    }

    public final InterfaceC0344jb c(Context context) {
        Bc bc;
        Ub ub = this.b;
        if (ub == null) {
            synchronized (this) {
                bc = this.d;
                if (bc == null) {
                    C0547r7 c0547r7 = this.f1213a;
                    String a2 = new C0522q7(c0547r7.f1183a, c0547r7.b, true).a(context, new C0208e4());
                    C0186d7 c0186d7 = M5.c;
                    c0186d7.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put("preferences", J5.f610a);
                    In in = c0186d7.c;
                    C0444n7 c0444n7 = c0186d7.f944a;
                    C0340j7 c0340j7 = c0444n7.c;
                    C0366k7 c0366k7 = c0444n7.d;
                    Sa sa = new Sa(false);
                    sa.a(112, new C0234f4());
                    Ln ln = new Ln("service database", hashMap);
                    in.getClass();
                    bc = new Bc(context, a2, new C0628ua(a2), new Jn(c0340j7, c0366k7, sa, ln));
                    this.d = bc;
                }
            }
            Ub ub2 = new Ub("preferences", bc, C0570s4.l().c.b());
            this.b = ub2;
            return ub2;
        }
        return ub;
    }
}
