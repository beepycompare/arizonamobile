package ru.mrlargha.commonui.elements.quest;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001b\u0002\b\u0007¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\b\u001a\u00020\u0003*\u00020\u0003H\u0001b\u0002\b\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"RGBA_REGEX", "Lkotlin/text/Regex;", "parseQuestColor", "", "value", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroidx/annotation/ColorInt;", "withZeroAlpha", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class QuestColorKt {
    private static final Regex RGBA_REGEX = new Regex("^rgba?\\(\\s*(\\d{1,3})\\s*,\\s*(\\d{1,3})\\s*,\\s*(\\d{1,3})\\s*(?:,\\s*(\\d*\\.?\\d+)\\s*)?\\)$", RegexOption.IGNORE_CASE);

    public static final int withZeroAlpha(int i) {
        return i & 16777215;
    }

    public static final Integer parseQuestColor(String str) {
        String obj;
        Object m9987constructorimpl;
        if (str != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            if (obj != null) {
                if (StringsKt.startsWith$default(obj, "#", false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(Color.parseColor(obj)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
                    }
                    return Result.m9993isFailureimpl(m9987constructorimpl) ? null : m9987constructorimpl;
                }
                MatchResult matchEntire = RGBA_REGEX.matchEntire(obj);
                if (matchEntire == null) {
                    return null;
                }
                List<String> take = CollectionsKt.take(matchEntire.getDestructured().toList(), 3);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(take, 10));
                for (String str2 : take) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                }
                ArrayList arrayList2 = arrayList;
                int intValue = ((Number) arrayList2.get(0)).intValue();
                int intValue2 = ((Number) arrayList2.get(1)).intValue();
                int intValue3 = ((Number) arrayList2.get(2)).intValue();
                if (intValue <= 255 && intValue2 <= 255 && intValue3 <= 255) {
                    String str3 = matchEntire.getGroupValues().get(4);
                    if (str3.length() <= 0) {
                        str3 = null;
                    }
                    String str4 = str3;
                    float parseFloat = str4 != null ? Float.parseFloat(str4) : 1.0f;
                    if (parseFloat > 1.0f) {
                        return null;
                    }
                    return Integer.valueOf(Color.argb(MathKt.roundToInt(parseFloat * 255.0f), intValue, intValue2, intValue3));
                }
            }
        }
        return null;
    }
}
