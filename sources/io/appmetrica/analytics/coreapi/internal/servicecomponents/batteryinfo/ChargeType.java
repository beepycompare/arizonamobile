package io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo;
public enum ChargeType {
    UNKNOWN(-1),
    NONE(0),
    USB(1),
    WIRELESS(2),
    AC(3);

    private final int f340a;

    ChargeType(int i) {
        this.f340a = i;
    }

    public static ChargeType fromId(Integer num) {
        ChargeType[] values;
        if (num != null) {
            for (ChargeType chargeType : values()) {
                if (chargeType.getId() == num.intValue()) {
                    return chargeType;
                }
            }
        }
        return UNKNOWN;
    }

    public int getId() {
        return this.f340a;
    }
}
