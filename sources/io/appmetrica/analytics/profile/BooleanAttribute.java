package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0362k3;
import io.appmetrica.analytics.impl.Cl;
import io.appmetrica.analytics.impl.Ho;
import io.appmetrica.analytics.impl.InterfaceC0672w2;
import io.appmetrica.analytics.impl.J4;
import io.appmetrica.analytics.impl.L6;
import io.appmetrica.analytics.impl.Vi;
import io.appmetrica.analytics.impl.Vo;
public class BooleanAttribute {
    private final L6 f1417a;

    BooleanAttribute(String str, Vo vo, InterfaceC0672w2 interfaceC0672w2) {
        this.f1417a = new L6(str, vo, interfaceC0672w2);
    }

    public UserProfileUpdate<? extends Ho> withValue(boolean z) {
        L6 l6 = this.f1417a;
        return new UserProfileUpdate<>(new C0362k3(l6.c, z, l6.f649a, new J4(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueIfUndefined(boolean z) {
        L6 l6 = this.f1417a;
        return new UserProfileUpdate<>(new C0362k3(l6.c, z, l6.f649a, new Cl(l6.b)));
    }

    public UserProfileUpdate<? extends Ho> withValueReset() {
        L6 l6 = this.f1417a;
        return new UserProfileUpdate<>(new Vi(3, l6.c, l6.f649a, l6.b));
    }
}
