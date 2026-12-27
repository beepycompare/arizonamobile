package io.appmetrica.analytics.impl;

import java.io.File;
import java.util.ArrayList;
public final class C0547r7 {
    public final InterfaceC0108a7 f1186a;
    public final ArrayList b;

    public C0547r7(File file) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        if (file != null) {
            this.f1186a = new Re(file, new C0211e7());
            arrayList.add(new Re(file, new Le()));
        } else {
            this.f1186a = new C0134b7(new C0211e7());
        }
        arrayList.add(new C0134b7(new Le()));
    }
}
