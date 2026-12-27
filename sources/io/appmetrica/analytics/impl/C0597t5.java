package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;
public final class C0597t5 {
    public final HashMap f1217a = new HashMap();
    public final HashMap b = new HashMap();
    public final Context c;

    public C0597t5(Context context) {
        this.c = context.getApplicationContext();
    }

    public final InterfaceC0319ib a(C0261g5 c0261g5, G4 g4, InterfaceC0264g8 interfaceC0264g8, HashMap hashMap) {
        InterfaceC0319ib interfaceC0319ib = (InterfaceC0319ib) hashMap.get(c0261g5.toString());
        if (interfaceC0319ib == null) {
            InterfaceC0319ib a2 = interfaceC0264g8.a(this.c, c0261g5, g4);
            hashMap.put(c0261g5.toString(), a2);
            return a2;
        }
        interfaceC0319ib.a(g4);
        return interfaceC0319ib;
    }
}
