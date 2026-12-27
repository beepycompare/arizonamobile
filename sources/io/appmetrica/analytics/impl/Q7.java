package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class Q7 {
    public final InterfaceC0370kb f734a;
    public String b = "";

    public Q7(InterfaceC0370kb interfaceC0370kb) {
        this.f734a = interfaceC0370kb;
    }

    public final void a(String str, boolean z) {
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null || Intrinsics.areEqual(this.b, str)) {
                return;
            }
            this.b = str;
            this.f734a.a(str, z);
        }
    }
}
