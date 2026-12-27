package io.appmetrica.analytics.impl;
public enum EnumC0162c9 {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);

    public final int f927a;

    EnumC0162c9(int i) {
        this.f927a = i;
    }

    public static EnumC0162c9 a(Integer num) {
        EnumC0162c9[] values;
        if (num != null) {
            for (EnumC0162c9 enumC0162c9 : values()) {
                if (enumC0162c9.f927a == num.intValue()) {
                    return enumC0162c9;
                }
            }
        }
        return NONE;
    }
}
