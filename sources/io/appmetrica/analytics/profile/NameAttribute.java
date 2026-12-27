package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0123am;
import io.appmetrica.analytics.impl.C0600t8;
import io.appmetrica.analytics.impl.C0771zn;
public class NameAttribute extends StringAttribute {
    NameAttribute() {
        super("appmetrica_name", new C0771zn(100, "Name attribute"), new C0600t8(), new C0123am());
    }
}
