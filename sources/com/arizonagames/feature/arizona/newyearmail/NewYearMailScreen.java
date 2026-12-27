package com.arizonagames.feature.arizona.newyearmail;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyearmail.NewYearMailAction;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailEmptyPageBinding;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailFilterTabBinding;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailLetterPageBinding;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailScreenBinding;
import com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailTimerTileBinding;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCardAdapter;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateAuctionLotsAdapter;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000Ë\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00010\u0018\u0000 t2\u00020\u0001:\u0003rstB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\"H\u0016J\u0010\u00107\u001a\u0002052\u0006\u00108\u001a\u000209H\u0016J\u0018\u0010:\u001a\u0002052\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0005H\u0016J\u0010\u0010=\u001a\u0002052\u0006\u0010;\u001a\u00020\u0014H\u0002J\b\u0010>\u001a\u000205H\u0002J\b\u0010?\u001a\u000205H\u0002J\u0010\u0010@\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010A\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010B\u001a\u0002052\u0006\u0010C\u001a\u00020%H\u0002J \u0010D\u001a\u0002052\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u0005H\u0002J\b\u0010I\u001a\u00020\"H\u0002J\b\u0010J\u001a\u000205H\u0002J\b\u0010K\u001a\u000205H\u0002J\b\u0010L\u001a\u000205H\u0002J\u0010\u0010M\u001a\u0002052\u0006\u0010N\u001a\u00020\u001bH\u0002J\u0010\u0010O\u001a\u0002052\u0006\u0010N\u001a\u00020\u001bH\u0002J\u0010\u0010P\u001a\u0002052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010Q\u001a\u0002052\u0006\u0010R\u001a\u00020SH\u0002J \u0010T\u001a\u0002052\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020%2\u0006\u0010X\u001a\u00020\u0005H\u0002J \u0010Y\u001a\u0002052\u0006\u0010E\u001a\u00020F2\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u001eH\u0002J\u0010\u0010[\u001a\u0002052\u0006\u0010N\u001a\u00020\u001bH\u0002J\u0010\u0010\\\u001a\u0002052\u0006\u0010N\u001a\u00020\u001bH\u0002J\b\u0010]\u001a\u000205H\u0002J\b\u0010^\u001a\u000205H\u0002J\b\u0010_\u001a\u000205H\u0002J\b\u0010`\u001a\u00020\"H\u0002J\b\u00102\u001a\u000205H\u0002J\u0010\u0010a\u001a\u0002052\u0006\u0010b\u001a\u00020cH\u0002J\b\u0010d\u001a\u000205H\u0002J\b\u0010e\u001a\u000205H\u0002J\b\u0010f\u001a\u000205H\u0002J\b\u0010g\u001a\u000205H\u0002J\b\u0010h\u001a\u00020%H\u0002J)\u0010i\u001a\u00020\u00142\u0006\u0010j\u001a\u00020\u00052\u0012\u0010k\u001a\n\u0012\u0006\b\u0001\u0012\u00020m0l\"\u00020mH\u0002¢\u0006\u0002\u0010nJ#\u0010o\u001a\u0004\u0018\u00010\u0014*\u00020\u00142\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140qH\u0082\bR\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u0010\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0004\n\u0002\u00101R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroid/view/View;", "kotlin.jvm.PlatformType", "binding", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailScreenBinding;", "letter", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailLetterPageBinding;", "empty", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailEmptyPageBinding;", "handler", "Landroid/os/Handler;", "uiSession", "", "revision", "closedSession", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizonagames/feature/arizona/newyearmail/MailState;", "cards", "", "Lcom/arizonagames/feature/arizona/newyearmail/MailCard;", "visibleCards", "filter", "Lcom/arizonagames/feature/arizona/newyearmail/MailFilter;", "selectedKey", "selectedIndex", "actionsLocked", "", "seenIds", "", "", "keepInNew", "adapter", "Lcom/arizonagames/feature/arizona/newyearmail/ui/MailCardAdapter;", "letterBook", "Lcom/arizonagames/feature/arizona/newyearmail/MailLetterBook;", "getLetterBook", "()Lcom/arizonagames/feature/arizona/newyearmail/MailLetterBook;", "letterBook$delegate", "Lkotlin/Lazy;", "ticker", "com/arizonagames/feature/arizona/newyearmail/NewYearMailScreen$ticker$1", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailScreen$ticker$1;", "unlockActions", "Ljava/lang/Runnable;", "setVisibility", "", "visible", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "onBackendMessageHandled", "data", "subId", "onState", "rebuildCards", "render", "renderHeader", "renderStorage", "renderFilters", "nowMs", "bindTab", "tab", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailFilterTabBinding;", "tabFilter", "count", "renderList", "updateListFade", "scrollToSelected", "renderTakeAll", "renderLetter", "card", "renderLetterTimer", "renderEmpty", "renderCountdown", "delivery", "Lcom/arizonagames/feature/arizona/newyearmail/MailDelivery;", "bindTile", "tile", "Lcom/arizonagames/feature/arizona/newyearmail/databinding/NewYearMailTimerTileBinding;", "value", "plural", "setupTab", Constants.ScionAnalytics.PARAM_LABEL, "select", "markSeen", "takeSelected", "takeAll", "remind", "lockActions", "send", "action", "Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailAction;", "startTicker", "stopTicker", DonateAuctionLotsAdapter.PAYLOAD_TICK, "clearOnClose", "now", TypedValues.Custom.S_STRING, "res", "args", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "ifNotBlank", "block", "Lkotlin/Function1;", "LetterPalette", "Spawner", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearMailScreen extends SAMPUIElement {
    @Deprecated
    public static final long ACTION_LOCK_MS = 2500;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final String TAG = "NewYearMailScreen";
    @Deprecated
    public static final long TICK_MS = 1000;
    private boolean actionsLocked;
    private final MailCardAdapter adapter;
    private final NewYearMailScreenBinding binding;
    private List<MailCard> cards;
    private String closedSession;
    private final NewYearMailEmptyPageBinding empty;
    private MailFilter filter;
    private final Handler handler;
    private final Set<Long> keepInNew;
    private final NewYearMailLetterPageBinding letter;
    private final Lazy letterBook$delegate;
    private int revision;
    private final View screen;
    private final Set<Long> seenIds;
    private int selectedIndex;
    private String selectedKey;
    private MailState state;
    private final NewYearMailScreen$ticker$1 ticker;
    private String uiSession;
    private final Runnable unlockActions;
    private List<MailCard> visibleCards;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeliveryState.values().length];
            try {
                iArr[DeliveryState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeliveryState.MIDNIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeliveryState.LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeliveryState.RESTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeliveryState.FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NewYearMailScreen(final Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View screen = targetActivity.getLayoutInflater().inflate(R.layout.new_year_mail_screen, (ViewGroup) null);
        this.screen = screen;
        NewYearMailScreenBinding bind = NewYearMailScreenBinding.bind(screen);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        NewYearMailLetterPageBinding letterPage = bind.letterPage;
        Intrinsics.checkNotNullExpressionValue(letterPage, "letterPage");
        this.letter = letterPage;
        NewYearMailEmptyPageBinding emptyPage = bind.emptyPage;
        Intrinsics.checkNotNullExpressionValue(emptyPage, "emptyPage");
        this.empty = emptyPage;
        this.handler = new Handler(Looper.getMainLooper());
        this.revision = -1;
        this.cards = CollectionsKt.emptyList();
        this.visibleCards = CollectionsKt.emptyList();
        this.filter = MailFilter.ALL;
        this.seenIds = new LinkedHashSet();
        this.keepInNew = new LinkedHashSet();
        MailCardAdapter mailCardAdapter = new MailCardAdapter(new NewYearMailScreen$adapter$1(this), new NewYearMailScreen$adapter$2(this));
        this.adapter = mailCardAdapter;
        this.letterBook$delegate = LazyKt.lazy(new Function0() {
            @Override
            public final Object invoke() {
                return NewYearMailScreen.letterBook_delegate$lambda$0(targetActivity);
            }
        });
        this.ticker = new Runnable() {
            @Override
            public void run() {
                Handler handler;
                NewYearMailScreen.this.tick();
                handler = NewYearMailScreen.this.handler;
                handler.postDelayed(this, 1000L);
            }
        };
        this.unlockActions = new Runnable() {
            @Override
            public final void run() {
                NewYearMailScreen.this.actionsLocked = false;
            }
        };
        Intrinsics.checkNotNullExpressionValue(screen, "screen");
        SAMPUIElement.addViewToConstraintLayout$default(this, screen, -1, -1, false, 8, null);
        bind.rvLetters.setLayoutManager(new LinearLayoutManager(targetActivity));
        bind.rvLetters.setAdapter(mailCardAdapter);
        RecyclerView.ItemAnimator itemAnimator = bind.rvLetters.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        bind.rvLetters.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                NewYearMailScreen.this.updateListFade();
            }
        });
        bind.rvLetters.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                NewYearMailScreen.this.updateListFade();
            }
        });
        bind.btnClose.ivIcon.setImageResource(R.drawable.new_year_mail_ic_close);
        bind.btnClose.getRoot().setContentDescription(targetActivity.getString(R.string.new_year_mail_close));
        bind.btnClose.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.this.send(NewYearMailAction.Close.INSTANCE);
            }
        });
        bind.btnInfo.ivIcon.setImageResource(R.drawable.new_year_mail_ic_info);
        bind.btnInfo.getRoot().setContentDescription(targetActivity.getString(R.string.new_year_mail_info));
        bind.btnInfo.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.this.send(NewYearMailAction.Info.INSTANCE);
            }
        });
        NewYearMailFilterTabBinding tabAll = bind.tabAll;
        Intrinsics.checkNotNullExpressionValue(tabAll, "tabAll");
        setupTab(tabAll, R.string.new_year_mail_filter_all, MailFilter.ALL);
        NewYearMailFilterTabBinding tabNew = bind.tabNew;
        Intrinsics.checkNotNullExpressionValue(tabNew, "tabNew");
        setupTab(tabNew, R.string.new_year_mail_filter_new, MailFilter.NEW);
        NewYearMailFilterTabBinding tabSoon = bind.tabSoon;
        Intrinsics.checkNotNullExpressionValue(tabSoon, "tabSoon");
        setupTab(tabSoon, R.string.new_year_mail_filter_soon, MailFilter.SOON);
        bind.btnTakeAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.this.takeAll();
            }
        });
        letterPage.btnTake.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.this.takeSelected();
            }
        });
        emptyPage.btnRemind.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.this.remind();
            }
        });
        bind.garland.setTile(R.drawable.new_year_mail_garland);
    }

    private final MailLetterBook getLetterBook() {
        return (MailLetterBook) this.letterBook$delegate.getValue();
    }

    static final MailLetterBook letterBook_delegate$lambda$0(Activity activity) {
        Resources resources = activity.getResources();
        String[] stringArray = resources.getStringArray(R.array.new_year_mail_sender_nicks);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List list = ArraysKt.toList(stringArray);
        String[] stringArray2 = resources.getStringArray(R.array.new_year_mail_sender_roles);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        List list2 = ArraysKt.toList(stringArray2);
        String[] stringArray3 = resources.getStringArray(R.array.new_year_mail_sender_texts);
        Intrinsics.checkNotNullExpressionValue(stringArray3, "getStringArray(...)");
        List list3 = ArraysKt.toList(stringArray3);
        String[] stringArray4 = resources.getStringArray(R.array.new_year_mail_midnight_texts);
        Intrinsics.checkNotNullExpressionValue(stringArray4, "getStringArray(...)");
        List list4 = ArraysKt.toList(stringArray4);
        String string = resources.getString(R.string.new_year_mail_team_midnight);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new MailLetterBook(list, list2, list3, list4, string);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            this.closedSession = null;
            startTicker();
            return;
        }
        clearOnClose();
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopTicker();
        this.handler.removeCallbacks(this.unlockActions);
        super.onRemovedFromStore(reason);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBackendMessageHandled(data, i);
        if (i == 0) {
            onState(data);
        }
    }

    private final void rebuildCards() {
        MailCards mailCards = MailCards.INSTANCE;
        MailState mailState = this.state;
        List<MailLetter> letters = mailState != null ? mailState.getLetters() : null;
        if (letters == null) {
            letters = CollectionsKt.emptyList();
        }
        this.cards = mailCards.build(letters, now());
    }

    private final void render() {
        MailState mailState = this.state;
        if (mailState == null) {
            return;
        }
        long now = now();
        this.visibleCards = MailCards.INSTANCE.filter(this.cards, this.filter, now, this.keepInNew);
        MailCard pickSelection = MailCards.INSTANCE.pickSelection(this.visibleCards, this.selectedKey, this.selectedIndex);
        this.selectedKey = pickSelection != null ? pickSelection.getKey() : null;
        this.selectedIndex = pickSelection != null ? this.visibleCards.indexOf(pickSelection) : 0;
        if (pickSelection != null && pickSelection.isNew()) {
            markSeen(pickSelection);
            return;
        }
        renderHeader(mailState);
        renderStorage(mailState);
        renderFilters(now);
        renderList();
        renderTakeAll();
        if (pickSelection != null) {
            renderLetter(pickSelection);
        } else {
            renderEmpty(mailState);
        }
    }

    private final void renderHeader(MailState mailState) {
        int i;
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        int i2 = 0;
        for (MailCard mailCard : this.cards) {
            List<MailLetter> letters = mailCard.getLetters();
            if ((letters instanceof Collection) && letters.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (MailLetter mailLetter : letters) {
                    if (mailLetter.isNew() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        if (i2 > 0) {
            newYearMailScreenBinding.cardNewBadge.setBackground(Color.parseColor("#E8202A"));
            newYearMailScreenBinding.tvNewBadge.setText(getTargetActivity().getResources().getQuantityString(R.plurals.new_year_mail_new_count, i2, Integer.valueOf(i2)));
        } else {
            newYearMailScreenBinding.cardNewBadge.setBackground(Color.parseColor("#1FFFFFFF"));
            newYearMailScreenBinding.tvNewBadge.setText(R.string.new_year_mail_no_new);
        }
        MailDelivery delivery = mailState.getDelivery();
        String str = null;
        if (this.cards.isEmpty()) {
            if (delivery.getState() == DeliveryState.FINISHED) {
                str = string(R.string.new_year_mail_subtitle_finished, new Object[0]);
            } else if (delivery.getState() != DeliveryState.LOCKED) {
                if (delivery.getState() == DeliveryState.RESTING) {
                    String nextAt = delivery.getNextAt();
                    if (!StringsKt.isBlank(nextAt)) {
                        str = string(R.string.new_year_mail_subtitle_resting, nextAt);
                    }
                } else {
                    String until = delivery.getUntil();
                    if (!StringsKt.isBlank(until)) {
                        str = string(R.string.new_year_mail_subtitle_until, until);
                    }
                }
            }
        } else {
            String deadline = mailState.getDeadline();
            if (!StringsKt.isBlank(deadline)) {
                str = string(R.string.new_year_mail_subtitle_deadline, deadline);
            }
        }
        newYearMailScreenBinding.tvSubtitle.setText(str == null ? "" : str);
        TextView tvSubtitle = newYearMailScreenBinding.tvSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvSubtitle, "tvSubtitle");
        String str2 = str;
        tvSubtitle.setVisibility(str2 == null || str2.length() == 0 ? 8 : 0);
    }

    private final void renderStorage(MailState mailState) {
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        TextView textView = newYearMailScreenBinding.tvStorage;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%d / %d", Arrays.copyOf(new Object[]{Integer.valueOf(mailState.getStorageCount()), Integer.valueOf(mailState.getStorageMax())}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        newYearMailScreenBinding.tvStorage.setTextColor(mailState.getStorageCount() >= mailState.getStorageMax() ? Color.parseColor("#FF5B52") : Color.parseColor("#FFF6DF"));
        float coerceIn = RangesKt.coerceIn(mailState.getStorageCount() / mailState.getStorageMax(), 0.0f, 1.0f);
        CustomCardView storageFill = newYearMailScreenBinding.storageFill;
        Intrinsics.checkNotNullExpressionValue(storageFill, "storageFill");
        storageFill.setVisibility((coerceIn > 0.0f ? 1 : (coerceIn == 0.0f ? 0 : -1)) > 0 ? 0 : 8);
        newYearMailScreenBinding.storageFill.setPercentWidth(coerceIn);
    }

    private final void renderFilters(long j) {
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        CustomCardView filters = newYearMailScreenBinding.filters;
        Intrinsics.checkNotNullExpressionValue(filters, "filters");
        filters.setVisibility(!this.cards.isEmpty() ? 0 : 8);
        NewYearMailFilterTabBinding tabAll = newYearMailScreenBinding.tabAll;
        Intrinsics.checkNotNullExpressionValue(tabAll, "tabAll");
        bindTab(tabAll, MailFilter.ALL, MailCards.INSTANCE.count(this.cards, MailFilter.ALL, j));
        NewYearMailFilterTabBinding tabNew = newYearMailScreenBinding.tabNew;
        Intrinsics.checkNotNullExpressionValue(tabNew, "tabNew");
        bindTab(tabNew, MailFilter.NEW, MailCards.INSTANCE.count(this.cards, MailFilter.NEW, j));
        NewYearMailFilterTabBinding tabSoon = newYearMailScreenBinding.tabSoon;
        Intrinsics.checkNotNullExpressionValue(tabSoon, "tabSoon");
        bindTab(tabSoon, MailFilter.SOON, MailCards.INSTANCE.count(this.cards, MailFilter.SOON, j));
    }

    private final void bindTab(NewYearMailFilterTabBinding newYearMailFilterTabBinding, MailFilter mailFilter, int i) {
        Pair pair;
        boolean z = mailFilter == this.filter;
        newYearMailFilterTabBinding.getRoot().setBackground(z ? Color.parseColor("#FFF6DF") : 0);
        newYearMailFilterTabBinding.tvLabel.setTextColor(Color.parseColor(z ? "#172C24" : "#BFFFF6DF"));
        newYearMailFilterTabBinding.tvCount.setText(String.valueOf(i));
        if (z) {
            pair = TuplesKt.to("#1F172C24", "#172C24");
        } else {
            pair = (mailFilter != MailFilter.SOON || i <= 0) ? TuplesKt.to("#1FFFFFFF", "#FFF6DF") : TuplesKt.to("#E8202A", "#FFFFFF");
        }
        newYearMailFilterTabBinding.cardCount.setBackground(Color.parseColor((String) pair.component1()));
        newYearMailFilterTabBinding.tvCount.setTextColor(Color.parseColor((String) pair.component2()));
    }

    private final boolean renderList() {
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        this.adapter.submit(this.visibleCards, this.selectedKey);
        boolean isEmpty = this.cards.isEmpty();
        LinearLayout listEmpty = newYearMailScreenBinding.listEmpty;
        Intrinsics.checkNotNullExpressionValue(listEmpty, "listEmpty");
        listEmpty.setVisibility(isEmpty ? 0 : 8);
        TextView tvFilterEmpty = newYearMailScreenBinding.tvFilterEmpty;
        Intrinsics.checkNotNullExpressionValue(tvFilterEmpty, "tvFilterEmpty");
        tvFilterEmpty.setVisibility(!isEmpty && this.visibleCards.isEmpty() ? 0 : 8);
        RecyclerView rvLetters = newYearMailScreenBinding.rvLetters;
        Intrinsics.checkNotNullExpressionValue(rvLetters, "rvLetters");
        rvLetters.setVisibility(this.visibleCards.isEmpty() ? 8 : 0);
        return newYearMailScreenBinding.rvLetters.post(new Runnable() {
            @Override
            public final void run() {
                NewYearMailScreen.renderList$lambda$0$0(NewYearMailScreen.this);
            }
        });
    }

    public static final void renderList$lambda$0$0(NewYearMailScreen newYearMailScreen) {
        newYearMailScreen.scrollToSelected();
        newYearMailScreen.updateListFade();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateListFade() {
        /*
            r3 = this;
            com.arizonagames.feature.arizona.newyearmail.databinding.NewYearMailScreenBinding r3 = r3.binding
            ru.mrlargha.commonui.utils.ui.CustomCardView r0 = r3.listFade
            java.lang.String r1 = "listFade"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            androidx.recyclerview.widget.RecyclerView r1 = r3.rvLetters
            java.lang.String r2 = "rvLetters"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.View r1 = (android.view.View) r1
            int r1 = r1.getVisibility()
            r2 = 0
            if (r1 != 0) goto L25
            androidx.recyclerview.widget.RecyclerView r3 = r3.rvLetters
            r1 = 1
            boolean r3 = r3.canScrollVertically(r1)
            if (r3 == 0) goto L25
            goto L26
        L25:
            r1 = r2
        L26:
            if (r1 == 0) goto L29
            goto L2b
        L29:
            r2 = 8
        L2b:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyearmail.NewYearMailScreen.updateListFade():void");
    }

    private final void scrollToSelected() {
        int indexOf = this.adapter.indexOf(this.selectedKey);
        if (indexOf < 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.binding.rvLetters.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition == -1 || indexOf < findFirstCompletelyVisibleItemPosition || indexOf > findLastCompletelyVisibleItemPosition) {
            this.binding.rvLetters.scrollToPosition(indexOf);
        }
    }

    private final void renderTakeAll() {
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        int i = 0;
        for (MailCard mailCard : this.cards) {
            i += mailCard.getCount();
        }
        boolean z = i > 0;
        newYearMailScreenBinding.btnTakeAll.setEnabled(z);
        newYearMailScreenBinding.btnTakeAll.setAlpha(z ? 1.0f : 0.35f);
        newYearMailScreenBinding.tvTakeAll.setText(z ? R.string.new_year_mail_take_all : R.string.new_year_mail_nothing_to_take);
        CustomCardView cardTakeAllCount = newYearMailScreenBinding.cardTakeAllCount;
        Intrinsics.checkNotNullExpressionValue(cardTakeAllCount, "cardTakeAllCount");
        cardTakeAllCount.setVisibility(z ? 0 : 8);
        newYearMailScreenBinding.tvTakeAllCount.setText(getTargetActivity().getResources().getQuantityString(R.plurals.new_year_mail_take_all_count, i, Integer.valueOf(i)));
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderLetter(com.arizonagames.feature.arizona.newyearmail.MailCard r23) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.newyearmail.NewYearMailScreen.renderLetter(com.arizonagames.feature.arizona.newyearmail.MailCard):void");
    }

    private final void renderLetterTimer(MailCard mailCard) {
        NewYearMailLetterPageBinding newYearMailLetterPageBinding = this.letter;
        boolean isUrgent = mailCard.isUrgent(now());
        newYearMailLetterPageBinding.tvTimer.setText(string(R.string.new_year_mail_expires_in, MailTime.INSTANCE.hoursMinutes(mailCard.getExpiresAtMs() - now())));
        int parseColor = Color.parseColor(isUrgent ? "#C81C28" : "#9A5B12");
        newYearMailLetterPageBinding.tvTimer.setTextColor(parseColor);
        newYearMailLetterPageBinding.ivTimer.setColorFilter(parseColor);
        newYearMailLetterPageBinding.cardTimer.setBackground(Color.parseColor(isUrgent ? "#1FE8202A" : "#1FB06E1E"));
    }

    private final void renderEmpty(MailState mailState) {
        String string;
        FrameLayout root = this.letter.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        FrameLayout root2 = this.empty.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(0);
        NewYearMailScreenBinding newYearMailScreenBinding = this.binding;
        CustomCardView panelPaper = newYearMailScreenBinding.panelPaper;
        Intrinsics.checkNotNullExpressionValue(panelPaper, "panelPaper");
        CustomCardView.setBackground$default(panelPaper, LetterPalette.NORMAL.getPaperTop(), LetterPalette.NORMAL.getPaperBottom(), 90, null, 8, null);
        newYearMailScreenBinding.garland.setTile(R.drawable.new_year_mail_garland);
        newYearMailScreenBinding.ivFolds.setAlpha(0.25f);
        MailDelivery delivery = mailState.getDelivery();
        NewYearMailEmptyPageBinding newYearMailEmptyPageBinding = this.empty;
        boolean z = delivery.getState() == DeliveryState.RESTING;
        ImageView ivMoon = newYearMailEmptyPageBinding.ivMoon;
        Intrinsics.checkNotNullExpressionValue(ivMoon, "ivMoon");
        ivMoon.setVisibility(z ? 0 : 8);
        ImageView ivStamp = newYearMailEmptyPageBinding.ivStamp;
        Intrinsics.checkNotNullExpressionValue(ivStamp, "ivStamp");
        ivStamp.setVisibility(!z ? 0 : 8);
        LinearLayout countdown = newYearMailEmptyPageBinding.countdown;
        Intrinsics.checkNotNullExpressionValue(countdown, "countdown");
        countdown.setVisibility(z && delivery.getNextAtMs() != null ? 0 : 8);
        CustomCardView btnRemind = newYearMailEmptyPageBinding.btnRemind;
        Intrinsics.checkNotNullExpressionValue(btnRemind, "btnRemind");
        btnRemind.setVisibility(z ? 0 : 8);
        CustomCardView cardLast = newYearMailEmptyPageBinding.cardLast;
        Intrinsics.checkNotNullExpressionValue(cardLast, "cardLast");
        cardLast.setVisibility(8);
        TextView tvCaption = newYearMailEmptyPageBinding.tvCaption;
        Intrinsics.checkNotNullExpressionValue(tvCaption, "tvCaption");
        tvCaption.setVisibility(8);
        TextView tvTitle = newYearMailEmptyPageBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setVisibility(delivery.getState() != DeliveryState.LOCKED ? 0 : 8);
        int i = WhenMappings.$EnumSwitchMapping$0[delivery.getState().ordinal()];
        if (i == 1) {
            newYearMailEmptyPageBinding.tvTitle.setText(R.string.new_year_mail_on_the_way_title);
            TextView textView = newYearMailEmptyPageBinding.tvText;
            String nextAt = delivery.getNextAt();
            string = StringsKt.isBlank(nextAt) ? null : string(R.string.new_year_mail_on_the_way_text, nextAt);
            textView.setText(string != null ? string : string(R.string.new_year_mail_on_the_way_text_no_time, new Object[0]));
            CustomCardView cardLast2 = newYearMailEmptyPageBinding.cardLast;
            Intrinsics.checkNotNullExpressionValue(cardLast2, "cardLast");
            cardLast2.setVisibility(delivery.getLastReceived().length() > 0 ? 0 : 8);
            newYearMailEmptyPageBinding.tvLast.setText(string(R.string.new_year_mail_last_received, delivery.getLastReceived()));
        } else if (i == 2) {
            newYearMailEmptyPageBinding.tvTitle.setText(R.string.new_year_mail_on_the_way_title);
            TextView textView2 = newYearMailEmptyPageBinding.tvText;
            int i2 = R.string.new_year_mail_midnight_text;
            String nextAt2 = delivery.getNextAt();
            if (StringsKt.isBlank(nextAt2)) {
                nextAt2 = NewYearMailProtocol.MIDNIGHT_AT;
            }
            textView2.setText(string(i2, nextAt2));
            CustomCardView cardLast3 = newYearMailEmptyPageBinding.cardLast;
            Intrinsics.checkNotNullExpressionValue(cardLast3, "cardLast");
            cardLast3.setVisibility(delivery.getLastReceived().length() > 0 ? 0 : 8);
            newYearMailEmptyPageBinding.tvLast.setText(string(R.string.new_year_mail_last_received, delivery.getLastReceived()));
        } else if (i == 3) {
            newYearMailEmptyPageBinding.tvText.setText(R.string.new_year_mail_locked_text);
        } else if (i == 4) {
            newYearMailEmptyPageBinding.tvTitle.setText(R.string.new_year_mail_resting_title);
            newYearMailEmptyPageBinding.tvText.setText(R.string.new_year_mail_resting_text);
            TextView tvCaption2 = newYearMailEmptyPageBinding.tvCaption;
            Intrinsics.checkNotNullExpressionValue(tvCaption2, "tvCaption");
            tvCaption2.setVisibility(delivery.getNextAt().length() > 0 ? 0 : 8);
            newYearMailEmptyPageBinding.tvCaption.setText(string(R.string.new_year_mail_resting_first, delivery.getNextAt()));
            newYearMailEmptyPageBinding.tvRemind.setText(delivery.getRemind() ? R.string.new_year_mail_remind_set : R.string.new_year_mail_remind);
            newYearMailEmptyPageBinding.ivRemind.setImageResource(delivery.getRemind() ? R.drawable.new_year_mail_ic_check : R.drawable.new_year_mail_ic_bell);
            newYearMailEmptyPageBinding.btnRemind.setEnabled(!delivery.getRemind());
            newYearMailEmptyPageBinding.btnRemind.setAlpha(delivery.getRemind() ? 0.6f : 1.0f);
        } else if (i != 5) {
            throw new NoWhenBranchMatchedException();
        } else {
            newYearMailEmptyPageBinding.tvTitle.setText(R.string.new_year_mail_finished_title);
            TextView textView3 = newYearMailEmptyPageBinding.tvText;
            String deadline = mailState.getDeadline();
            string = StringsKt.isBlank(deadline) ? null : string(R.string.new_year_mail_finished_text, deadline);
            textView3.setText(string != null ? string : string(R.string.new_year_mail_finished_text_no_date, new Object[0]));
        }
        renderCountdown(delivery);
    }

    private final void renderCountdown(MailDelivery mailDelivery) {
        Long nextAtMs = mailDelivery.getNextAtMs();
        if (nextAtMs != null) {
            long longValue = nextAtMs.longValue();
            if (mailDelivery.getState() != DeliveryState.RESTING) {
                return;
            }
            Triple<Long, Long, Long> split = MailTime.INSTANCE.split(longValue - now());
            long longValue2 = split.component1().longValue();
            long longValue3 = split.component2().longValue();
            long longValue4 = split.component3().longValue();
            NewYearMailTimerTileBinding tileHours = this.empty.tileHours;
            Intrinsics.checkNotNullExpressionValue(tileHours, "tileHours");
            bindTile(tileHours, longValue2, R.plurals.new_year_mail_hours);
            NewYearMailTimerTileBinding tileMinutes = this.empty.tileMinutes;
            Intrinsics.checkNotNullExpressionValue(tileMinutes, "tileMinutes");
            bindTile(tileMinutes, longValue3, R.plurals.new_year_mail_minutes);
            NewYearMailTimerTileBinding tileSeconds = this.empty.tileSeconds;
            Intrinsics.checkNotNullExpressionValue(tileSeconds, "tileSeconds");
            bindTile(tileSeconds, longValue4, R.plurals.new_year_mail_seconds);
        }
    }

    private final void bindTile(NewYearMailTimerTileBinding newYearMailTimerTileBinding, long j, int i) {
        TextView textView = newYearMailTimerTileBinding.tvValue;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        textView.setText(format);
        newYearMailTimerTileBinding.tvUnit.setText(getTargetActivity().getResources().getQuantityString(i, (int) j));
    }

    private final void setupTab(NewYearMailFilterTabBinding newYearMailFilterTabBinding, int i, final MailFilter mailFilter) {
        newYearMailFilterTabBinding.tvLabel.setText(i);
        newYearMailFilterTabBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearMailScreen.setupTab$lambda$0(NewYearMailScreen.this, mailFilter, view);
            }
        });
    }

    static final void setupTab$lambda$0(NewYearMailScreen newYearMailScreen, MailFilter mailFilter, View view) {
        if (newYearMailScreen.filter == mailFilter) {
            return;
        }
        newYearMailScreen.filter = mailFilter;
        newYearMailScreen.keepInNew.clear();
        newYearMailScreen.selectedIndex = 0;
        newYearMailScreen.render();
    }

    public final void select(MailCard mailCard) {
        if (Intrinsics.areEqual(mailCard.getKey(), this.selectedKey)) {
            return;
        }
        this.selectedKey = mailCard.getKey();
        Iterator<MailCard> it = this.visibleCards.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getKey(), mailCard.getKey())) {
                break;
            } else {
                i++;
            }
        }
        this.selectedIndex = RangesKt.coerceAtLeast(i, 0);
        render();
    }

    private final void markSeen(MailCard mailCard) {
        Set set = CollectionsKt.toSet(mailCard.getNewIds());
        MailState mailState = this.state;
        if (mailState == null) {
            return;
        }
        List<MailLetter> letters = mailState.getLetters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(letters, 10));
        for (MailLetter mailLetter : letters) {
            if (set.contains(Long.valueOf(mailLetter.getId()))) {
                mailLetter = MailLetter.copy$default(mailLetter, 0L, null, 0, null, null, 0L, null, false, 127, null);
            }
            arrayList.add(mailLetter);
        }
        this.state = MailState.copy$default(mailState, arrayList, 0, 0, null, null, 30, null);
        Set set2 = set;
        CollectionsKt.addAll(this.seenIds, set2);
        if (this.filter == MailFilter.NEW) {
            CollectionsKt.addAll(this.keepInNew, set2);
        }
        send(new NewYearMailAction.Seen(CollectionsKt.toList(set2)));
        rebuildCards();
        render();
    }

    public final void takeSelected() {
        Object obj;
        Iterator<T> it = this.visibleCards.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((MailCard) obj).getKey(), this.selectedKey)) {
                break;
            }
        }
        MailCard mailCard = (MailCard) obj;
        if (mailCard != null && lockActions()) {
            send(new NewYearMailAction.Take(mailCard.getIds()));
        }
    }

    public final void takeAll() {
        if (this.cards.isEmpty() || !lockActions()) {
            return;
        }
        send(NewYearMailAction.TakeAll.INSTANCE);
    }

    public final void remind() {
        MailDelivery delivery;
        MailState mailState = this.state;
        if ((mailState == null || (delivery = mailState.getDelivery()) == null || !delivery.getRemind()) && lockActions()) {
            send(NewYearMailAction.Remind.INSTANCE);
        }
    }

    private final boolean lockActions() {
        if (this.actionsLocked) {
            return false;
        }
        this.actionsLocked = true;
        this.handler.removeCallbacks(this.unlockActions);
        this.handler.postDelayed(this.unlockActions, 2500L);
        return true;
    }

    private final void unlockActions() {
        this.handler.removeCallbacks(this.unlockActions);
        this.actionsLocked = false;
    }

    public final void send(NewYearMailAction newYearMailAction) {
        String str = this.uiSession;
        if (str == null) {
            return;
        }
        notifyClick(0, 0, newYearMailAction.toJson(str));
    }

    private final void startTicker() {
        this.handler.removeCallbacks(this.ticker);
        if (this.state != null) {
            this.handler.postDelayed(this.ticker, 1000L);
        }
    }

    private final void stopTicker() {
        this.handler.removeCallbacks(this.ticker);
    }

    public final void tick() {
        Object obj;
        MailState mailState = this.state;
        if (mailState == null) {
            return;
        }
        long now = now();
        List<MailCard> list = this.cards;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (MailCard mailCard : list) {
                List<MailLetter> letters = mailCard.getLetters();
                if (!(letters instanceof Collection) || !letters.isEmpty()) {
                    Iterator<T> it = letters.iterator();
                    while (it.hasNext()) {
                        if (((MailLetter) it.next()).getExpiresAtMs() <= now) {
                            rebuildCards();
                            render();
                            return;
                        }
                    }
                    continue;
                }
            }
        }
        if (this.filter == MailFilter.SOON && !Intrinsics.areEqual(MailCards.filter$default(MailCards.INSTANCE, this.cards, this.filter, now, null, 8, null), this.visibleCards)) {
            render();
            return;
        }
        this.adapter.refreshTimers();
        renderFilters(now);
        Iterator<T> it2 = this.visibleCards.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (Intrinsics.areEqual(((MailCard) obj).getKey(), this.selectedKey)) {
                break;
            }
        }
        MailCard mailCard2 = (MailCard) obj;
        if (mailCard2 != null) {
            renderLetterTimer(mailCard2);
        } else {
            renderCountdown(mailState.getDelivery());
        }
    }

    private final void clearOnClose() {
        stopTicker();
        unlockActions();
        String str = this.uiSession;
        if (str != null) {
            this.closedSession = str;
        }
        this.uiSession = null;
        this.revision = -1;
        this.state = null;
        this.cards = CollectionsKt.emptyList();
        this.visibleCards = CollectionsKt.emptyList();
        this.filter = MailFilter.ALL;
        this.selectedKey = null;
        this.selectedIndex = 0;
        this.seenIds.clear();
        this.keepInNew.clear();
        this.adapter.submit(CollectionsKt.emptyList(), null);
    }

    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    private final String string(int i, Object... objArr) {
        String string = getTargetActivity().getString(i, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final String ifNotBlank(String str, Function1<? super String, String> function1) {
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return function1.invoke(str);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BY\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013j\u0002\b\u000fj\u0002\b\u0010¨\u0006\u001d"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailScreen$LetterPalette;", "", "paperTop", "", "paperBottom", "ink", "bandTop", "bandBottom", "cellCenter", "cellEdge", "cellBorder", "badge", "question", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "NORMAL", "MIDNIGHT", "", "getPaperTop", "()I", "getPaperBottom", "getInk", "getBandTop", "getBandBottom", "getCellCenter", "getCellEdge", "getCellBorder", "getBadge", "getQuestion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class LetterPalette {
        private static final EnumEntries $ENTRIES;
        private static final LetterPalette[] $VALUES;
        private final int badge;
        private final int bandBottom;
        private final int bandTop;
        private final int cellBorder;
        private final int cellCenter;
        private final int cellEdge;
        private final int ink;
        private final int paperBottom;
        private final int paperTop;
        private final int question;
        public static final LetterPalette NORMAL = new LetterPalette("NORMAL", 0, "#FFFCF3", "#F2EDDD", "#172C24", "#F3ECDA", "#EAE0C6", "#FFF8E2", "#F1DBAA", "#DEB462", "#E8202A", "#C2913E");
        public static final LetterPalette MIDNIGHT = new LetterPalette("MIDNIGHT", 1, "#FAF4FF", "#EEE2FA", "#4A2068", "#EFE2FA", "#E2CEF5", "#FAF0FF", "#D6B0F5", "#C76DF0", "#963CD2", "#9B4FD6");

        private static final LetterPalette[] $values() {
            return new LetterPalette[]{NORMAL, MIDNIGHT};
        }

        public static EnumEntries<LetterPalette> getEntries() {
            return $ENTRIES;
        }

        public static LetterPalette valueOf(String str) {
            return (LetterPalette) Enum.valueOf(LetterPalette.class, str);
        }

        public static LetterPalette[] values() {
            return (LetterPalette[]) $VALUES.clone();
        }

        private LetterPalette(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
            this.paperTop = Color.parseColor(str2);
            this.paperBottom = Color.parseColor(str3);
            this.ink = Color.parseColor(str4);
            this.bandTop = Color.parseColor(str5);
            this.bandBottom = Color.parseColor(str6);
            this.cellCenter = Color.parseColor(str7);
            this.cellEdge = Color.parseColor(str8);
            this.cellBorder = Color.parseColor(str9);
            this.badge = Color.parseColor(str10);
            this.question = Color.parseColor(str11);
        }

        static {
            LetterPalette[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final int getPaperTop() {
            return this.paperTop;
        }

        public final int getPaperBottom() {
            return this.paperBottom;
        }

        public final int getInk() {
            return this.ink;
        }

        public final int getBandTop() {
            return this.bandTop;
        }

        public final int getBandBottom() {
            return this.bandBottom;
        }

        public final int getCellCenter() {
            return this.cellCenter;
        }

        public final int getCellEdge() {
            return this.cellEdge;
        }

        public final int getCellBorder() {
            return this.cellBorder;
        }

        public final int getBadge() {
            return this.badge;
        }

        public final int getQuestion() {
            return this.question;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_NEW_YEAR_MAIL);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new NewYearMailScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/NewYearMailScreen$Companion;", "", "<init>", "()V", "TAG", "", "TICK_MS", "", "ACTION_LOCK_MS", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void onState(String str) {
        Integer version;
        NewYearMailStateDto newYearMailStateDto = (NewYearMailStateDto) ((!MapperKt.isJsonValid(str) || Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL) || Intrinsics.areEqual(str, "{}") || str.length() == 0) ? null : MapperKt.getGson().fromJson(str, (Class<Object>) NewYearMailStateDto.class));
        if (newYearMailStateDto == null) {
            return;
        }
        if (newYearMailStateDto.getVersion() != null && ((version = newYearMailStateDto.getVersion()) == null || version.intValue() != 1)) {
            Log.w(TAG, "Unsupported state version=" + newYearMailStateDto.getVersion());
            return;
        }
        String uiSession = newYearMailStateDto.getUiSession();
        if (uiSession == null || Intrinsics.areEqual(uiSession, this.closedSession)) {
            return;
        }
        if (!Intrinsics.areEqual(uiSession, this.uiSession)) {
            this.uiSession = uiSession;
            this.revision = -1;
            this.filter = MailFilter.ALL;
            this.selectedKey = null;
            this.selectedIndex = 0;
            this.seenIds.clear();
            this.keepInNew.clear();
        }
        Integer revision = newYearMailStateDto.getRevision();
        int intValue = revision != null ? revision.intValue() : 0;
        if (intValue <= this.revision) {
            return;
        }
        this.revision = intValue;
        MailState map = MailMapper.INSTANCE.map(newYearMailStateDto, now(), getLetterBook());
        List<MailLetter> letters = map.getLetters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(letters, 10));
        for (MailLetter mailLetter : letters) {
            if (this.seenIds.contains(Long.valueOf(mailLetter.getId()))) {
                mailLetter = MailLetter.copy$default(mailLetter, 0L, null, 0, null, null, 0L, null, false, 127, null);
            }
            arrayList.add(mailLetter);
        }
        this.state = MailState.copy$default(map, arrayList, 0, 0, null, null, 30, null);
        unlockActions();
        rebuildCards();
        render();
        startTicker();
    }
}
