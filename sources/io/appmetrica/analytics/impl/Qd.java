package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class Qd extends Lambda implements Function1 {
    public final Hb f738a;

    public Qd(Hb hb) {
        super(1);
        this.f738a = hb;
    }

    @Override
    public final Object invoke(Object obj) {
        return ((C0735yd) ((Map.Entry) obj).getValue()).b.parse(this.f738a);
    }
}
