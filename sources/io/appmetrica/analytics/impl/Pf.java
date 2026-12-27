package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
public final class Pf implements Converter {
    @Override
    public final Integer fromModel(EnumC0393l8 enumC0393l8) {
        int ordinal = enumC0393l8.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return 0;
                }
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final EnumC0393l8 toModel(Integer num) {
        int intValue = num.intValue();
        if (intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3) {
                    return EnumC0393l8.c;
                }
                return EnumC0393l8.e;
            }
            return EnumC0393l8.f;
        }
        return EnumC0393l8.d;
    }
}
