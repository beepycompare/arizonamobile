package ru.mrlargha.commonui.elements.hud.presentation;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"PROJECT_NAME", "Lkotlin/text/Regex;", "PROMO", "serverNameFromTitle", "", "title", "CommonUI"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class HudServerTitleKt {
    private static final Regex PROJECT_NAME = new Regex("^(arizona|rodina)", RegexOption.IGNORE_CASE);
    private static final Regex PROMO = new Regex("(?<![\\p{L}\\d])[xх×]\\s?\\d|\\d\\s?[xх×](?![\\p{L}\\d])|pay[\\s-]?day", RegexOption.IGNORE_CASE);

    public static final String serverNameFromTitle(String title) {
        Object obj;
        Intrinsics.checkNotNullParameter(title, "title");
        List<String> split$default = StringsKt.split$default((CharSequence) title, new char[]{'|'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
        for (String str : split$default) {
            arrayList.add(StringsKt.trim((CharSequence) str).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.size() > 1 && PROJECT_NAME.containsMatchIn((CharSequence) CollectionsKt.first((List<? extends Object>) arrayList3))) {
            arrayList3 = CollectionsKt.drop(arrayList3, 1);
        }
        ListIterator listIterator = arrayList3.listIterator(arrayList3.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (!PROMO.containsMatchIn((String) obj)) {
                break;
            }
        }
        String str2 = (String) obj;
        return str2 == null ? "" : str2;
    }
}
