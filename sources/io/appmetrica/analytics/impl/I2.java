package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class I2 implements ProtobufConverter {
    @Override
    public final C0310i2 fromModel(K2 k2) {
        C0310i2 c0310i2 = new C0310i2();
        J2 j2 = k2.f630a;
        if (j2 != null) {
            int ordinal = j2.ordinal();
            if (ordinal == 0) {
                c0310i2.f1033a = 6;
            } else if (ordinal == 1) {
                c0310i2.f1033a = 1;
            } else if (ordinal == 2) {
                c0310i2.f1033a = 2;
            } else if (ordinal == 3) {
                c0310i2.f1033a = 3;
            } else if (ordinal == 4) {
                c0310i2.f1033a = 4;
            } else if (ordinal != 5) {
                c0310i2.f1033a = 0;
            } else {
                c0310i2.f1033a = 5;
            }
        }
        Boolean bool = k2.b;
        if (bool != null) {
            if (bool.booleanValue()) {
                c0310i2.b = 1;
                return c0310i2;
            }
            c0310i2.b = 0;
        }
        return c0310i2;
    }

    @Override
    public final K2 toModel(C0310i2 c0310i2) {
        J2 j2;
        Boolean bool = null;
        switch (c0310i2.f1033a) {
            case 1:
                j2 = J2.ACTIVE;
                break;
            case 2:
                j2 = J2.WORKING_SET;
                break;
            case 3:
                j2 = J2.FREQUENT;
                break;
            case 4:
                j2 = J2.RARE;
                break;
            case 5:
                j2 = J2.RESTRICTED;
                break;
            case 6:
                j2 = J2.EXEMPTED;
                break;
            default:
                j2 = null;
                break;
        }
        int i = c0310i2.b;
        if (i == 0) {
            bool = Boolean.FALSE;
        } else if (i == 1) {
            bool = Boolean.TRUE;
        }
        return new K2(j2, bool);
    }
}
