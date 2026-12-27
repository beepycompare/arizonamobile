package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
public final class C0544r4 {
    public final Object f1180a;
    public final C0597t5 b;
    public final HashMap c;
    public final Sa d;
    public final Context e;
    public final C0752z4 f;

    public C0544r4(Context context, C0597t5 c0597t5) {
        this(context, c0597t5, new C0752z4());
    }

    public final InterfaceC0674w4 a(C0260g4 c0260g4, G4 g4) {
        InterfaceC0674w4 interfaceC0674w4;
        synchronized (this.f1180a) {
            interfaceC0674w4 = (InterfaceC0674w4) this.c.get(c0260g4);
            if (interfaceC0674w4 == null) {
                this.f.getClass();
                interfaceC0674w4 = C0752z4.a(c0260g4).a(this.e, this.b, c0260g4, g4);
                this.c.put(c0260g4, interfaceC0674w4);
                this.d.a(new C0519q4(c0260g4.b, c0260g4.c, c0260g4.d), c0260g4);
            }
        }
        return interfaceC0674w4;
    }

    public C0544r4(Context context, C0597t5 c0597t5, C0752z4 c0752z4) {
        this.f1180a = new Object();
        this.c = new HashMap();
        this.d = new Sa();
        this.e = context.getApplicationContext();
        this.b = c0597t5;
        this.f = c0752z4;
    }

    public final void a(String str, Integer num, String str2) {
        synchronized (this.f1180a) {
            Sa sa = this.d;
            Collection<C0260g4> collection = (Collection) sa.f767a.remove(new C0519q4(str, num, str2));
            if (!Oo.a(collection)) {
                collection.size();
                ArrayList arrayList = new ArrayList(collection.size());
                for (C0260g4 c0260g4 : collection) {
                    arrayList.add((InterfaceC0674w4) this.c.remove(c0260g4));
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0674w4) it.next()).a();
                }
            }
        }
    }
}
