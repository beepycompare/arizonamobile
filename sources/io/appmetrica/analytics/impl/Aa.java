package io.appmetrica.analytics.impl;
public enum Aa {
    UNKNOWN(0),
    FIRST_OCCURRENCE(1),
    NON_FIRST_OCCURENCE(2);

    public final int f463a;

    Aa(int i) {
        this.f463a = i;
    }

    public static Aa a(Integer num) {
        Aa[] values;
        if (num != null) {
            for (Aa aa : values()) {
                if (aa.f463a == num.intValue()) {
                    return aa;
                }
            }
        }
        return UNKNOWN;
    }
}
