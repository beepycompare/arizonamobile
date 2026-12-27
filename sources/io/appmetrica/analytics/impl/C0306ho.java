package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ValidationException;
public class C0306ho implements Vo {
    public final Vo f1027a;

    public C0306ho(Vo vo) {
        this.f1027a = vo;
    }

    @Override
    public final To a(Object obj) {
        To a2 = this.f1027a.a(obj);
        if (a2.f786a) {
            return a2;
        }
        throw new ValidationException(a2.b);
    }

    public final Vo a() {
        return this.f1027a;
    }
}
