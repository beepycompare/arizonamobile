package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0262g6;
import io.appmetrica.analytics.impl.C0320ic;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.impl.Sb;
public final class CounterAttribute {
    private final L6 f1415a;

    CounterAttribute(String str, Sb sb, C0320ic c0320ic) {
        this.f1415a = new L6(str, sb, c0320ic);
    }

    public UserProfileUpdate<? extends Ho> withDelta(double d) {
        return new UserProfileUpdate<>(new C0262g6(this.f1415a.c, d));
    }
}
