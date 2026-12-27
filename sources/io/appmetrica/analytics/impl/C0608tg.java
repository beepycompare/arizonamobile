package io.appmetrica.analytics.impl;
public final class C0608tg implements Vo {
    @Override
    public final To a(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() <= 0) {
            return new To(this, false, "Invalid quantity value " + num);
        }
        return new To(this, true, "");
    }
}
