package com.arizonagames.feature.arizona.cars;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsSortType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "NAME", "RECEIVED_DATE", "QUALITY", "Companion", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CarsSortType {
    private static final EnumEntries $ENTRIES;
    private static final CarsSortType[] $VALUES;
    public static final Companion Companion;
    public static final CarsSortType DEFAULT = new CarsSortType("DEFAULT", 0);
    public static final CarsSortType NAME = new CarsSortType("NAME", 1);
    public static final CarsSortType RECEIVED_DATE = new CarsSortType("RECEIVED_DATE", 2);
    public static final CarsSortType QUALITY = new CarsSortType("QUALITY", 3);

    private static final CarsSortType[] $values() {
        return new CarsSortType[]{DEFAULT, NAME, RECEIVED_DATE, QUALITY};
    }

    public static EnumEntries<CarsSortType> getEntries() {
        return $ENTRIES;
    }

    public static CarsSortType valueOf(String str) {
        return (CarsSortType) Enum.valueOf(CarsSortType.class, str);
    }

    public static CarsSortType[] values() {
        return (CarsSortType[]) $VALUES.clone();
    }

    private CarsSortType(String str, int i) {
    }

    static {
        CarsSortType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/cars/CarsSortType$Companion;", "", "<init>", "()V", "fromName", "Lcom/arizonagames/feature/arizona/cars/CarsSortType;", "name", "", "cars"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CarsSortType fromName(String str) {
            CarsSortType carsSortType;
            CarsSortType[] values = CarsSortType.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    carsSortType = null;
                    break;
                }
                carsSortType = values[i];
                if (Intrinsics.areEqual(carsSortType.name(), str)) {
                    break;
                }
                i++;
            }
            return carsSortType == null ? CarsSortType.DEFAULT : carsSortType;
        }
    }
}
