package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Savable;
public final class N implements Savable {
    public final O f679a;

    public N(O o) {
        this.f679a = o;
    }

    @Override
    public final Boolean getValue() {
        return Boolean.valueOf(this.f679a.f699a.a(false));
    }

    @Override
    public final void setValue(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    public final void a(boolean z) {
        this.f679a.f699a.e(z);
    }
}
