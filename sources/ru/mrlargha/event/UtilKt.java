package ru.mrlargha.event;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
import ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen;
import ru.mrlargha.feature.event.R;
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001\u001a\u001a\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u001a\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0011\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001\u001a^\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u00012\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u001b¨\u0006\u001c"}, d2 = {"formatDurationLocalized", "", "context", "Landroid/content/Context;", "totalSeconds", "", "showSeconds", "", "eventDonateImageUrl", TtmlNode.ATTR_ID, "eventPassArtUrl", "projectResourceUrl", "name", "bindEventPassArt", "", "view", "Landroid/widget/ImageView;", "eventRarityKey", "color", "bindEventReward", "root", "Landroid/view/View;", "bg", "rarity", "image", "imageId", "onInfo", "Lkotlin/Function2;", "event"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class UtilKt {
    public static String formatDurationLocalized$default(Context context, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return formatDurationLocalized(context, i, z);
    }

    public static final String formatDurationLocalized(Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        long coerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        long j = coerceAtLeast / Winter2025BattlePassScreen.SECONDS_IN_DAY;
        long j2 = coerceAtLeast % Winter2025BattlePassScreen.SECONDS_IN_DAY;
        long j3 = j2 / 3600;
        long j4 = j2 % 3600;
        long j5 = j4 / 60;
        long j6 = j4 % 60;
        ArrayList arrayList = new ArrayList(4);
        if (j > 0) {
            arrayList.add(context.getString(R.string.event_time_day_short, Long.valueOf(j)));
        }
        if (j3 > 0) {
            arrayList.add(context.getString(R.string.event_time_hour_short, Long.valueOf(j3)));
        }
        if (j5 > 0) {
            arrayList.add(context.getString(R.string.event_time_minute_short, Long.valueOf(j5)));
        }
        if (z && j6 > 0) {
            arrayList.add(context.getString(R.string.event_time_second_short, Long.valueOf(j6)));
        }
        if (arrayList.isEmpty()) {
            String string = context.getString(R.string.event_time_zero);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    public static final String eventDonateImageUrl(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "assets/images/donate/128/" + id + ".webp";
    }

    public static final String eventPassArtUrl(String projectResourceUrl, String str) {
        String obj;
        String trim;
        Intrinsics.checkNotNullParameter(projectResourceUrl, "projectResourceUrl");
        String removeSuffix = (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null || (trim = StringsKt.trim(obj, '/')) == null) ? null : StringsKt.removeSuffix(trim, (CharSequence) ".webp");
        String str2 = removeSuffix;
        if (str2 == null || str2.length() == 0 || Intrinsics.areEqual(removeSuffix, "0")) {
            return null;
        }
        return StringsKt.trimEnd(projectResourceUrl, '/') + "/systems/battlepass/" + (StringsKt.contains$default((CharSequence) str2, '/', false, 2, (Object) null) ? "" : "halloween_2026/") + removeSuffix + ".webp";
    }

    public static final void bindEventPassArt(final ImageView view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(4);
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, eventPassArtUrl(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), str)).into(view, new Callback.EmptyCallback() {
            @Override
            public void onSuccess() {
                view.setVisibility(0);
            }
        });
    }

    public static final String eventRarityKey(String str) {
        String str2;
        String obj;
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
            str2 = null;
        } else {
            str2 = obj.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str2, "toUpperCase(...)");
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1923613764:
                    return !str2.equals("PURPLE") ? "" : "purple";
                case -1697700578:
                    return !str2.equals("#6881FF") ? "" : "purple";
                case -1684350366:
                    return !str2.equals("#6FF5FF") ? "" : "aqua";
                case -1271273165:
                    return !str2.equals("#E500FF") ? "" : "pink";
                case -1226849722:
                    return !str2.equals("#FF3600") ? "" : CasesSameCasesAdapter.NEW;
                case -1226392286:
                    return !str2.equals("#FFBA00") ? "" : "gold";
                case 81009:
                    return !str2.equals("RED") ? "" : CasesSameCasesAdapter.NEW;
                case 2016956:
                    return !str2.equals("AQUA") ? "" : "aqua";
                case 2193504:
                    return !str2.equals("GOLD") ? "" : "gold";
                case 2455926:
                    return !str2.equals("PINK") ? "" : "pink";
                default:
                    return "";
            }
        }
        return "";
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindEventReward(android.view.View r7, android.view.View r8, android.view.View r9, android.widget.ImageView r10, java.lang.String r11, java.lang.String r12, final java.lang.String r13, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super android.view.View, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.event.UtilKt.bindEventReward(android.view.View, android.view.View, android.view.View, android.widget.ImageView, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    static final void bindEventReward$lambda$3(String str, Function2 function2, View view) {
        if (str != null) {
            Intrinsics.checkNotNull(view);
            function2.invoke(str, view);
        }
    }
}
