package ru.mrlargha.event;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import kotlin.Metadata;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"boxesFormat", "Ljava/text/DecimalFormat;", "event"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class EventScreenKt {
    private static final DecimalFormat boxesFormat;

    static {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setGroupingSeparator(' ');
        boxesFormat = new DecimalFormat("#,###", decimalFormatSymbols);
    }
}
