package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
public final class N7 implements ProtobufConverter {
    public final BigDecimal a(C0756z8 c0756z8) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object toModel(Object obj) {
        C0756z8 c0756z8 = (C0756z8) obj;
        throw new UnsupportedOperationException();
    }

    @Override
    public final C0756z8 fromModel(BigDecimal bigDecimal) {
        BigInteger bigInteger = P7.f718a;
        int i = -bigDecimal.scale();
        BigInteger unscaledValue = bigDecimal.unscaledValue();
        while (true) {
            if (unscaledValue.compareTo(P7.f718a) <= 0 && unscaledValue.compareTo(P7.b) >= 0) {
                Pair pair = TuplesKt.to(Long.valueOf(unscaledValue.longValue()), Integer.valueOf(i));
                O7 o7 = new O7(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).intValue());
                C0756z8 c0756z8 = new C0756z8();
                c0756z8.f1314a = o7.f701a;
                c0756z8.b = o7.b;
                return c0756z8;
            }
            unscaledValue = unscaledValue.divide(BigInteger.TEN);
            i++;
        }
    }
}
