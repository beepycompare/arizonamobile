package ru.mrlargha.feature.workshop.domain;

import java.math.BigDecimal;
import java.math.BigInteger;
public final class WorkshopItemUtilsKt$$ExternalSyntheticBackportWithForwarding0 {
    public static BigDecimal m(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
