package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0320ic;
import io.appmetrica.analytics.impl.Cl;
import io.appmetrica.analytics.impl.D4;
import io.appmetrica.analytics.impl.He;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.J4;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.impl.Sb;
import io.appmetrica.analytics.impl.Vi;
public final class NumberAttribute {
    private final L6 f1421a;

    NumberAttribute(String str, Sb sb, C0320ic c0320ic) {
        this.f1421a = new L6(str, sb, c0320ic);
    }

    public UserProfileUpdate<? extends Ho> withValue(double d) {
        return new UserProfileUpdate<>(new He(this.f1421a.c, d, new Sb(), new J4(new C0320ic(new D4(100)))));
    }

    public UserProfileUpdate<? extends Ho> withValueIfUndefined(double d) {
        return new UserProfileUpdate<>(new He(this.f1421a.c, d, new Sb(), new Cl(new C0320ic(new D4(100)))));
    }

    public UserProfileUpdate<? extends Ho> withValueReset() {
        return new UserProfileUpdate<>(new Vi(1, this.f1421a.c, new Sb(), new C0320ic(new D4(100))));
    }
}
