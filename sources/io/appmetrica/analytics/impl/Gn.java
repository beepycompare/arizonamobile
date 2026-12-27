package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
public final class Gn implements InterfaceC0617u {
    public final C0669w b;
    public final C0643v f571a = new C0643v();
    public final Lazy c = LazyKt.lazy(new Fn(this));

    public Gn(Context context) {
        this.b = new C0669w(context);
    }

    @Override
    public final Map<String, String> a(Map<String, String> map) {
        map.putAll((Map) this.c.getValue());
        return map;
    }
}
