package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Savable;
public final class N implements Savable {
    public final O f676a;

    public N(O o) {
        this.f676a = o;
    }

    @Override
    public final Boolean getValue() {
        return Boolean.valueOf(this.f676a.f696a.a(false));
    }

    @Override
    public final void setValue(Object obj) {
        a(((Boolean) obj).booleanValue());
    }

    public final void a(boolean z) {
        this.f676a.f696a.e(z);
    }
}
