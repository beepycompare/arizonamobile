package ru.mrlargha.commonui.utils.ui.money;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0012J\f\u0010\u0013\u001a\u00020\u0007*\u00020\u0007H\u0002¨\u0006\u0014"}, d2 = {"Lru/mrlargha/commonui/utils/ui/money/MoneyFormatter;", "", "<init>", "()V", "format", "", "value", "", "isInvert", "", "prefix", "postfix", "formatMoneyShort", "rawValue", "formatPlain", "splitValue", "Lru/mrlargha/commonui/utils/ui/money/MoneyParts;", "formatK", "", "absSafe", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoneyFormatter {
    public static final MoneyFormatter INSTANCE = new MoneyFormatter();

    private MoneyFormatter() {
    }

    public static String format$default(MoneyFormatter moneyFormatter, long j, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return moneyFormatter.format(j, z, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String format(long r5, boolean r7, java.lang.String r8, java.lang.String r9) {
        /*
            r4 = this;
            java.lang.String r4 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            java.lang.String r4 = "postfix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            boolean r4 = ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()
            if (r4 != 0) goto L15
            java.lang.String r4 = java.lang.String.valueOf(r5)
            return r4
        L15:
            java.lang.String r4 = "+"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            java.lang.String r0 = ""
            java.lang.String r1 = "-"
            if (r7 != 0) goto L2a
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r7 == 0) goto L28
            goto L2a
        L28:
            r7 = r8
            goto L2b
        L2a:
            r7 = r0
        L2b:
            r2 = 0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 >= 0) goto L33
        L31:
            r4 = r1
            goto L42
        L33:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r2 == 0) goto L3a
            goto L42
        L3a:
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r4 == 0) goto L41
            goto L31
        L41:
            r4 = r0
        L42:
            boolean r8 = ru.mrlargha.commonui.utils.TokenManagerKt.isViceCity()
            if (r8 != 0) goto L4b
            java.lang.String r8 = ":cash: "
            goto L4d
        L4b:
            java.lang.String r8 = ":cashv: "
        L4d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r8)
            r0.append(r4)
            ru.mrlargha.commonui.utils.ui.money.MoneyFormatter r4 = ru.mrlargha.commonui.utils.ui.money.MoneyFormatter.INSTANCE
            long r5 = r4.absSafe(r5)
            java.lang.String r4 = r4.formatPlain(r5)
            r0.append(r4)
            r0.append(r9)
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.utils.ui.money.MoneyFormatter.format(long, boolean, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String formatMoneyShort$default(MoneyFormatter moneyFormatter, long j, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return moneyFormatter.formatMoneyShort(j, str);
    }

    public final String formatMoneyShort(long j, String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return format$default(this, j, false, prefix, null, 10, null);
    }

    public final String formatPlain(long j) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return StringsKt.replace$default(format, StringUtils.COMMA, " ", false, 4, (Object) null);
    }

    public final MoneyParts splitValue(long j) {
        return LegacyMoneyFormatter.INSTANCE.splitValue(j);
    }

    public final String formatK(int i) {
        return LegacyMoneyFormatter.formatK$default(LegacyMoneyFormatter.INSTANCE, i, false, 2, null);
    }

    private final long absSafe(long j) {
        if (j == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return Math.abs(j);
    }
}
