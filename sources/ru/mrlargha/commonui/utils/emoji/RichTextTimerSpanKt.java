package ru.mrlargha.commonui.utils.emoji;

import android.graphics.Paint;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0000\u001a\u000e\u0010\u0018\u001a\u00020\u0019*\u0004\u0018\u00010\u0003H\u0002\u001a\u0014\u0010\u001a\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u001c\u001a\u00020\tH\u0000\u001a\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\tH\u0000\u001a\f\u0010\u001f\u001a\u00020\u0003*\u00020\tH\u0002\u001a\u001a\u0010 \u001a\u00020!*\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160#H\u0000\u001a\f\u0010$\u001a\u00020%*\u00020&H\u0000\u001a\f\u0010'\u001a\u00020(*\u00020)H\u0002\u001a\f\u0010+\u001a\u00020,*\u00020\u0001H\u0002\u001a%\u0010-\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010%2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0002¢\u0006\u0002\u00100\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"TIMER_PLACEHOLDER", "", "TIMER_TAG_PREFIX", "", "PARAM_SEC", "PARAM_DIR", "PARAM_END", "DIR_UP", "SECOND_MS", "", "SECONDS_PER_HOUR", "SECONDS_PER_MINUTE", "DONE_COLOR", "", "richTextTimerRegex", "Lkotlin/text/Regex;", "timerEndCodeRegex", "jsDecimalNumberRegex", "extractRichTextTimers", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerSource;", "source", "parseRichTextTimer", "Lru/mrlargha/commonui/utils/emoji/RichTextTimer;", "paramsSource", "toJsNumber", "", "stateAt", "Lru/mrlargha/commonui/utils/emoji/RichTextTimerState;", "elapsedMs", "formatRichTextTimer", "totalSeconds", "twoDigits", "withRichTextTimers", "Landroid/text/SpannableString;", "timers", "", "toPlainTextWithTimers", "", "Landroid/text/Spanned;", "digitCellWidth", "", "Landroid/graphics/Paint;", "DIGITS", "isAsciiDigit", "", "foregroundColorAt", TtmlNode.START, "end", "(Ljava/lang/CharSequence;II)Ljava/lang/Integer;", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class RichTextTimerSpanKt {
    private static final String DIGITS = "0123456789";
    private static final String DIR_UP = "up";
    private static final int DONE_COLOR = -48317;
    private static final String PARAM_DIR = "dir";
    private static final String PARAM_END = "end";
    private static final String PARAM_SEC = "sec";
    private static final long SECONDS_PER_HOUR = 3600;
    private static final long SECONDS_PER_MINUTE = 60;
    private static final long SECOND_MS = 1000;
    public static final char TIMER_PLACEHOLDER = 59297;
    private static final String TIMER_TAG_PREFIX = "[[timer:";
    private static final Regex richTextTimerRegex = new Regex("\\[\\[timer:([^\\]]+)\\]\\]");
    private static final Regex timerEndCodeRegex = new Regex("\\{\\w+\\}");
    private static final Regex jsDecimalNumberRegex = new Regex("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");

    public static final boolean isAsciiDigit(char c) {
        return '0' <= c && c < ':';
    }

    public static final RichTextTimerSource extractRichTextTimers(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!StringsKt.contains$default((CharSequence) source, (CharSequence) TIMER_TAG_PREFIX, false, 2, (Object) null)) {
            return new RichTextTimerSource(source, CollectionsKt.emptyList());
        }
        final ArrayList arrayList = new ArrayList();
        return new RichTextTimerSource(richTextTimerRegex.replace(StringsKt.replace$default(source, "\ue7a1", "", false, 4, (Object) null), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return RichTextTimerSpanKt.extractRichTextTimers$lambda$0(arrayList, (MatchResult) obj);
            }
        }), arrayList);
    }

    static final CharSequence extractRichTextTimers$lambda$0(List list, MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        list.add(parseRichTextTimer(match.getGroupValues().get(1)));
        return "\ue7a1";
    }

    public static final RichTextTimer parseRichTextTimer(String paramsSource) {
        Intrinsics.checkNotNullParameter(paramsSource, "paramsSource");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = StringsKt.split$default((CharSequence) paramsSource, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            List split$default = StringsKt.split$default((CharSequence) ((String) it.next()), new char[]{'='}, false, 0, 6, (Object) null);
            String str = (String) split$default.get(0);
            if (str.length() > 0) {
                String obj = StringsKt.trim((CharSequence) str).toString();
                String str2 = (String) CollectionsKt.getOrNull(split$default, 1);
                String obj2 = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
                linkedHashMap.put(obj, obj2 != null ? obj2 : "");
            }
        }
        double jsNumber = toJsNumber((String) linkedHashMap.get(PARAM_SEC));
        long floor = (Double.isNaN(jsNumber) || jsNumber <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? 0L : (long) Math.floor(jsNumber);
        boolean areEqual = Intrinsics.areEqual(linkedHashMap.get(PARAM_DIR), DIR_UP);
        String str3 = (String) linkedHashMap.get("end");
        if (str3 == null) {
            str3 = "";
        }
        return new RichTextTimer(floor, areEqual, timerEndCodeRegex.replace(str3, ""));
    }

    private static final double toJsNumber(String str) {
        if (str == null) {
            return Double.NaN;
        }
        String str2 = str;
        if (str2.length() == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (jsDecimalNumberRegex.matches(str2)) {
            return Double.parseDouble(str);
        }
        return Double.NaN;
    }

    public static final RichTextTimerState stateAt(RichTextTimer richTextTimer, long j) {
        long coerceAtLeast;
        Intrinsics.checkNotNullParameter(richTextTimer, "<this>");
        long coerceAtLeast2 = RangesKt.coerceAtLeast(j, 0L) / 1000;
        if (richTextTimer.getCountUp()) {
            coerceAtLeast = Long.MAX_VALUE;
            if (richTextTimer.getStartSec() <= Long.MAX_VALUE - coerceAtLeast2) {
                coerceAtLeast = richTextTimer.getStartSec() + coerceAtLeast2;
            }
        } else {
            coerceAtLeast = RangesKt.coerceAtLeast(richTextTimer.getStartSec() - coerceAtLeast2, 0L);
        }
        boolean z = true;
        boolean z2 = !richTextTimer.getCountUp() && coerceAtLeast == 0;
        if (!z2 || richTextTimer.getEndText().length() <= 0) {
            z = false;
        }
        return new RichTextTimerState(z ? richTextTimer.getEndText() : formatRichTextTimer(coerceAtLeast), z2, z);
    }

    public static final String formatRichTextTimer(long j) {
        String twoDigits = twoDigits(j / SECONDS_PER_HOUR);
        String twoDigits2 = twoDigits((j % SECONDS_PER_HOUR) / 60);
        return twoDigits + StringUtils.PROCESS_POSTFIX_DELIMITER + twoDigits2 + StringUtils.PROCESS_POSTFIX_DELIMITER + twoDigits(j % 60);
    }

    private static final String twoDigits(long j) {
        return StringsKt.padStart(String.valueOf(j), 2, '0');
    }

    public static final SpannableString withRichTextTimers(SpannableString spannableString, List<RichTextTimer> timers) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(timers, "timers");
        if (!timers.isEmpty()) {
            long startedAtForNewTimers$CommonUI = RichTextTimerClock.INSTANCE.startedAtForNewTimers$CommonUI();
            SpannableString spannableString2 = spannableString;
            int i = 0;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, (char) TIMER_PLACEHOLDER, 0, false, 6, (Object) null);
            while (indexOf$default != -1 && i < timers.size()) {
                RichTextTimerSpan richTextTimerSpan = new RichTextTimerSpan(timers.get(i), startedAtForNewTimers$CommonUI);
                int i2 = i;
                int i3 = indexOf$default + 1;
                spannableString.setSpan(richTextTimerSpan, indexOf$default, i3, 33);
                indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, (char) TIMER_PLACEHOLDER, i3, false, 4, (Object) null);
                i = i2 + 1;
            }
        }
        return spannableString;
    }

    public static final CharSequence toPlainTextWithTimers(Spanned spanned) {
        Intrinsics.checkNotNullParameter(spanned, "<this>");
        RichTextTimerSpan[] richTextTimerSpanArr = (RichTextTimerSpan[]) spanned.getSpans(0, spanned.length(), RichTextTimerSpan.class);
        Intrinsics.checkNotNull(richTextTimerSpanArr);
        if (richTextTimerSpanArr.length == 0) {
            return spanned.toString();
        }
        SpannableString spannableString = new SpannableString(spanned.toString());
        for (RichTextTimerSpan richTextTimerSpan : richTextTimerSpanArr) {
            spannableString.setSpan(richTextTimerSpan, spanned.getSpanStart(richTextTimerSpan), spanned.getSpanEnd(richTextTimerSpan), spanned.getSpanFlags(richTextTimerSpan));
        }
        return spannableString;
    }

    public static final float digitCellWidth(Paint paint) {
        int length = DIGITS.length();
        float f = 0.0f;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            f = Math.max(f, paint.measureText(DIGITS, i, i2));
            i = i2;
        }
        return f;
    }

    public static final Integer foregroundColorAt(CharSequence charSequence, int i, int i2) {
        ForegroundColorSpan[] foregroundColorSpanArr;
        ForegroundColorSpan foregroundColorSpan;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned == null || (foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(i, i2, ForegroundColorSpan.class)) == null || (foregroundColorSpan = (ForegroundColorSpan) ArraysKt.lastOrNull(foregroundColorSpanArr)) == null) {
            return null;
        }
        return Integer.valueOf(foregroundColorSpan.getForegroundColor());
    }
}
