package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.An;
import io.appmetrica.analytics.impl.C0771zn;
import io.appmetrica.analytics.impl.Cl;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.InterfaceC0487oo;
import io.appmetrica.analytics.impl.InterfaceC0672w2;
import io.appmetrica.analytics.impl.J4;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.impl.Vi;
import io.appmetrica.analytics.impl.Vo;
public class StringAttribute {
    private final InterfaceC0487oo f1422a;
    private final L6 b;

    StringAttribute(String str, C0771zn c0771zn, Vo vo, InterfaceC0672w2 interfaceC0672w2) {
        this.b = new L6(str, vo, interfaceC0672w2);
        this.f1422a = c0771zn;
    }

    public UserProfileUpdate<? extends Ho> withValue(String str) {
        L6 l6 = this.b;
        return new UserProfileUpdate<>(new An(l6.c, str, this.f1422a, l6.f646a, new J4(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueIfUndefined(String str) {
        L6 l6 = this.b;
        return new UserProfileUpdate<>(new An(l6.c, str, this.f1422a, l6.f646a, new Cl(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueReset() {
        L6 l6 = this.b;
        return new UserProfileUpdate<>(new Vi(0, l6.c, l6.f646a, l6.b));
    }
}
