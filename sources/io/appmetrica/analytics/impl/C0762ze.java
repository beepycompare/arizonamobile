package io.appmetrica.analytics.impl;

import java.util.Collection;
public final class C0762ze implements Vo {
    public final String f1322a;

    public C0762ze(String str) {
        this.f1322a = str;
    }

    @Override
    public final To a(Collection<Object> collection) {
        if (Oo.a((Collection) collection)) {
            return new To(this, false, this.f1322a + " is null or empty.");
        }
        return new To(this, true, "");
    }
}
