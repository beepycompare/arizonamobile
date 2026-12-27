package kotlinx.datetime;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
@Metadata(d1 = {"kotlinx/datetime/MonthKt__MonthJvmKt", "kotlinx/datetime/MonthKt__MonthKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class MonthKt {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This overload is only kept for binary compatibility")
    public static final java.time.Month Month(int i) {
        java.time.Month javaMonth;
        javaMonth = ConvertersKt.toJavaMonth(m11602Month(i));
        return javaMonth;
    }

    public static final Month m11602Month(int i) {
        return MonthKt__MonthKt.Month(i);
    }

    public static final int getNumber(java.time.Month month) {
        return MonthKt__MonthJvmKt.getNumber(month);
    }

    public static final int getNumber(Month month) {
        return MonthKt__MonthKt.getNumber(month);
    }
}
