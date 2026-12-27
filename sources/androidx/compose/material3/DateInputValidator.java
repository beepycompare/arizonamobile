package androidx.compose.material3;

import androidx.compose.material3.internal.DateInputFormat;
import kotlin.Metadata;
import kotlin.ranges.IntRange;
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\n\u0010 \u001a\u00060!j\u0002`\"¢\u0006\u0004\b#\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006%"}, d2 = {"Landroidx/compose/material3/DateInputValidator;", "", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "dateInputFormat", "Landroidx/compose/material3/internal/DateInputFormat;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "errorDatePattern", "", "errorDateOutOfYearRange", "errorInvalidNotAllowed", "errorInvalidRangeInput", "<init>", "(Lkotlin/ranges/IntRange;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/internal/DateInputFormat;Landroidx/compose/material3/DatePickerFormatter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "currentStartDateMillis", "", "getCurrentStartDateMillis", "()Ljava/lang/Long;", "setCurrentStartDateMillis", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "currentEndDateMillis", "getCurrentEndDateMillis", "setCurrentEndDateMillis", "validate", "dateToValidate", "Landroidx/compose/material3/internal/CalendarDate;", "inputIdentifier", "Landroidx/compose/material3/InputIdentifier;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "validate-XivgLIo", "(Landroidx/compose/material3/internal/CalendarDate;ILjava/util/Locale;)Ljava/lang/String;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateInputValidator {
    public static final int $stable = 0;
    private Long currentEndDateMillis;
    private Long currentStartDateMillis;
    private final DatePickerFormatter dateFormatter;
    private final DateInputFormat dateInputFormat;
    private final String errorDateOutOfYearRange;
    private final String errorDatePattern;
    private final String errorInvalidNotAllowed;
    private final String errorInvalidRangeInput;
    private final SelectableDates selectableDates;
    private final IntRange yearRange;

    public DateInputValidator(IntRange intRange, SelectableDates selectableDates, DateInputFormat dateInputFormat, DatePickerFormatter datePickerFormatter, String str, String str2, String str3, String str4) {
        this.yearRange = intRange;
        this.selectableDates = selectableDates;
        this.dateInputFormat = dateInputFormat;
        this.dateFormatter = datePickerFormatter;
        this.errorDatePattern = str;
        this.errorDateOutOfYearRange = str2;
        this.errorInvalidNotAllowed = str3;
        this.errorInvalidRangeInput = str4;
    }

    public final Long getCurrentStartDateMillis() {
        return this.currentStartDateMillis;
    }

    public final void setCurrentStartDateMillis(Long l) {
        this.currentStartDateMillis = l;
    }

    public final Long getCurrentEndDateMillis() {
        return this.currentEndDateMillis;
    }

    public final void setCurrentEndDateMillis(Long l) {
        this.currentEndDateMillis = l;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m2400validateXivgLIo(androidx.compose.material3.internal.CalendarDate r8, int r9, java.util.Locale r10) {
        /*
            r7 = this;
            if (r8 != 0) goto L1f
            java.lang.String r8 = r7.errorDatePattern
            androidx.compose.material3.internal.DateInputFormat r7 = r7.dateInputFormat
            java.lang.String r7 = r7.getPatternWithDelimiters()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r9)
            java.lang.String r9 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r9)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = androidx.compose.material3.internal.Strings_androidKt.formatString(r8, r7)
            return r7
        L1f:
            kotlin.ranges.IntRange r0 = r7.yearRange
            int r1 = r8.getYear()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L50
            java.lang.String r8 = r7.errorDateOutOfYearRange
            kotlin.ranges.IntRange r9 = r7.yearRange
            int r0 = r9.getFirst()
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r10
            java.lang.String r9 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r0, r1, r2, r3, r4, r5, r6)
            kotlin.ranges.IntRange r7 = r7.yearRange
            int r0 = r7.getLast()
            java.lang.String r7 = androidx.compose.material3.CalendarLocale_jvmKt.toLocalString$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object[] r7 = new java.lang.Object[]{r9, r7}
            java.lang.String r7 = androidx.compose.material3.internal.Strings_androidKt.formatString(r8, r7)
            return r7
        L50:
            r4 = r10
            androidx.compose.material3.SelectableDates r10 = r7.selectableDates
            int r0 = r8.getYear()
            boolean r0 = r10.isSelectableYear(r0)
            if (r0 == 0) goto Laf
            long r0 = r8.getUtcTimeMillis()
            boolean r10 = r10.isSelectableDate(r0)
            if (r10 != 0) goto L68
            goto Laf
        L68:
            androidx.compose.material3.InputIdentifier$Companion r10 = androidx.compose.material3.InputIdentifier.Companion
            int r10 = r10.m2637getStartDateInputJ2x2o4M()
            boolean r10 = androidx.compose.material3.InputIdentifier.m2631equalsimpl0(r9, r10)
            if (r10 == 0) goto L8a
            long r0 = r8.getUtcTimeMillis()
            java.lang.Long r10 = r7.currentEndDateMillis
            if (r10 == 0) goto L81
            long r2 = r10.longValue()
            goto L86
        L81:
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L86:
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 > 0) goto La9
        L8a:
            androidx.compose.material3.InputIdentifier$Companion r10 = androidx.compose.material3.InputIdentifier.Companion
            int r10 = r10.m2635getEndDateInputJ2x2o4M()
            boolean r9 = androidx.compose.material3.InputIdentifier.m2631equalsimpl0(r9, r10)
            if (r9 == 0) goto Lac
            long r8 = r8.getUtcTimeMillis()
            java.lang.Long r10 = r7.currentStartDateMillis
            if (r10 == 0) goto La3
            long r0 = r10.longValue()
            goto La5
        La3:
            r0 = -9223372036854775808
        La5:
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 >= 0) goto Lac
        La9:
            java.lang.String r7 = r7.errorInvalidRangeInput
            return r7
        Lac:
            java.lang.String r7 = ""
            return r7
        Laf:
            java.lang.String r9 = r7.errorInvalidNotAllowed
            androidx.compose.material3.DatePickerFormatter r0 = r7.dateFormatter
            long r7 = r8.getUtcTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r2 = r4
            r4 = 4
            r5 = 0
            r3 = 0
            java.lang.String r7 = androidx.compose.material3.DatePickerFormatter.formatDate$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = androidx.compose.material3.internal.Strings_androidKt.formatString(r9, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateInputValidator.m2400validateXivgLIo(androidx.compose.material3.internal.CalendarDate, int, java.util.Locale):java.lang.String");
    }
}
