package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;
public final class C0326ij implements Vo {
    public final Uo f1040a = new Uo();

    @Override
    public final To a(Revenue revenue) {
        To to;
        Uo uo = this.f1040a;
        To[] toArr = new To[1];
        C0608tg c0608tg = new C0608tg();
        Integer num = revenue.quantity;
        if (num != null && num.intValue() <= 0) {
            to = new To(c0608tg, false, "Invalid quantity value " + num);
        } else {
            to = new To(c0608tg, true, "");
        }
        toArr[0] = to;
        List<To> asList = Arrays.asList(toArr);
        uo.getClass();
        return uo.a(asList);
    }
}
