package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
public final class Ga implements InterfaceC0708xc {
    @Override
    public final C0601t9 a(C0755z7 c0755z7) {
        C0601t9 c0601t9 = null;
        if ((c0755z7 != null ? c0755z7.b : null) != null && c0755z7.c != null) {
            c0601t9 = new C0601t9();
            c0601t9.b = c0755z7.b.doubleValue();
            c0601t9.f1216a = c0755z7.c.doubleValue();
            Integer num = c0755z7.d;
            if (num != null) {
                c0601t9.g = num.intValue();
            }
            Integer num2 = c0755z7.e;
            if (num2 != null) {
                c0601t9.e = num2.intValue();
            }
            Integer num3 = c0755z7.f;
            if (num3 != null) {
                c0601t9.d = num3.intValue();
            }
            Integer num4 = c0755z7.g;
            if (num4 != null) {
                c0601t9.f = num4.intValue();
            }
            Long l = c0755z7.h;
            if (l != null) {
                c0601t9.c = TimeUnit.MILLISECONDS.toSeconds(l.longValue());
            }
            String str = c0755z7.i;
            if (str != null) {
                if (Intrinsics.areEqual(str, "gps")) {
                    c0601t9.h = 1;
                } else if (Intrinsics.areEqual(str, "network")) {
                    c0601t9.h = 2;
                }
            }
            String str2 = c0755z7.j;
            if (str2 != null) {
                c0601t9.i = str2;
            }
        }
        return c0601t9;
    }
}
