package io.appmetrica.analytics.impl;

import java.util.Arrays;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
public final class X4 implements InterfaceC0470o7 {
    public final String f840a;
    public final String b;

    public X4(C0261g5 c0261g5) {
        String b;
        if (c0261g5.d()) {
            b = JvmProtoBufUtil.DEFAULT_MODULE_NAME;
        } else {
            b = c0261g5.b();
        }
        this.f840a = String.format("component_%s.db", Arrays.copyOf(new Object[]{b}, 1));
        this.b = "db_metrica_" + c0261g5;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final String b() {
        return this.f840a;
    }
}
