package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.BattlePassRatingPage;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassRatingEntry;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassRatingPrizeStatus;
import ru.mrlargha.feature.battlepassWinter2025.data.BattlePassRatingScope;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaRatingHeader;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaRatingMe;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaRatingRows;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkRatingItemBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkRatingLayoutBinding;
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0000\u0018\u0000 D2\u00020\u0001:\u0003BCDB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\bJ\u000e\u0010!\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020$J0\u0010%\u001a\u0004\u0018\u00010\u001a*\b\u0012\u0004\u0012\u00020\u00010&2\u0006\u0010'\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00170*H\u0002J!\u0010+\u001a\u0004\u0018\u00010(*\b\u0012\u0004\u0012\u00020\u00010&2\u0006\u0010,\u001a\u00020(H\u0002¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00170*H\u0002J\b\u0010/\u001a\u00020\tH\u0002J \u00100\u001a\u00020\t2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u001fH\u0002J\b\u00106\u001a\u00020\tH\u0002J\u0010\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u000209H\u0002J\u0018\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020\u0017H\u0002J\u0018\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020?2\u0006\u00103\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingLayoutBinding;", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingLayoutBinding;)V", "onRequest", "Lkotlin/Function1;", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "", "getOnRequest", "()Lkotlin/jvm/functions/Function1;", "setOnRequest", "(Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "adapter", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter;", "scope", "header", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingHeader;", "serverName", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingEntry;", "hintPopup", "Landroid/widget/PopupWindow;", "setVisible", "visible", "", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "onHeader", "onRows", "part", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaRatingRows;", "toEntry", "", "ownPlace", "", "servers", "", "intAt", FirebaseAnalytics.Param.INDEX, "(Ljava/util/List;I)Ljava/lang/Integer;", "serverNames", "renderScopeTabs", "applyTabState", "tab", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "text", "Landroid/widget/TextView;", "selected", "render", "remainingText", "leftSeconds", "", "formatDate", "unixSeconds", "pattern", "showHint", "anchor", "Landroid/view/View;", "", "dismissHint", "RatingAdapter", "RatingRowBinder", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BattlePassRatingPage {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int GLOBAL_PRIZE_PLACES = 10;
    @Deprecated
    public static final int MAX_ROWS = 100;
    private final RatingAdapter adapter;
    private final WinterBattlepassPinkRatingLayoutBinding binding;
    private final Context context;
    private final List<BattlePassRatingEntry> entries;
    private RodinaRatingHeader header;
    private PopupWindow hintPopup;
    private Function1<? super BattlePassRatingScope, Unit> onRequest;
    private BattlePassRatingScope scope;
    private String serverName;

    public BattlePassRatingPage(WinterBattlepassPinkRatingLayoutBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.onRequest = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return BattlePassRatingPage.onRequest$lambda$0((BattlePassRatingScope) obj);
            }
        };
        this.context = binding.getRoot().getContext();
        RatingAdapter ratingAdapter = new RatingAdapter(new BattlePassRatingPage$adapter$1(this));
        this.adapter = ratingAdapter;
        this.scope = BattlePassRatingScope.SERVER;
        this.serverName = "";
        this.entries = new ArrayList();
        binding.rodinaRatingList.setAdapter(ratingAdapter);
        binding.rodinaRatingServerTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BattlePassRatingPage.this.open(BattlePassRatingScope.SERVER);
            }
        });
        binding.rodinaRatingGlobalTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                BattlePassRatingPage.this.open(BattlePassRatingScope.GLOBAL);
            }
        });
        renderScopeTabs();
        render();
    }

    static final Unit onRequest$lambda$0(BattlePassRatingScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<BattlePassRatingScope, Unit> getOnRequest() {
        return this.onRequest;
    }

    public final void setOnRequest(Function1<? super BattlePassRatingScope, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onRequest = function1;
    }

    public final void setVisible(boolean z) {
        LinearLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(z ? 0 : 8);
        if (z) {
            return;
        }
        dismissHint();
    }

    public static void open$default(BattlePassRatingPage battlePassRatingPage, BattlePassRatingScope battlePassRatingScope, int i, Object obj) {
        if ((i & 1) != 0) {
            battlePassRatingScope = battlePassRatingPage.scope;
        }
        battlePassRatingPage.open(battlePassRatingScope);
    }

    public final void open(BattlePassRatingScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (this.scope != scope) {
            this.scope = scope;
            this.header = null;
            this.entries.clear();
            renderScopeTabs();
            render();
        }
        this.onRequest.invoke(scope);
    }

    public final void onHeader(RodinaRatingHeader header) {
        Intrinsics.checkNotNullParameter(header, "header");
        if (BattlePassRatingScope.Companion.fromFilter(header.getFilter()) != this.scope) {
            return;
        }
        this.header = header;
        String serverName = header.getServerName();
        if (serverName != null) {
            if (StringsKt.isBlank(serverName)) {
                serverName = null;
            }
            if (serverName != null) {
                this.serverName = serverName;
            }
        }
        this.entries.clear();
        render();
    }

    public final void onRows(RodinaRatingRows part) {
        RodinaRatingMe me2;
        Integer place;
        Intrinsics.checkNotNullParameter(part, "part");
        if (BattlePassRatingScope.Companion.fromFilter(part.getFilter()) != this.scope) {
            return;
        }
        Integer offset = part.getOffset();
        if ((offset != null ? offset.intValue() : this.entries.size()) == 0) {
            this.entries.clear();
        }
        RodinaRatingHeader rodinaRatingHeader = this.header;
        int intValue = (rodinaRatingHeader == null || (me2 = rodinaRatingHeader.getMe()) == null || (place = me2.getPlace()) == null) ? 0 : place.intValue();
        Map<Integer, String> serverNames = serverNames();
        List<List<Object>> rows = part.getRows();
        if (rows == null) {
            rows = CollectionsKt.emptyList();
        }
        List<BattlePassRatingEntry> list = this.entries;
        Iterator<T> it = rows.iterator();
        while (it.hasNext()) {
            BattlePassRatingEntry entry = toEntry((List) it.next(), intValue, serverNames);
            if (entry != null) {
                list.add(entry);
            }
        }
        render();
    }

    private final BattlePassRatingEntry toEntry(List<? extends Object> list, int i, Map<Integer, String> map) {
        Integer intAt = intAt(list, 0);
        if (intAt != null) {
            int intValue = intAt.intValue();
            Object orNull = CollectionsKt.getOrNull(list, 1);
            String obj = orNull != null ? orNull.toString() : null;
            if (obj == null) {
                obj = "";
            }
            String str = obj;
            Integer intAt2 = intAt(list, 2);
            String str2 = intAt2 != null ? map.get(Integer.valueOf(intAt2.intValue())) : null;
            Integer intAt3 = intAt(list, 3);
            int intValue2 = intAt3 != null ? intAt3.intValue() : 0;
            Integer intAt4 = intAt(list, 4);
            return new BattlePassRatingEntry(intValue, str, str2, intValue2, intAt4 != null && intAt4.intValue() == 1, i > 0 && intValue == i, BattlePassRatingPrizeStatus.Companion.fromValue(intAt(list, 5)));
        }
        return null;
    }

    private final Integer intAt(List<? extends Object> list, int i) {
        Object orNull = CollectionsKt.getOrNull(list, i);
        Number number = orNull instanceof Number ? (Number) orNull : null;
        if (number != null) {
            return Integer.valueOf(number.intValue());
        }
        return null;
    }

    private final Map<Integer, String> serverNames() {
        Pair pair;
        RodinaRatingHeader rodinaRatingHeader = this.header;
        List<List<Object>> servers = rodinaRatingHeader != null ? rodinaRatingHeader.getServers() : null;
        if (servers == null) {
            servers = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = servers.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            Object orNull = CollectionsKt.getOrNull(list, 0);
            Number number = orNull instanceof Number ? (Number) orNull : null;
            if (number != null) {
                Integer valueOf = Integer.valueOf(number.intValue());
                Object orNull2 = CollectionsKt.getOrNull(list, 1);
                String obj = orNull2 != null ? orNull2.toString() : null;
                if (obj == null) {
                    obj = "";
                }
                pair = TuplesKt.to(valueOf, obj);
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final void renderScopeTabs() {
        WinterBattlepassPinkRatingLayoutBinding winterBattlepassPinkRatingLayoutBinding = this.binding;
        boolean z = this.scope == BattlePassRatingScope.SERVER;
        CustomCardView rodinaRatingServerTab = winterBattlepassPinkRatingLayoutBinding.rodinaRatingServerTab;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingServerTab, "rodinaRatingServerTab");
        TextView rodinaRatingServerTabText = winterBattlepassPinkRatingLayoutBinding.rodinaRatingServerTabText;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingServerTabText, "rodinaRatingServerTabText");
        applyTabState(rodinaRatingServerTab, rodinaRatingServerTabText, z);
        CustomCardView rodinaRatingGlobalTab = winterBattlepassPinkRatingLayoutBinding.rodinaRatingGlobalTab;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingGlobalTab, "rodinaRatingGlobalTab");
        TextView rodinaRatingGlobalTabText = winterBattlepassPinkRatingLayoutBinding.rodinaRatingGlobalTabText;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingGlobalTabText, "rodinaRatingGlobalTabText");
        applyTabState(rodinaRatingGlobalTab, rodinaRatingGlobalTabText, !z);
        TextView rodinaRatingHeaderServer = winterBattlepassPinkRatingLayoutBinding.rodinaRatingHeaderServer;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingHeaderServer, "rodinaRatingHeaderServer");
        rodinaRatingHeaderServer.setVisibility(z ? 4 : 0);
    }

    private final void applyTabState(CustomCardView customCardView, TextView textView, boolean z) {
        customCardView.setBackground(ContextCompat.getColor(this.context, z ? R.color.winter_bp_pink_action : R.color.winter_bp_pink_rating_tab));
        textView.setTextColor(ContextCompat.getColor(this.context, z ? R.color.winter_bp_pink_text_dark : R.color.winter_bp_pink_text_light));
    }

    private final void render() {
        Integer place;
        Integer count;
        String remainingText;
        WinterBattlepassPinkRatingLayoutBinding winterBattlepassPinkRatingLayoutBinding = this.binding;
        RodinaRatingHeader rodinaRatingHeader = this.header;
        winterBattlepassPinkRatingLayoutBinding.rodinaRatingServerTabText.setText(this.serverName);
        CustomCardView rodinaRatingSummaryChip = winterBattlepassPinkRatingLayoutBinding.rodinaRatingSummaryChip;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingSummaryChip, "rodinaRatingSummaryChip");
        rodinaRatingSummaryChip.setVisibility((rodinaRatingHeader != null ? rodinaRatingHeader.getFinalDate() : null) != null ? 0 : 8);
        CustomCardView rodinaRatingRemainingChip = winterBattlepassPinkRatingLayoutBinding.rodinaRatingRemainingChip;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingRemainingChip, "rodinaRatingRemainingChip");
        rodinaRatingRemainingChip.setVisibility(rodinaRatingHeader != null ? 0 : 8);
        TextView rodinaRatingUpdatedText = winterBattlepassPinkRatingLayoutBinding.rodinaRatingUpdatedText;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingUpdatedText, "rodinaRatingUpdatedText");
        rodinaRatingUpdatedText.setVisibility((rodinaRatingHeader != null ? rodinaRatingHeader.getUpdated() : null) != null ? 0 : 8);
        if (rodinaRatingHeader != null) {
            Long finalDate = rodinaRatingHeader.getFinalDate();
            if (finalDate != null) {
                winterBattlepassPinkRatingLayoutBinding.rodinaRatingSummaryText.setText(this.context.getString(R.string.battlepass_rating_summary_date, formatDate(finalDate.longValue(), "dd.MM.yyyy HH:mm")));
            }
            TextView textView = winterBattlepassPinkRatingLayoutBinding.rodinaRatingRemainingText;
            Integer finished = rodinaRatingHeader.getFinished();
            if (finished != null && finished.intValue() == 1) {
                remainingText = this.context.getString(R.string.battlepass_rating_finished);
            } else {
                Long finalDate2 = rodinaRatingHeader.getFinalDate();
                long longValue = finalDate2 != null ? finalDate2.longValue() : 0L;
                Long now = rodinaRatingHeader.getNow();
                remainingText = remainingText(longValue - (now != null ? now.longValue() : 0L));
            }
            textView.setText(remainingText);
            Long updated = rodinaRatingHeader.getUpdated();
            if (updated != null) {
                winterBattlepassPinkRatingLayoutBinding.rodinaRatingUpdatedText.setText(this.context.getString(R.string.battlepass_rating_updated, formatDate(updated.longValue(), "HH:mm")));
            }
        }
        this.adapter.setScope(this.scope);
        this.adapter.submitList(CollectionsKt.toList(this.entries));
        TextView rodinaRatingEmptyState = winterBattlepassPinkRatingLayoutBinding.rodinaRatingEmptyState;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingEmptyState, "rodinaRatingEmptyState");
        rodinaRatingEmptyState.setVisibility(rodinaRatingHeader != null && (count = rodinaRatingHeader.getCount()) != null && count.intValue() == 0 ? 0 : 8);
        RodinaRatingMe me2 = rodinaRatingHeader != null ? rodinaRatingHeader.getMe() : null;
        int intValue = (me2 == null || (place = me2.getPlace()) == null) ? 0 : place.intValue();
        boolean z = intValue > 100;
        CustomCardView rodinaRatingOwnRow = winterBattlepassPinkRatingLayoutBinding.rodinaRatingOwnRow;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingOwnRow, "rodinaRatingOwnRow");
        rodinaRatingOwnRow.setVisibility(z ? 0 : 8);
        if (!z || me2 == null) {
            return;
        }
        WinterBattlepassPinkRatingItemBinding rodinaRatingOwnRowContent = winterBattlepassPinkRatingLayoutBinding.rodinaRatingOwnRowContent;
        Intrinsics.checkNotNullExpressionValue(rodinaRatingOwnRowContent, "rodinaRatingOwnRowContent");
        RatingRowBinder ratingRowBinder = new RatingRowBinder(rodinaRatingOwnRowContent, new BattlePassRatingPage$render$1$3(this));
        Integer levels = me2.getLevels();
        int intValue2 = levels != null ? levels.intValue() : 0;
        Integer premium = me2.getPremium();
        ratingRowBinder.bind(new BattlePassRatingEntry(intValue, "", null, intValue2, premium != null && premium.intValue() == 1, true, null, 64, null), this.scope, true);
    }

    private final String remainingText(long j) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        String string = this.context.getString(R.string.battlepass_rating_remaining, Integer.valueOf((int) TimeUnit.SECONDS.toDays(coerceAtLeast)), Integer.valueOf((int) (TimeUnit.SECONDS.toHours(coerceAtLeast) % 24)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String formatDate(long j, String str) {
        String format = new SimpleDateFormat(str, Locale.getDefault()).format(new Date(TimeUnit.SECONDS.toMillis(j)));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final void showHint(View view, CharSequence charSequence) {
        dismissHint();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.hintPopup = BattlePassHintPopupKt.showBattlePassHint(context, view, charSequence);
    }

    private final void dismissHint() {
        PopupWindow popupWindow = this.hintPopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.hintPopup = null;
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001a\u001bB!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\b2\n\u0010\u0018\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0016H\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingEntry;", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter$Holder;", "showHint", "Lkotlin/Function2;", "Landroid/view/View;", "", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "value", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "scope", "getScope", "()Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "setScope", "(Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "Holder", "DiffCallback", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class RatingAdapter extends ListAdapter<BattlePassRatingEntry, Holder> {
        private BattlePassRatingScope scope;
        private final Function2<View, CharSequence, Unit> showHint;

        public RatingAdapter(Function2<? super View, ? super CharSequence, Unit> showHint) {
            super(DiffCallback.INSTANCE);
            Intrinsics.checkNotNullParameter(showHint, "showHint");
            this.showHint = showHint;
            this.scope = BattlePassRatingScope.SERVER;
        }

        public final BattlePassRatingScope getScope() {
            return this.scope;
        }

        public final void setScope(BattlePassRatingScope value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (this.scope == value) {
                return;
            }
            this.scope = value;
            notifyDataSetChanged();
        }

        @Override
        public Holder onCreateViewHolder(ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            WinterBattlepassPinkRatingItemBinding inflate = WinterBattlepassPinkRatingItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new Holder(this, inflate);
        }

        @Override
        public void onBindViewHolder(Holder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            RatingRowBinder binder = holder.getBinder();
            BattlePassRatingEntry item = getItem(i);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            binder.bind(item, this.scope, false);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingItemBinding;", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter;Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingItemBinding;)V", "binder", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingRowBinder;", "getBinder", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingRowBinder;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public final class Holder extends RecyclerView.ViewHolder {
            private final RatingRowBinder binder;
            final RatingAdapter this$0;

            public Holder(RatingAdapter ratingAdapter, WinterBattlepassPinkRatingItemBinding binding) {
                super(binding.getRoot());
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = ratingAdapter;
                this.binder = new RatingRowBinder(binding, ratingAdapter.showHint);
            }

            public final RatingRowBinder getBinder() {
                return this.binder;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingEntry;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        private static final class DiffCallback extends DiffUtil.ItemCallback<BattlePassRatingEntry> {
            public static final DiffCallback INSTANCE = new DiffCallback();

            private DiffCallback() {
            }

            @Override
            public boolean areItemsTheSame(BattlePassRatingEntry oldItem, BattlePassRatingEntry newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return oldItem.getPlace() == newItem.getPlace() && Intrinsics.areEqual(oldItem.getNickname(), newItem.getNickname());
            }

            @Override
            public boolean areContentsTheSame(BattlePassRatingEntry oldItem, BattlePassRatingEntry newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$RatingRowBinder;", "", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingItemBinding;", "showHint", "Lkotlin/Function2;", "Landroid/view/View;", "", "", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkRatingItemBinding;Lkotlin/jvm/functions/Function2;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "bind", "entry", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingEntry;", "scope", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingScope;", "pinned", "", "prizeHint", "", "status", "Lru/mrlargha/feature/battlepassWinter2025/data/BattlePassRatingPrizeStatus;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class RatingRowBinder {
        private final WinterBattlepassPinkRatingItemBinding binding;
        private final Context context;
        private final Function2<View, CharSequence, Unit> showHint;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BattlePassRatingPrizeStatus.values().length];
                try {
                    iArr[BattlePassRatingPrizeStatus.IN_PRIZE_PLACES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BattlePassRatingPrizeStatus.PENDING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BattlePassRatingPrizeStatus.DELIVERED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public RatingRowBinder(WinterBattlepassPinkRatingItemBinding binding, Function2<? super View, ? super CharSequence, Unit> showHint) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(showHint, "showHint");
            this.binding = binding;
            this.showHint = showHint;
            this.context = binding.getRoot().getContext();
        }

        public final void bind(BattlePassRatingEntry entry, BattlePassRatingScope scope, boolean z) {
            int i;
            Integer valueOf;
            int i2;
            String nickname;
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(scope, "scope");
            final WinterBattlepassPinkRatingItemBinding winterBattlepassPinkRatingItemBinding = this.binding;
            boolean z2 = scope == BattlePassRatingScope.GLOBAL;
            FrameLayout frameLayout = winterBattlepassPinkRatingItemBinding.ratingItemRoot;
            Context context = this.context;
            if (z) {
                i = 17170445;
            } else {
                i = entry.isOwn() ? R.color.winter_bp_pink_rating_own_row : R.color.winter_bp_pink_rating_row;
            }
            frameLayout.setBackgroundColor(ContextCompat.getColor(context, i));
            View ratingItemDivider = winterBattlepassPinkRatingItemBinding.ratingItemDivider;
            Intrinsics.checkNotNullExpressionValue(ratingItemDivider, "ratingItemDivider");
            ratingItemDivider.setVisibility(!z ? 0 : 8);
            int place = entry.getPlace();
            if (place == 1) {
                valueOf = Integer.valueOf(R.color.winter_bp_pink_rating_gold);
            } else if (place == 2) {
                valueOf = Integer.valueOf(R.color.winter_bp_pink_rating_silver);
            } else {
                valueOf = place != 3 ? null : Integer.valueOf(R.color.winter_bp_pink_rating_bronze);
            }
            winterBattlepassPinkRatingItemBinding.ratingItemPlace.setText(String.valueOf(entry.getPlace()));
            CustomCardView ratingItemPlaceBadge = winterBattlepassPinkRatingItemBinding.ratingItemPlaceBadge;
            Intrinsics.checkNotNullExpressionValue(ratingItemPlaceBadge, "ratingItemPlaceBadge");
            ratingItemPlaceBadge.setVisibility(valueOf != null ? 0 : 8);
            if (valueOf != null) {
                winterBattlepassPinkRatingItemBinding.ratingItemPlaceBadge.setBorder(ContextCompat.getColor(this.context, valueOf.intValue()));
            }
            if (valueOf != null) {
                i2 = valueOf.intValue();
            } else {
                i2 = (!z2 || entry.getPlace() > 10) ? R.color.winter_bp_pink_text_light : R.color.winter_bp_pink_rating_gold;
            }
            winterBattlepassPinkRatingItemBinding.ratingItemPlace.setTextColor(ContextCompat.getColor(this.context, i2));
            TextView textView = winterBattlepassPinkRatingItemBinding.ratingItemName;
            if (z) {
                nickname = this.context.getString(R.string.battlepass_rating_you);
            } else {
                nickname = entry.getNickname();
            }
            textView.setText(nickname);
            ImageView ratingItemCrown = winterBattlepassPinkRatingItemBinding.ratingItemCrown;
            Intrinsics.checkNotNullExpressionValue(ratingItemCrown, "ratingItemCrown");
            ratingItemCrown.setVisibility(entry.getHasPremium() && !z ? 0 : 8);
            winterBattlepassPinkRatingItemBinding.ratingItemCrown.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BattlePassRatingPage.RatingRowBinder.bind$lambda$0$1(BattlePassRatingPage.RatingRowBinder.this, view);
                }
            });
            TextView textView2 = winterBattlepassPinkRatingItemBinding.ratingItemServer;
            String server = entry.getServer();
            if (server == null) {
                server = "";
            }
            textView2.setText(server);
            TextView ratingItemServer = winterBattlepassPinkRatingItemBinding.ratingItemServer;
            Intrinsics.checkNotNullExpressionValue(ratingItemServer, "ratingItemServer");
            ratingItemServer.setVisibility(!z2 || z ? 4 : 0);
            winterBattlepassPinkRatingItemBinding.ratingItemLevels.setText(String.valueOf(entry.getOpenedLevels()));
            final BattlePassRatingPrizeStatus prizeStatus = entry.getPrizeStatus();
            if (!z2 || z) {
                prizeStatus = null;
            }
            ImageView ratingItemPrizeIcon = winterBattlepassPinkRatingItemBinding.ratingItemPrizeIcon;
            Intrinsics.checkNotNullExpressionValue(ratingItemPrizeIcon, "ratingItemPrizeIcon");
            ratingItemPrizeIcon.setVisibility(prizeStatus == null ? 4 : 0);
            winterBattlepassPinkRatingItemBinding.ratingItemPrize.setOnClickListener(prizeStatus != null ? new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    BattlePassRatingPage.RatingRowBinder.bind$lambda$0$3$0(BattlePassRatingPage.RatingRowBinder.this, winterBattlepassPinkRatingItemBinding, prizeStatus, view);
                }
            } : null);
            winterBattlepassPinkRatingItemBinding.ratingItemPrize.setClickable(prizeStatus != null);
        }

        public static final void bind$lambda$0$1(RatingRowBinder ratingRowBinder, View view) {
            Function2<View, CharSequence, Unit> function2 = ratingRowBinder.showHint;
            Intrinsics.checkNotNull(view);
            String string = ratingRowBinder.context.getString(R.string.battlepass_rating_crown_hint);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function2.invoke(view, string);
        }

        public static final void bind$lambda$0$3$0(RatingRowBinder ratingRowBinder, WinterBattlepassPinkRatingItemBinding winterBattlepassPinkRatingItemBinding, BattlePassRatingPrizeStatus battlePassRatingPrizeStatus, View view) {
            Function2<View, CharSequence, Unit> function2 = ratingRowBinder.showHint;
            ImageView ratingItemPrizeIcon = winterBattlepassPinkRatingItemBinding.ratingItemPrizeIcon;
            Intrinsics.checkNotNullExpressionValue(ratingItemPrizeIcon, "ratingItemPrizeIcon");
            function2.invoke(ratingItemPrizeIcon, ratingRowBinder.prizeHint(battlePassRatingPrizeStatus));
        }

        private final String prizeHint(BattlePassRatingPrizeStatus battlePassRatingPrizeStatus) {
            int i;
            Context context = this.context;
            int i2 = WhenMappings.$EnumSwitchMapping$0[battlePassRatingPrizeStatus.ordinal()];
            if (i2 == 1) {
                i = R.string.battlepass_rating_prize_hint;
            } else if (i2 == 2) {
                i = R.string.battlepass_rating_prize_pending;
            } else if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                i = R.string.battlepass_rating_prize_delivered;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage$Companion;", "", "<init>", "()V", "MAX_ROWS", "", "GLOBAL_PRIZE_PLACES", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
