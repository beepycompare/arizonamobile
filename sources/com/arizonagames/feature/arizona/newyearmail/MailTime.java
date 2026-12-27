package com.arizonagames.feature.arizona.newyearmail;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailTime;", "", "<init>", "()V", "hoursMinutes", "", "remainingMs", "", "split", "Lkotlin/Triple;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailTime {
    public static final MailTime INSTANCE = new MailTime();

    private MailTime() {
    }

    public final String hoursMinutes(long j) {
        long ceil = (long) Math.ceil(RangesKt.coerceAtLeast(j, 0L) / 60000.0d);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(ceil / 60), Long.valueOf(ceil % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final Triple<Long, Long, Long> split(long j) {
        long ceil = (long) Math.ceil(RangesKt.coerceAtLeast(j, 0L) / 1000.0d);
        return new Triple<>(Long.valueOf(ceil / 3600), Long.valueOf((ceil % 3600) / 60), Long.valueOf(ceil % 60));
    }
}
