package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.text.StringsKt;
public final class J6 implements InterfaceC0195dg {
    public static final I6 b = new I6();
    public final InterfaceC0195dg f611a;

    public J6() {
        this(null, 1, null);
    }

    @Override
    public final String a() {
        return this.f611a.a();
    }

    public final boolean b() {
        try {
            String a2 = this.f611a.a();
            if (a2 != null && a2.length() > 0) {
                if (!StringsKt.contains$default((CharSequence) a2, (CharSequence) StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, (Object) null)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public J6(InterfaceC0195dg interfaceC0195dg) {
        this.f611a = interfaceC0195dg;
    }

    public final boolean a(String str) {
        try {
            String a2 = this.f611a.a();
            if (a2 != null && a2.length() > 0) {
                if (StringsKt.endsWith$default(a2, StringUtils.PROCESS_POSTFIX_DELIMITER + str, false, 2, (Object) null)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public J6(io.appmetrica.analytics.impl.InterfaceC0195dg r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
        /*
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto Ld
            io.appmetrica.analytics.impl.I6 r1 = io.appmetrica.analytics.impl.J6.b
            r1.getClass()
            io.appmetrica.analytics.impl.dg r1 = io.appmetrica.analytics.impl.I6.a()
        Ld:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.J6.<init>(io.appmetrica.analytics.impl.dg, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
