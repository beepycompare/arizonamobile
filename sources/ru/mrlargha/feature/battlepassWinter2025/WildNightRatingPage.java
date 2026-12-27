package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState;
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\b*\u0001F\b\u0000\u0018\u0000 p2\u00020\u0001:\u0002opB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020\bJ\u0006\u0010M\u001a\u00020\fJ\u0018\u0010N\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010O\u001a\u00020\bJ\u0006\u0010P\u001a\u00020\fJ\u0012\u0010Q\u001a\u00020\f2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010SJ\u0006\u0010T\u001a\u00020\fJ\u000e\u0010U\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020AJ3\u0010V\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010X2\b\u0010Z\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010X¢\u0006\u0002\u0010]J\u0006\u0010^\u001a\u00020\fJ\u0006\u0010_\u001a\u00020\fJ\b\u0010U\u001a\u00020\fH\u0002J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00020b0a2\u0006\u0010\u0011\u001a\u00020AH\u0002J\u0010\u0010c\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020AH\u0002J\u0018\u0010d\u001a\u00020\b2\u0006\u0010e\u001a\u00020b2\u0006\u0010f\u001a\u00020bH\u0002J\b\u0010g\u001a\u00020\fH\u0002J\u0012\u0010h\u001a\u00020i2\b\u0010R\u001a\u0004\u0018\u00010SH\u0002J\b\u0010j\u001a\u00020\fH\u0002J\b\u0010k\u001a\u00020\fH\u0002J\b\u0010l\u001a\u00020CH\u0002J\u0010\u0010m\u001a\u00020X2\u0006\u0010n\u001a\u00020CH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010RZ\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u0016\u0010!\u001a\n #*\u0004\u0018\u00010\"0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0004\n\u0002\u0010GR\u0011\u0010H\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006q"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "onScopeChanged", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", ArizonaBattlePassLeaderboardController.GLOBAL_SCOPE, "", "getOnScopeChanged", "()Lkotlin/jvm/functions/Function1;", "setOnScopeChanged", "(Lkotlin/jvm/functions/Function1;)V", "value", "onRequest", "getOnRequest", "setOnRequest", "onPrevious", "Lkotlin/Function0;", "getOnPrevious", "()Lkotlin/jvm/functions/Function0;", "setOnPrevious", "(Lkotlin/jvm/functions/Function0;)V", "onNext", "getOnNext", "setOnNext", "onRetry", "getOnRetry", "setOnRetry", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "list", "Landroidx/recyclerview/widget/RecyclerView;", "loading", "Landroid/widget/ProgressBar;", "stateText", "Landroid/widget/TextView;", "retryButton", "localTab", "globalTab", "localTabText", "globalTabText", "previous", "next", "pageText", "timerText", "frozenText", "endSeasonText", "updatedText", "pinned", "prizeImage", "Landroid/widget/ImageView;", "prizeTitle", "prizeCaption", "serverHeader", "adapter", "Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$WildNightRatingAdapter;", "handler", "Landroid/os/Handler;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardState;", "countdownEnd", "", "countdownFrozen", "countdownRunnable", "ru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$countdownRunnable$1", "Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$countdownRunnable$1;", "view", "getView", "()Landroid/view/View;", "setVisible", "visible", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "selectScope", "request", "setLoading", "setError", "error", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "setEmpty", "render", "bindPrize", "title", "", "image", "itemID", "", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "clear", "dispose", "buildRows", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;", "renderPinned", "isViewerRow", "row", "viewer", "renderScope", "errorText", "", "renderCountdown", "scheduleCountdown", "nowSeconds", "formatDate", "seconds", "WildNightRatingAdapter", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightRatingPage {
    @Deprecated
    public static final long COUNTDOWN_REFRESH_MILLIS = 30000;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int GLOBAL_PRIZE_PLACES = 10;
    @Deprecated
    public static final int MAX_TOP_ROWS = 100;
    @Deprecated
    public static final int PAGE_SIZE = 20;
    private final WildNightRatingAdapter adapter;
    private final Context context;
    private long countdownEnd;
    private boolean countdownFrozen;
    private final WildNightRatingPage$countdownRunnable$1 countdownRunnable;
    private final TextView endSeasonText;
    private final TextView frozenText;
    private boolean global;
    private final View globalTab;
    private final TextView globalTabText;
    private final Handler handler;
    private final RecyclerView list;
    private final ProgressBar loading;
    private final View localTab;
    private final TextView localTabText;
    private final View next;
    private Function0<Unit> onNext;
    private Function0<Unit> onPrevious;
    private Function0<Unit> onRetry;
    private Function1<? super Boolean, Unit> onScopeChanged;
    private final TextView pageText;
    private final View pinned;
    private final View previous;
    private final TextView prizeCaption;
    private final ImageView prizeImage;
    private final TextView prizeTitle;
    private final View retryButton;
    private final View root;
    private final View serverHeader;
    private ArizonaLeaderboardState state;
    private final TextView stateText;
    private final TextView timerText;
    private final TextView updatedText;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArizonaLeaderboardError.values().length];
            try {
                iArr[ArizonaLeaderboardError.ACCESS_DENIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArizonaLeaderboardError.NOT_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WildNightRatingPage(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        this.onScopeChanged = new Function1() {
            @Override
            public final Object invoke(Object obj) {
                Unit unit;
                ((Boolean) obj).booleanValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.onPrevious = new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.onNext = new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        this.onRetry = new Function0() {
            @Override
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        };
        Context context = root.getContext();
        this.context = context;
        View findViewById = root.findViewById(R.id.wild_night_rating_list);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        this.list = recyclerView;
        View findViewById2 = root.findViewById(R.id.wild_night_rating_loading);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.loading = (ProgressBar) findViewById2;
        View findViewById3 = root.findViewById(R.id.wild_night_rating_state);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.stateText = (TextView) findViewById3;
        View findViewById4 = root.findViewById(R.id.wild_night_rating_retry);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.retryButton = findViewById4;
        View findViewById5 = root.findViewById(R.id.wild_night_rating_local_button);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.localTab = findViewById5;
        View findViewById6 = root.findViewById(R.id.wild_night_rating_global_button);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.globalTab = findViewById6;
        View findViewById7 = root.findViewById(R.id.wild_night_rating_local_text);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.localTabText = (TextView) findViewById7;
        View findViewById8 = root.findViewById(R.id.wild_night_rating_global_text);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.globalTabText = (TextView) findViewById8;
        View findViewById9 = root.findViewById(R.id.wild_night_rating_previous);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        this.previous = findViewById9;
        View findViewById10 = root.findViewById(R.id.wild_night_rating_next);
        Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
        this.next = findViewById10;
        View findViewById11 = root.findViewById(R.id.wild_night_rating_page_text);
        Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
        this.pageText = (TextView) findViewById11;
        View findViewById12 = root.findViewById(R.id.wild_night_rating_timer);
        Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
        this.timerText = (TextView) findViewById12;
        View findViewById13 = root.findViewById(R.id.wild_night_rating_frozen_state);
        Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(...)");
        this.frozenText = (TextView) findViewById13;
        View findViewById14 = root.findViewById(R.id.wild_night_rating_end_season);
        Intrinsics.checkNotNullExpressionValue(findViewById14, "findViewById(...)");
        this.endSeasonText = (TextView) findViewById14;
        View findViewById15 = root.findViewById(R.id.wild_night_rating_updated);
        Intrinsics.checkNotNullExpressionValue(findViewById15, "findViewById(...)");
        this.updatedText = (TextView) findViewById15;
        View findViewById16 = root.findViewById(R.id.wild_night_rating_pinned);
        Intrinsics.checkNotNullExpressionValue(findViewById16, "findViewById(...)");
        this.pinned = findViewById16;
        View findViewById17 = root.findViewById(R.id.wild_night_rating_prize_image);
        Intrinsics.checkNotNullExpressionValue(findViewById17, "findViewById(...)");
        this.prizeImage = (ImageView) findViewById17;
        View findViewById18 = root.findViewById(R.id.wild_night_rating_prize_title);
        Intrinsics.checkNotNullExpressionValue(findViewById18, "findViewById(...)");
        this.prizeTitle = (TextView) findViewById18;
        View findViewById19 = root.findViewById(R.id.wild_night_rating_prize_caption);
        Intrinsics.checkNotNullExpressionValue(findViewById19, "findViewById(...)");
        this.prizeCaption = (TextView) findViewById19;
        View findViewById20 = root.findViewById(R.id.wild_night_rating_server_header);
        Intrinsics.checkNotNullExpressionValue(findViewById20, "findViewById(...)");
        this.serverHeader = findViewById20;
        WildNightRatingAdapter wildNightRatingAdapter = new WildNightRatingAdapter();
        this.adapter = wildNightRatingAdapter;
        this.handler = new Handler(Looper.getMainLooper());
        this.state = new ArizonaLeaderboardState(null, null, 0, 0, 0L, 0L, false, null, false, false, null, null, false, false, 16383, null);
        this.countdownRunnable = new Runnable() {
            @Override
            public void run() {
                View view;
                long j;
                long nowSeconds;
                boolean z;
                Handler handler;
                WildNightRatingPage.this.renderCountdown();
                view = WildNightRatingPage.this.root;
                if (view.getVisibility() == 0) {
                    j = WildNightRatingPage.this.countdownEnd;
                    nowSeconds = WildNightRatingPage.this.nowSeconds();
                    if (j > nowSeconds) {
                        z = WildNightRatingPage.this.countdownFrozen;
                        if (z) {
                            return;
                        }
                        handler = WildNightRatingPage.this.handler;
                        handler.postDelayed(this, 30000L);
                    }
                }
            }
        };
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(wildNightRatingAdapter);
        findViewById5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WildNightRatingPage.this.selectScope(false, true);
            }
        });
        findViewById6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WildNightRatingPage.this.selectScope(true, true);
            }
        });
        findViewById9.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WildNightRatingPage._init_$lambda$2(WildNightRatingPage.this, view);
            }
        });
        findViewById10.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WildNightRatingPage._init_$lambda$3(WildNightRatingPage.this, view);
            }
        });
        findViewById4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WildNightRatingPage.this.onRetry.invoke();
            }
        });
        renderScope();
        render();
    }

    public final Function1<Boolean, Unit> getOnScopeChanged() {
        return this.onScopeChanged;
    }

    public final void setOnScopeChanged(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onScopeChanged = function1;
    }

    public final Function1<Boolean, Unit> getOnRequest() {
        return this.onScopeChanged;
    }

    public final void setOnRequest(Function1<? super Boolean, Unit> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.onScopeChanged = value;
    }

    public final Function0<Unit> getOnPrevious() {
        return this.onPrevious;
    }

    public final void setOnPrevious(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onPrevious = function0;
    }

    public final Function0<Unit> getOnNext() {
        return this.onNext;
    }

    public final void setOnNext(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onNext = function0;
    }

    public final Function0<Unit> getOnRetry() {
        return this.onRetry;
    }

    public final void setOnRetry(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onRetry = function0;
    }

    static final void _init_$lambda$2(WildNightRatingPage wildNightRatingPage, View view) {
        if (wildNightRatingPage.previous.isEnabled()) {
            wildNightRatingPage.onPrevious.invoke();
        }
    }

    static final void _init_$lambda$3(WildNightRatingPage wildNightRatingPage, View view) {
        if (wildNightRatingPage.next.isEnabled()) {
            wildNightRatingPage.onNext.invoke();
        }
    }

    public final View getView() {
        return this.root;
    }

    public final void setVisible(boolean z) {
        this.root.setVisibility(z ? 0 : 8);
        if (z) {
            renderCountdown();
            scheduleCountdown();
            return;
        }
        this.handler.removeCallbacks(this.countdownRunnable);
    }

    public final void open() {
        setVisible(true);
        this.onScopeChanged.invoke(Boolean.valueOf(this.global));
    }

    public static void selectScope$default(WildNightRatingPage wildNightRatingPage, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        wildNightRatingPage.selectScope(z, z2);
    }

    public final void selectScope(boolean z, boolean z2) {
        if (this.global == z) {
            if (z2) {
                this.onScopeChanged.invoke(Boolean.valueOf(z));
                return;
            }
            return;
        }
        this.global = z;
        renderScope();
        if (z2) {
            this.onScopeChanged.invoke(Boolean.valueOf(z));
        }
    }

    public final void setLoading() {
        this.state = ArizonaLeaderboardState.copy$default(this.state, null, null, 0, 0, 0L, 0L, false, null, false, true, null, ArizonaLeaderboardReadiness.LOADING, false, false, 12799, null);
        render();
    }

    public static void setError$default(WildNightRatingPage wildNightRatingPage, ArizonaLeaderboardError arizonaLeaderboardError, int i, Object obj) {
        if ((i & 1) != 0) {
            arizonaLeaderboardError = ArizonaLeaderboardError.SERVER;
        }
        wildNightRatingPage.setError(arizonaLeaderboardError);
    }

    public final void setError(ArizonaLeaderboardError arizonaLeaderboardError) {
        this.state = ArizonaLeaderboardState.copy$default(this.state, null, null, 0, 0, 0L, 0L, false, null, false, false, arizonaLeaderboardError, ArizonaLeaderboardReadiness.ERROR, false, false, 12799, null);
        render();
    }

    public final void setEmpty() {
        this.state = ArizonaLeaderboardState.copy$default(this.state, CollectionsKt.emptyList(), null, 0, 0, 0L, 0L, false, null, false, false, null, ArizonaLeaderboardReadiness.EMPTY, false, false, 12792, null);
        render();
    }

    public final void render(ArizonaLeaderboardState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        this.global = value.isGlobal();
        renderScope();
        render();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindPrize(java.lang.String r5, java.lang.String r6, java.lang.Integer r7, java.lang.String r8) {
        /*
            r4 = this;
            android.widget.TextView r0 = r4.prizeTitle
            java.lang.String r1 = "getString(...)"
            r2 = 0
            if (r5 == 0) goto L17
            r3 = r5
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r3 = kotlin.text.StringsKt.isBlank(r3)
            if (r3 != 0) goto L11
            goto L12
        L11:
            r5 = r2
        L12:
            if (r5 == 0) goto L17
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            goto L24
        L17:
            android.content.Context r5 = r4.context
            int r3 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_rating_page_super_default_title
            java.lang.String r5 = r5.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
        L24:
            r0.setText(r5)
            android.widget.TextView r5 = r4.prizeCaption
            if (r8 == 0) goto L3b
            r0 = r8
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L35
            goto L36
        L35:
            r8 = r2
        L36:
            if (r8 == 0) goto L3b
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            goto L48
        L3b:
            android.content.Context r8 = r4.context
            int r0 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_rating_page_prize_caption
            java.lang.String r8 = r8.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
        L48:
            r5.setText(r8)
            if (r6 == 0) goto L5d
            r5 = r6
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            if (r5 != 0) goto L57
            goto L58
        L57:
            r6 = r2
        L58:
            if (r6 != 0) goto L5b
            goto L5d
        L5b:
            r2 = r6
            goto L74
        L5d:
            if (r7 == 0) goto L74
            r5 = r7
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 <= 0) goto L69
            goto L6a
        L69:
            r7 = r2
        L6a:
            if (r7 == 0) goto L74
            int r5 = r7.intValue()
            java.lang.String r2 = java.lang.String.valueOf(r5)
        L74:
            java.lang.String r5 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaBattlePassContractKt.arizonaBattlePassImageUrl(r2)
            com.squareup.picasso.Picasso r6 = com.squareup.picasso.Picasso.get()
            java.lang.String r7 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            com.squareup.picasso.RequestCreator r5 = ru.mrlargha.commonui.utils.PicassoLoadSafeKt.loadSafe(r6, r5)
            int r6 = ru.mrlargha.feature.battlepassWinter2025.R.drawable.wild_night_premium_reward_case
            com.squareup.picasso.RequestCreator r5 = r5.placeholder(r6)
            int r6 = ru.mrlargha.feature.battlepassWinter2025.R.drawable.wild_night_premium_reward_case
            com.squareup.picasso.RequestCreator r5 = r5.error(r6)
            android.widget.ImageView r4 = r4.prizeImage
            r5.into(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage.bindPrize(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String):void");
    }

    public final void clear() {
        this.handler.removeCallbacks(this.countdownRunnable);
        this.adapter.submit(CollectionsKt.emptyList(), this.global);
        this.state = new ArizonaLeaderboardState(null, null, 0, 0, 0L, 0L, false, null, this.global, false, null, null, false, false, 16127, null);
        render();
    }

    public final void dispose() {
        this.handler.removeCallbacksAndMessages(null);
        this.list.setAdapter(null);
    }

    private final void render() {
        renderScope();
        this.countdownEnd = this.state.getEndSeason();
        this.countdownFrozen = this.state.getFrozen();
        renderCountdown();
        boolean z = true;
        this.updatedText.setVisibility((this.state.getUpdatedAt() > 0L ? 1 : (this.state.getUpdatedAt() == 0L ? 0 : -1)) > 0 ? 0 : 8);
        if (this.state.getUpdatedAt() > 0) {
            this.updatedText.setText(this.context.getString(R.string.wild_night_rating_page_updated, formatDate(this.state.getUpdatedAt())));
        }
        this.endSeasonText.setVisibility((this.state.getEndSeason() > 0L ? 1 : (this.state.getEndSeason() == 0L ? 0 : -1)) > 0 ? 0 : 8);
        if (this.state.getEndSeason() > 0) {
            this.endSeasonText.setText(this.context.getString(R.string.wild_night_rating_page_end_season, new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(new Date(this.state.getEndSeason() * 1000))));
        }
        this.pageText.setText(this.context.getString(R.string.wild_night_rating_page_counter, Integer.valueOf((this.state.getOffset() / 20) + 1), Integer.valueOf(RangesKt.coerceAtLeast((this.state.getTotal() + 19) / 20, 1))));
        this.previous.setEnabled(this.state.getHasPrevious() && !this.state.getLoading());
        View view = this.next;
        if (!this.state.getHasNext() || this.state.getLoading()) {
            z = false;
        }
        view.setEnabled(z);
        View view2 = this.previous;
        view2.setAlpha(view2.isEnabled() ? 1.0f : 0.45f);
        View view3 = this.next;
        view3.setAlpha(view3.isEnabled() ? 1.0f : 0.45f);
        renderPinned(this.state);
        if (!this.state.getLoading() && this.state.getReadiness() != ArizonaLeaderboardReadiness.LOADING) {
            if (this.state.getError() == null && this.state.getReadiness() != ArizonaLeaderboardReadiness.ERROR) {
                if (this.state.getReadiness() != ArizonaLeaderboardReadiness.WAITING_FOR_SESSION && this.state.getReadiness() != ArizonaLeaderboardReadiness.WAITING_FOR_SEASON) {
                    if (this.state.getRows().isEmpty() && this.state.getViewer() == null) {
                        this.list.setVisibility(8);
                        this.loading.setVisibility(8);
                        this.stateText.setVisibility(0);
                        this.retryButton.setVisibility(8);
                        this.stateText.setText(this.context.getString(R.string.wild_night_rating_page_empty));
                    } else {
                        this.list.setVisibility(0);
                        this.loading.setVisibility(8);
                        this.stateText.setVisibility(8);
                        this.retryButton.setVisibility(8);
                        this.adapter.submit(buildRows(this.state), this.global);
                    }
                } else {
                    this.list.setVisibility(8);
                    this.loading.setVisibility(8);
                    this.stateText.setVisibility(0);
                    this.retryButton.setVisibility(8);
                    this.stateText.setText(this.context.getString(R.string.wild_night_rating_page_loading));
                }
            } else {
                this.list.setVisibility(8);
                this.loading.setVisibility(8);
                this.stateText.setVisibility(0);
                this.retryButton.setVisibility(0);
                this.stateText.setText(errorText(this.state.getError()));
            }
        } else {
            this.list.setVisibility(8);
            this.loading.setVisibility(0);
            this.stateText.setVisibility(8);
            this.retryButton.setVisibility(8);
        }
        scheduleCountdown();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow> buildRows(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState r16) {
        /*
            r15 = this;
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r0 = r16.getViewer()
            java.util.List r1 = r16.getRows()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r1.next()
            r4 = r3
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r4 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow) r4
            int r4 = r4.getRank()
            r5 = 1
            if (r5 > r4) goto L15
            r5 = 101(0x65, float:1.42E-43)
            if (r4 >= r5) goto L15
            r2.add(r3)
            goto L15
        L31:
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r3)
            r1.<init>(r3)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r2 = r2.iterator()
        L46:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L85
            java.lang.Object r3 = r2.next()
            r4 = r3
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r4 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow) r4
            if (r0 == 0) goto L81
            boolean r3 = r15.isViewerRow(r4, r0)
            if (r3 == 0) goto L81
            java.lang.String r3 = r4.getServerName()
            if (r3 == 0) goto L6e
            r5 = r3
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)
            if (r5 != 0) goto L6b
            goto L6c
        L6b:
            r3 = 0
        L6c:
            if (r3 != 0) goto L72
        L6e:
            java.lang.String r3 = r16.getServerName()
        L72:
            r9 = r3
            r13 = 175(0xaf, float:2.45E-43)
            r14 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 1
            r12 = 0
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r4 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow.copy$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L81:
            r1.add(r4)
            goto L46
        L85:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage.buildRows(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState):java.util.List");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderPinned(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState r13) {
        /*
            r12 = this;
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r0 = r13.getViewer()
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness r1 = r13.getReadiness()
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness r2 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardReadiness.READY
            r3 = 0
            if (r1 != r2) goto L25
            boolean r1 = r13.getLoading()
            if (r1 != 0) goto L25
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardError r1 = r13.getError()
            if (r1 != 0) goto L25
            if (r0 == 0) goto L25
            int r1 = r0.getRank()
            r2 = 100
            if (r1 <= r2) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = r3
        L26:
            android.view.View r2 = r12.pinned
            if (r1 == 0) goto L2b
            goto L2d
        L2b:
            r3 = 8
        L2d:
            r2.setVisibility(r3)
            if (r1 == 0) goto L67
            if (r0 != 0) goto L35
            goto L67
        L35:
            ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage$WildNightRatingAdapter$Holder r11 = new ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage$WildNightRatingAdapter$Holder
            android.view.View r1 = r12.pinned
            r11.<init>(r1)
            java.lang.String r1 = r0.getServerName()
            if (r1 == 0) goto L4f
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            if (r2 != 0) goto L4c
            goto L4d
        L4c:
            r1 = 0
        L4d:
            if (r1 != 0) goto L53
        L4f:
            java.lang.String r1 = r13.getServerName()
        L53:
            r5 = r1
            r9 = 175(0xaf, float:2.45E-43)
            r10 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 1
            r8 = 0
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow r13 = ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardRow.copy$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r12 = r12.global
            r11.bind(r13, r12)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage.renderPinned(ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLeaderboardState):void");
    }

    private final boolean isViewerRow(ArizonaLeaderboardRow arizonaLeaderboardRow, ArizonaLeaderboardRow arizonaLeaderboardRow2) {
        if (arizonaLeaderboardRow2.getAccountId() <= 0 || arizonaLeaderboardRow.getAccountId() != arizonaLeaderboardRow2.getAccountId()) {
            return arizonaLeaderboardRow2.getRank() > 0 && arizonaLeaderboardRow.getRank() == arizonaLeaderboardRow2.getRank();
        }
        return true;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderScope() {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightRatingPage.renderScope():void");
    }

    private final CharSequence errorText(ArizonaLeaderboardError arizonaLeaderboardError) {
        int i = arizonaLeaderboardError == null ? -1 : WhenMappings.$EnumSwitchMapping$0[arizonaLeaderboardError.ordinal()];
        if (i == 1) {
            String string = this.context.getString(R.string.wild_night_rating_page_access_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        Context context = this.context;
        if (i == 2) {
            String string2 = context.getString(R.string.wild_night_rating_page_not_ready);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.wild_night_rating_page_error);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void renderCountdown() {
        this.frozenText.setVisibility(this.countdownFrozen ? 0 : 8);
        if (this.countdownFrozen) {
            this.frozenText.setText(this.context.getString(R.string.wild_night_rating_page_frozen));
            this.timerText.setVisibility(8);
            return;
        }
        long coerceAtLeast = RangesKt.coerceAtLeast(this.countdownEnd - nowSeconds(), 0L);
        if (this.countdownEnd <= 0 || coerceAtLeast == 0) {
            this.timerText.setVisibility(8);
            this.frozenText.setVisibility((this.countdownEnd > 0L ? 1 : (this.countdownEnd == 0L ? 0 : -1)) > 0 ? 0 : 8);
            if (this.countdownEnd > 0) {
                this.frozenText.setText(this.context.getString(R.string.wild_night_rating_page_waiting));
                return;
            }
            return;
        }
        this.frozenText.setVisibility(8);
        this.timerText.setVisibility(0);
        this.timerText.setText(this.context.getString(R.string.wild_night_rating_page_remaining, Integer.valueOf((int) TimeUnit.SECONDS.toDays(coerceAtLeast)), Integer.valueOf((int) (TimeUnit.SECONDS.toHours(coerceAtLeast) % 24))));
    }

    private final void scheduleCountdown() {
        this.handler.removeCallbacks(this.countdownRunnable);
        if (this.root.getVisibility() != 0 || this.countdownEnd <= nowSeconds() || this.countdownFrozen) {
            return;
        }
        this.handler.postDelayed(this.countdownRunnable, 30000L);
    }

    public final long nowSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    private final String formatDate(long j) {
        String format = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date(j * 1000));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$WildNightRatingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$WildNightRatingAdapter$Holder;", "<init>", "()V", "items", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;", ArizonaBattlePassLeaderboardController.GLOBAL_SCOPE, "", "submit", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", "position", "Holder", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class WildNightRatingAdapter extends RecyclerView.Adapter<Holder> {
        private boolean global;
        private List<ArizonaLeaderboardRow> items = CollectionsKt.emptyList();

        public final void submit(List<ArizonaLeaderboardRow> items, boolean z) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.global = z;
            notifyDataSetChanged();
        }

        @Override
        public Holder onCreateViewHolder(ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.wild_night_rating_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new Holder(inflate);
        }

        @Override
        public int getItemCount() {
            return this.items.size();
        }

        @Override
        public void onBindViewHolder(Holder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.items.get(i), this.global);
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$WildNightRatingAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "place", "Landroid/widget/TextView;", "medal", "Landroid/widget/ImageView;", "name", "server", "levels", "prize", "awarded", "bind", "", FishingGameProtocol.CATCH_TYPE_ITEM, "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardRow;", ArizonaBattlePassLeaderboardController.GLOBAL_SCOPE, "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Holder extends RecyclerView.ViewHolder {
            private final View awarded;
            private final TextView levels;
            private final ImageView medal;
            private final TextView name;
            private final TextView place;
            private final View prize;
            private final TextView server;

            public Holder(View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View findViewById = itemView.findViewById(R.id.wild_night_rating_item_place);
                Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
                this.place = (TextView) findViewById;
                View findViewById2 = itemView.findViewById(R.id.wild_night_rating_item_medal);
                Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
                this.medal = (ImageView) findViewById2;
                View findViewById3 = itemView.findViewById(R.id.wild_night_rating_item_name);
                Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
                this.name = (TextView) findViewById3;
                View findViewById4 = itemView.findViewById(R.id.wild_night_rating_item_server);
                Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
                this.server = (TextView) findViewById4;
                View findViewById5 = itemView.findViewById(R.id.wild_night_rating_item_levels);
                Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
                this.levels = (TextView) findViewById5;
                View findViewById6 = itemView.findViewById(R.id.wild_night_rating_item_prize);
                Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
                this.prize = findViewById6;
                View findViewById7 = itemView.findViewById(R.id.wild_night_rating_item_awarded);
                Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
                this.awarded = findViewById7;
            }

            public final void bind(ArizonaLeaderboardRow item, boolean z) {
                Integer valueOf;
                String nickname;
                int i;
                int rank;
                Intrinsics.checkNotNullParameter(item, "item");
                Context context = this.itemView.getContext();
                boolean isViewer = item.isViewer();
                boolean z2 = true;
                boolean z3 = z && 1 <= (rank = item.getRank()) && rank < 11;
                int rank2 = item.getRank();
                if (rank2 == 1) {
                    valueOf = Integer.valueOf(R.drawable.wild_night_rating_medal_gold);
                } else if (rank2 == 2) {
                    valueOf = Integer.valueOf(R.drawable.wild_night_rating_medal_silver);
                } else {
                    valueOf = rank2 != 3 ? null : Integer.valueOf(R.drawable.wild_night_rating_medal_bronze);
                }
                if (valueOf != null) {
                    this.medal.setImageResource(valueOf.intValue());
                }
                this.medal.setVisibility(valueOf != null ? 0 : 8);
                this.place.setVisibility(valueOf == null ? 0 : 8);
                this.place.setText(String.valueOf(item.getRank()));
                this.place.setTextColor(ContextCompat.getColor(context, isViewer ? R.color.wild_night_gold : R.color.wild_night_rating_rank));
                TextView textView = this.name;
                if (isViewer) {
                    nickname = context.getString(R.string.wild_night_rating_page_name_you, item.getNickname(), context.getString(R.string.wild_night_rating_page_you));
                } else {
                    nickname = item.getNickname();
                }
                textView.setText(nickname);
                int color = ContextCompat.getColor(context, isViewer ? R.color.wild_night_gold : R.color.wild_night_text);
                this.name.setTextColor(color);
                TextView textView2 = this.server;
                String serverName = item.getServerName();
                if (serverName == null) {
                    serverName = "";
                }
                textView2.setText(serverName);
                this.server.setVisibility(z ? 0 : 4);
                this.server.setTextColor(color);
                this.levels.setText(String.valueOf(item.getTotalLevels()));
                this.levels.setTextColor(color);
                this.prize.setVisibility(z3 ? 0 : 8);
                View view = this.awarded;
                if (!z3 || !item.getPrizeAwarded()) {
                    z2 = false;
                }
                view.setVisibility(z2 ? 0 : 8);
                View view2 = this.itemView;
                CustomCardView customCardView = view2 instanceof CustomCardView ? (CustomCardView) view2 : null;
                if (customCardView != null) {
                    if (isViewer) {
                        i = R.color.wild_night_rating_own;
                    } else if (z3) {
                        i = R.color.wild_night_rating_top_ten;
                    } else {
                        i = R.color.wild_night_rating_row;
                    }
                    customCardView.setBackground(ContextCompat.getColor(context, i));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage$Companion;", "", "<init>", "()V", "PAGE_SIZE", "", "MAX_TOP_ROWS", "GLOBAL_PRIZE_PLACES", "COUNTDOWN_REFRESH_MILLIS", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
