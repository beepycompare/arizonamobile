package ru.mrlargha.event;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.elements.authorization.presentation.InterfaceController;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.TimeConverterKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
import ru.mrlargha.commonui.utils.ui.LazyBitmapDrawable;
import ru.mrlargha.event.adapters.ActivitiesAdapter;
import ru.mrlargha.event.adapters.AwardsAdapter;
import ru.mrlargha.event.adapters.QuestAdapter;
import ru.mrlargha.event.adapters.RatingAdapter;
import ru.mrlargha.event.adapters.ShopAdapter;
import ru.mrlargha.event.adapters.TradersAdapter;
import ru.mrlargha.event.data.ActivitiesInfo;
import ru.mrlargha.event.data.ActivityData;
import ru.mrlargha.event.data.AwardItemData;
import ru.mrlargha.event.data.CountedItem;
import ru.mrlargha.event.data.EasterItem;
import ru.mrlargha.event.data.EventData;
import ru.mrlargha.event.data.MainInfo;
import ru.mrlargha.event.data.QuestData;
import ru.mrlargha.event.data.RatingData;
import ru.mrlargha.event.data.ShipData;
import ru.mrlargha.event.data.ShopItem;
import ru.mrlargha.event.data.ShopResult;
import ru.mrlargha.event.data.TraderData;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
import ru.mrlargha.feature.event.R;
import ru.mrlargha.feature.event.databinding.EventEventsItemBinding;
import ru.mrlargha.feature.event.databinding.EventMainResultScreenBinding;
import ru.mrlargha.feature.event.databinding.EventMainScreenBinding;
import ru.mrlargha.feature.event.databinding.EventPriseItemEventBinding;
import ru.mrlargha.feature.event.databinding.EventScreenBinding;
import ru.mrlargha.feature.event.databinding.EventShipScreenBinding;
import ru.mrlargha.feature.event.databinding.EventShipUpgradeItemBinding;
import ru.mrlargha.feature.event.databinding.EventShopSceenBinding;
import ru.mrlargha.feature.event.databinding.EventTopbarBinding;
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u008d\u00012\u00020\u00012\u00020\u0002:\b\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u000209H\u0016J\u0010\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020?H\u0016J\u0018\u0010@\u001a\u0002092\u0006\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u00020\u0006H\u0016J\u0010\u0010C\u001a\u0002092\u0006\u0010A\u001a\u00020DH\u0002J\u0016\u0010E\u001a\u0002092\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001eH\u0002J\u0010\u0010H\u001a\u0002092\u0006\u0010I\u001a\u00020-H\u0002J \u0010J\u001a\u0002092\u0006\u0010K\u001a\u00020L2\u0006\u0010A\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0006H\u0002J\u0016\u0010O\u001a\u0002092\f\u0010F\u001a\b\u0012\u0004\u0012\u00020P0\u001eH\u0002J\u0010\u0010Q\u001a\u0002092\u0006\u0010F\u001a\u00020!H\u0002J\u0010\u0010R\u001a\u00020-2\u0006\u0010S\u001a\u00020TH\u0002J\u0016\u0010U\u001a\u0002092\f\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\u001eH\u0002J\u0010\u0010X\u001a\u0002092\u0006\u0010F\u001a\u00020YH\u0002J\u0010\u0010Z\u001a\u0002092\u0006\u0010F\u001a\u00020YH\u0002J\u0016\u0010[\u001a\u0002092\f\u0010F\u001a\b\u0012\u0004\u0012\u00020%0\u001eH\u0002J\u0016\u0010\\\u001a\u0002092\f\u0010F\u001a\b\u0012\u0004\u0012\u00020%0\u001eH\u0002J\u0013\u0010]\u001a\r\u0012\t\u0012\u00070^¢\u0006\u0002\b_0\u001eH\u0002J\u0014\u0010`\u001a\u00020%*\u00020%2\u0006\u0010a\u001a\u00020%H\u0002J\u0016\u0010b\u001a\u0002092\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0002J\u0016\u0010d\u001a\u0002092\f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0010\u0010f\u001a\u0002092\u0006\u0010g\u001a\u00020\u0006H\u0002J\u0018\u0010h\u001a\u0002092\u0006\u0010i\u001a\u00020^2\u0006\u0010j\u001a\u00020%H\u0002J\u0018\u0010k\u001a\u0002092\u0006\u0010l\u001a\u00020m2\u0006\u0010j\u001a\u00020%H\u0002J\u0019\u0010n\u001a\u0004\u0018\u00010\u00062\b\u0010o\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0002\u0010pJ\u0010\u0010q\u001a\u00020\u00062\u0006\u0010r\u001a\u00020\u0006H\u0002J\u0010\u0010s\u001a\u00020-2\u0006\u0010t\u001a\u00020\u0006H\u0002J\u0010\u0010u\u001a\u0002092\u0006\u0010F\u001a\u00020vH\u0002J\u000e\u0010w\u001a\u00020-2\u0006\u0010t\u001a\u00020\u0006J\u0018\u0010x\u001a\u0002092\u0006\u0010i\u001a\u00020y2\u0006\u0010z\u001a\u00020{H\u0002J\b\u0010|\u001a\u000209H\u0002J\b\u0010}\u001a\u000209H\u0002J\b\u0010~\u001a\u000209H\u0002J\u0010\u0010\u007f\u001a\u0002092\u0006\u0010j\u001a\u00020PH\u0002J\u0011\u0010\u0080\u0001\u001a\u0002092\u0006\u0010j\u001a\u00020WH\u0002J\u001a\u0010\u0081\u0001\u001a\u0002092\u0007\u0010\u0082\u0001\u001a\u00020-2\u0006\u0010i\u001a\u00020\nH\u0002J\t\u0010\u0083\u0001\u001a\u000209H\u0002J\t\u0010\u0084\u0001\u001a\u000209H\u0002J\t\u0010\u0085\u0001\u001a\u000209H\u0002J\t\u0010\u0086\u0001\u001a\u000209H\u0002J\u0019\u0010\u0087\u0001\u001a\u0002092\u000e\b\u0001\u0010\u0088\u0001\u001a\u00020\u0006:\u0003\b\u0089\u0001H\u0002J\u0013\u0010\u008a\u0001\u001a\u0002092\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0002R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0091\u0001"}, d2 = {"Lru/mrlargha/event/EventScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "Lru/mrlargha/commonui/elements/authorization/presentation/InterfaceController;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroid/view/View;", "kotlin.jvm.PlatformType", "binding", "Lru/mrlargha/feature/event/databinding/EventScreenBinding;", "textSelectedColor", "doneColor", "questAdapter", "Lru/mrlargha/event/adapters/QuestAdapter;", "shopAdapter", "Lru/mrlargha/event/adapters/ShopAdapter;", "levelItemsAdapter", "Lru/mrlargha/event/adapters/AwardsAdapter;", "tradersAdapter", "Lru/mrlargha/event/adapters/TradersAdapter;", "activitiesAdapter", "Lru/mrlargha/event/adapters/ActivitiesAdapter;", "timersList", "", "Landroid/os/CountDownTimer;", "_bpUsualData", "", "Lru/mrlargha/event/data/AwardItemData;", "battlePassInfo", "Lru/mrlargha/event/data/MainInfo;", "eventPosition", "", "eventsById", "Lru/mrlargha/event/data/EventData;", "eventTimers", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "shownBackground", "ratingAdapter", "Lru/mrlargha/event/adapters/RatingAdapter;", ImagesContract.URL, "", "getUrl", "()Ljava/lang/String;", "client", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "getClient", "()Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/event/EventApi;", "passApi", "Lru/mrlargha/event/EventPassApi;", "setVisible", "", "visible", "", "onEnterHiddenCache", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "onBackendMessageHandled", "data", "subId", "setShipInfo", "Lru/mrlargha/event/data/ShipData;", "setRatingInfo", "info", "Lru/mrlargha/event/data/RatingData;", "setRatingTime", AshInspectionProtocol.REASON_TIME, "setShipUpgrade", "elementBinding", "Lru/mrlargha/feature/event/databinding/EventShipUpgradeItemBinding;", "Lru/mrlargha/event/data/ShipData$ShipComponent;", "stage", "setListQuest", "Lru/mrlargha/event/data/QuestData;", "setMainPageInfo", "remainingTimeText", "timestampEnd", "", "setShopInfo", "items", "Lru/mrlargha/event/data/ShopItem;", "setShopResult", "Lru/mrlargha/event/data/ShopResult;", "setMainResult", "setListEvent", "updateListEvent", "eventViews", "Lru/mrlargha/feature/event/databinding/EventEventsItemBinding;", "Lkotlin/jvm/internal/EnhancedNullability;", "mergedWith", "update", "updateBpAwards", "awardsStatusList", "updateLevelItems", "pairList", "onClaimItem", "position", "setEvent", "view", FishingGameProtocol.CATCH_TYPE_ITEM, "bindEventButton", "button", "Landroid/widget/TextView;", "eventArt", "image", "(Ljava/lang/String;)Ljava/lang/Integer;", "eventArtByPosition", FirebaseAnalytics.Param.INDEX, "formatClock", "seconds", "setActivities", "Lru/mrlargha/event/data/ActivitiesInfo;", "formatSeconds", "setPriseItem", "Lru/mrlargha/feature/event/databinding/EventPriseItemEventBinding;", "prise", "Lru/mrlargha/event/data/EasterItem;", "stopVideo", "releasePlayer", "setVideo", "onTaskItemClick", "onShopItemClick", "onPriseInfo", "text", "setupAdapters", "clearAdapters", "clearTimers", "setupNavigation", "showBackground", "resId", "Landroidx/annotation/DrawableRes;", "navigateTo", "nav", "Lru/mrlargha/event/EventScreen$Navigation;", "Companion", "EasterBites", "Navigation", "Spawner", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EventScreen extends SAMPUIElement implements InterfaceController {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final long DAY_MILLIS = 86400000;
    private List<AwardItemData> _bpUsualData;
    private final ActivitiesAdapter activitiesAdapter;
    private final EventApi api;
    private MainInfo battlePassInfo;
    private final EventScreenBinding binding;
    private final ArizonaRetrofit client;
    private final int doneColor;
    private final Map<Integer, Integer> eventPosition;
    private final Map<Integer, CountDownTimer> eventTimers;
    private final Map<Integer, EventData> eventsById;
    private final AwardsAdapter levelItemsAdapter;
    private final EventPassApi passApi;
    private ExoPlayer player;
    private final QuestAdapter questAdapter;
    private final RatingAdapter ratingAdapter;
    private final View screen;
    private final ShopAdapter shopAdapter;
    private int shownBackground;
    private final int textSelectedColor;
    private final List<CountDownTimer> timersList;
    private final TradersAdapter tradersAdapter;
    private final String url;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Navigation.values().length];
            try {
                iArr[Navigation.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Navigation.Task.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Navigation.Events.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Navigation.Activities.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Navigation.Traders.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Navigation.Shop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Navigation.Video.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void setEvent$lambda$0$3(View view) {
    }

    static final void setupNavigation$lambda$0(View view) {
    }

    public EventScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        String str;
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View screen = targetActivity.getLayoutInflater().inflate(R.layout.event_screen, (ViewGroup) null);
        this.screen = screen;
        EventScreenBinding bind = EventScreenBinding.bind(screen);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        Activity activity = targetActivity;
        this.textSelectedColor = ContextCompat.getColor(activity, R.color.event_tab_selected_text);
        int color = ContextCompat.getColor(activity, R.color.event_done);
        this.doneColor = color;
        this.questAdapter = new QuestAdapter(color, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return EventScreen.questAdapter$lambda$0(EventScreen.this, (QuestData) obj);
            }
        }, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return EventScreen.questAdapter$lambda$1(EventScreen.this, (String) obj, (View) obj2);
            }
        });
        this.shopAdapter = new ShopAdapter(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return EventScreen.shopAdapter$lambda$0(EventScreen.this, (ShopItem) obj);
            }
        });
        this.levelItemsAdapter = new AwardsAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return EventScreen.levelItemsAdapter$lambda$0(EventScreen.this, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
        this.tradersAdapter = new TradersAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return EventScreen.tradersAdapter$lambda$0(EventScreen.this, (String) obj, (View) obj2);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return EventScreen.tradersAdapter$lambda$1(EventScreen.this, (TraderData) obj);
            }
        });
        this.activitiesAdapter = new ActivitiesAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return EventScreen.activitiesAdapter$lambda$0(EventScreen.this, (String) obj, (View) obj2);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return EventScreen.activitiesAdapter$lambda$1(EventScreen.this, (ActivityData) obj);
            }
        });
        this.timersList = new ArrayList();
        this._bpUsualData = CollectionsKt.emptyList();
        this.eventPosition = new LinkedHashMap();
        this.eventsById = new LinkedHashMap();
        this.eventTimers = new LinkedHashMap();
        this.ratingAdapter = new RatingAdapter();
        if (UtilsKt.isArizonaType()) {
            str = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "systems/battlepass/easter-2026/";
        } else {
            str = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "systems/battlepass/";
        }
        String str2 = str;
        this.url = str2;
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(targetActivity, i);
        this.client = arizonaRetrofit;
        this.api = (EventApi) ArizonaRetrofit.create$default(arizonaRetrofit, EventApi.class, false, str2, null, 10, null);
        this.passApi = (EventPassApi) ArizonaRetrofit.create$default(arizonaRetrofit, EventPassApi.class, false, null, null, 14, null);
        Intrinsics.checkNotNullExpressionValue(screen, "screen");
        SAMPUIElement.addViewToConstraintLayout$default(this, screen, -1, -1, false, 8, null);
        setupNavigation();
        setupAdapters();
    }

    @Override
    public void onRemovedFromAuthorizationFlow() {
        super.onRemovedFromAuthorizationFlow();
    }

    static final Unit questAdapter$lambda$0(EventScreen eventScreen, QuestData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        eventScreen.onTaskItemClick(it);
        return Unit.INSTANCE;
    }

    static final Unit questAdapter$lambda$1(EventScreen eventScreen, String text, View view) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(view, "view");
        eventScreen.onPriseInfo(text, view);
        return Unit.INSTANCE;
    }

    static final Unit shopAdapter$lambda$0(EventScreen eventScreen, ShopItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        eventScreen.onShopItemClick(it);
        return Unit.INSTANCE;
    }

    static final Unit levelItemsAdapter$lambda$0(EventScreen eventScreen, boolean z, int i) {
        eventScreen.onClaimItem(i);
        return Unit.INSTANCE;
    }

    static final Unit tradersAdapter$lambda$0(EventScreen eventScreen, String text, View view) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(view, "view");
        eventScreen.onPriseInfo(text, view);
        return Unit.INSTANCE;
    }

    static final Unit tradersAdapter$lambda$1(EventScreen eventScreen, TraderData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SAMPUIElement.notifyClick$default(eventScreen, it.getId(), 13, null, 4, null);
        return Unit.INSTANCE;
    }

    static final Unit activitiesAdapter$lambda$0(EventScreen eventScreen, String text, View view) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(view, "view");
        eventScreen.onPriseInfo(text, view);
        return Unit.INSTANCE;
    }

    static final Unit activitiesAdapter$lambda$1(EventScreen eventScreen, ActivityData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SAMPUIElement.notifyClick$default(eventScreen, it.getId(), 12, null, 4, null);
        return Unit.INSTANCE;
    }

    public final String getUrl() {
        return this.url;
    }

    public final ArizonaRetrofit getClient() {
        return this.client;
    }

    @Override
    public void setVisible(boolean z) {
        stopVideo();
        if (!z) {
            clearAdapters();
            clearTimers();
        }
        this.binding.getRoot().setVisibility(z ? 0 : 8);
        this.binding.getRoot().setVisibility(z ? 0 : 8);
    }

    @Override
    public void onEnterHiddenCache() {
        stopVideo();
        clearAdapters();
        clearTimers();
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        stopVideo();
        clearAdapters();
        clearTimers();
        CoroutineScopeKt.cancel$default(this.client.getScope(), null, 1, null);
        super.onRemovedFromStore(reason);
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        switch (i) {
            case 0:
                Integer intOrNull = StringsKt.toIntOrNull(data);
                int intValue = intOrNull != null ? intOrNull.intValue() : 1;
                if (intValue == EasterBites.Main.getValue()) {
                    navigateTo(Navigation.Main);
                    return;
                } else if (intValue == EasterBites.Task.getValue()) {
                    navigateTo(Navigation.Task);
                    return;
                } else if (intValue == EasterBites.Shop.getValue()) {
                    navigateTo(Navigation.Shop);
                    return;
                } else if (intValue == EasterBites.Event.getValue()) {
                    navigateTo(Navigation.Events);
                    return;
                } else if (intValue == EasterBites.Activities.getValue()) {
                    navigateTo(Navigation.Activities);
                    return;
                } else if (intValue == EasterBites.Traders.getValue()) {
                    navigateTo(Navigation.Traders);
                    return;
                } else {
                    return;
                }
            case 1:
                setListQuest(MapperKt.toListModel(data, QuestData.class));
                return;
            case 2:
                setListEvent(MapperKt.toListModel(data, EventData.class));
                return;
            case 3:
                updateListEvent(CollectionsKt.listOf(MapperKt.toModel(data, EventData.class)));
                return;
            case 4:
                this.questAdapter.putItem((QuestData) MapperKt.toModel(data, QuestData.class));
                return;
            case 5:
                setMainPageInfo((MainInfo) MapperKt.toModel(data, MainInfo.class));
                return;
            case 6:
                if (UtilsKt.isArizonaType()) {
                    setActivities((ActivitiesInfo) MapperKt.toModel(data, ActivitiesInfo.class));
                    return;
                } else {
                    setMainResult((ShopResult) MapperKt.toModel(data, ShopResult.class));
                    return;
                }
            case 7:
                if (UtilsKt.isArizonaType()) {
                    this.tradersAdapter.addAllItems(MapperKt.toListModel(data, TraderData.class));
                    return;
                } else {
                    setShopResult((ShopResult) MapperKt.toModel(data, ShopResult.class));
                    return;
                }
            case 8:
                if (MapperKt.isJsonValid(data)) {
                    JsonArray asJsonArray = ((JsonElement) MapperKt.getGson().fromJson(data, (Class<Object>) JsonElement.class)).getAsJsonArray();
                    Intrinsics.checkNotNull(asJsonArray);
                    JsonArray<JsonElement> jsonArray = asJsonArray;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
                    for (JsonElement jsonElement : jsonArray) {
                        arrayList2.add(MapperKt.getGson().fromJson(jsonElement, (Class<Object>) ShopItem.class));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = CollectionsKt.emptyList();
                }
                setShopInfo(arrayList);
                return;
            case 9:
                this.binding.topElements.moneyText.setText(data);
                return;
            case 10:
                setShipInfo((ShipData) MapperKt.toModel(data, ShipData.class));
                return;
            case 11:
                setRatingInfo(MapperKt.toListModel(data, RatingData.class));
                return;
            case 12:
                setRatingTime(data);
                return;
            default:
                return;
        }
    }

    private final void setShipInfo(ShipData shipData) {
        EventShipScreenBinding eventShipScreenBinding = this.binding.ship;
        eventShipScreenBinding.progressBar.setPercentWidth(shipData.getExp() / shipData.getMaxExp());
        eventShipScreenBinding.currentExp.setText(String.valueOf(shipData.getExp()));
        eventShipScreenBinding.maxExp.setText(String.valueOf(shipData.getMaxExp()));
        eventShipScreenBinding.level.setText(getTargetActivity().getString(R.string.event_level, new Object[]{Integer.valueOf(shipData.getLevel())}));
        eventShipScreenBinding.upgrade1.getRoot().setVisibility(8);
        eventShipScreenBinding.upgrade2.getRoot().setVisibility(8);
        eventShipScreenBinding.upgrade3.getRoot().setVisibility(8);
        eventShipScreenBinding.upgrade4.getRoot().setVisibility(8);
        ShipData.ShipComponent shipComponent = (ShipData.ShipComponent) CollectionsKt.getOrNull(shipData.getComponents(), 0);
        if (shipComponent != null) {
            eventShipScreenBinding.upgrade1.getRoot().setVisibility(0);
            EventShipUpgradeItemBinding upgrade1 = eventShipScreenBinding.upgrade1;
            Intrinsics.checkNotNullExpressionValue(upgrade1, "upgrade1");
            setShipUpgrade(upgrade1, shipComponent, shipData.getStage());
        }
        ShipData.ShipComponent shipComponent2 = (ShipData.ShipComponent) CollectionsKt.getOrNull(shipData.getComponents(), 1);
        if (shipComponent2 != null) {
            eventShipScreenBinding.upgrade2.getRoot().setVisibility(0);
            EventShipUpgradeItemBinding upgrade2 = eventShipScreenBinding.upgrade2;
            Intrinsics.checkNotNullExpressionValue(upgrade2, "upgrade2");
            setShipUpgrade(upgrade2, shipComponent2, shipData.getStage());
        }
        ShipData.ShipComponent shipComponent3 = (ShipData.ShipComponent) CollectionsKt.getOrNull(shipData.getComponents(), 2);
        if (shipComponent3 != null) {
            eventShipScreenBinding.upgrade3.getRoot().setVisibility(0);
            EventShipUpgradeItemBinding upgrade3 = eventShipScreenBinding.upgrade3;
            Intrinsics.checkNotNullExpressionValue(upgrade3, "upgrade3");
            setShipUpgrade(upgrade3, shipComponent3, shipData.getStage());
        }
        ShipData.ShipComponent shipComponent4 = (ShipData.ShipComponent) CollectionsKt.getOrNull(shipData.getComponents(), 3);
        if (shipComponent4 != null) {
            eventShipScreenBinding.upgrade4.getRoot().setVisibility(0);
            EventShipUpgradeItemBinding upgrade32 = eventShipScreenBinding.upgrade3;
            Intrinsics.checkNotNullExpressionValue(upgrade32, "upgrade3");
            setShipUpgrade(upgrade32, shipComponent4, shipData.getStage());
        }
    }

    private final void setRatingInfo(List<RatingData> list) {
        this.ratingAdapter.addAllItems(list);
    }

    private final void setRatingTime(String str) {
        Integer intOrNull = StringsKt.toIntOrNull(str);
        int intValue = intOrNull != null ? intOrNull.intValue() : 0;
        EventScreenBinding eventScreenBinding = this.binding;
        if (intValue > 0) {
            eventScreenBinding.rating.time.setVisibility(0);
            this.binding.rating.timedesc.setVisibility(0);
            this.binding.rating.time.setText(UtilKt.formatDurationLocalized$default(getTargetActivity(), Integer.parseInt(str), false, 4, null));
            return;
        }
        eventScreenBinding.rating.time.setVisibility(8);
        this.binding.rating.timedesc.setVisibility(8);
    }

    private final void setShipUpgrade(EventShipUpgradeItemBinding eventShipUpgradeItemBinding, final ShipData.ShipComponent shipComponent, int i) {
        int i2;
        eventShipUpgradeItemBinding.text.setText(shipComponent.getTitle());
        eventShipUpgradeItemBinding.buttonText.setText(String.valueOf(shipComponent.getPrice()));
        eventShipUpgradeItemBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setShipUpgrade$lambda$0$0(EventScreen.this, shipComponent, view);
            }
        });
        String image = shipComponent.getImage();
        int hashCode = image.hashCode();
        if (hashCode == -1326217028) {
            if (image.equals("dollar")) {
                i2 = R.drawable.event_dollar;
            }
            i2 = R.drawable.event_coin;
        } else if (hashCode == -522905897) {
            if (image.equals("az_coin")) {
                i2 = ru.mrlargha.commonui.R.drawable.ic_az_coins;
            }
            i2 = R.drawable.event_coin;
        } else {
            if (hashCode == 108864568 && image.equals("ruble")) {
                i2 = UtilsKt.isArizonaType() ? R.drawable.event_dollar : R.drawable.event_ruble;
            }
            i2 = R.drawable.event_coin;
        }
        eventShipUpgradeItemBinding.currency.setImageResource(i2);
    }

    public static final void setShipUpgrade$lambda$0$0(EventScreen eventScreen, ShipData.ShipComponent shipComponent, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, shipComponent.getId(), 6, null, 4, null);
    }

    private final void setListQuest(List<QuestData> list) {
        this.questAdapter.addAllItems(list);
    }

    private final void setMainPageInfo(MainInfo mainInfo) {
        this.battlePassInfo = mainInfo;
        updateBpAwards(mainInfo.getAvailableToReceive());
        EventMainScreenBinding eventMainScreenBinding = this.binding.main;
        eventMainScreenBinding.levelPassText.setText(String.valueOf(mainInfo.getLevel()));
        TextView textView = eventMainScreenBinding.mainExperienceText;
        int exp = mainInfo.getExp();
        textView.setText(exp + " / " + mainInfo.getMaxExp());
        eventMainScreenBinding.progressExperience.setMax(mainInfo.getMaxExp());
        eventMainScreenBinding.progressExperience.setProgress(mainInfo.getExp());
        eventMainScreenBinding.remainingTimeTextMain.setText(remainingTimeText(mainInfo.getTimestampEnd()));
    }

    private final String remainingTimeText(long j) {
        int currentTimeMillis = (int) (((1000 * j) - System.currentTimeMillis()) / 86400000);
        if (currentTimeMillis > 0) {
            String quantityString = getTargetActivity().getResources().getQuantityString(R.plurals.event_days_left, currentTimeMillis, Integer.valueOf(currentTimeMillis));
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        return TimeConverterKt.mainPageTimeConvert(j);
    }

    private final void setShopInfo(List<ShopItem> list) {
        this.shopAdapter.clearList();
        this.shopAdapter.addAllItems(list);
    }

    private final void setShopResult(ShopResult shopResult) {
        EventShopSceenBinding eventShopSceenBinding = this.binding.shop;
        eventShopSceenBinding.result.setVisibility(0);
        eventShopSceenBinding.rvItems.setVisibility(8);
        eventShopSceenBinding.awardName.setText(shopResult.getName());
        eventShopSceenBinding.tvDescription.setText(shopResult.getCaption());
        if (UtilsKt.isArizonaType()) {
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            String projectResourceUrl$default = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
            PicassoLoadSafeKt.loadSafe(picasso, projectResourceUrl$default + "/systems/battlepass/easter-2026/" + shopResult.getImage() + ".webp").into(eventShopSceenBinding.ivAward);
        } else {
            Picasso picasso2 = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso2, "get(...)");
            String projectResourceUrl$default2 = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
            PicassoLoadSafeKt.loadSafe(picasso2, projectResourceUrl$default2 + "/systems/battlepass/items/" + shopResult.getImage() + ".webp").into(eventShopSceenBinding.ivAward);
        }
        eventShopSceenBinding.count.setText(getTargetActivity().getString(R.string.event_count_amount, new Object[]{Integer.valueOf(shopResult.getCount())}));
    }

    private final void setMainResult(ShopResult shopResult) {
        EventMainResultScreenBinding eventMainResultScreenBinding = this.binding.resultMain;
        eventMainResultScreenBinding.getRoot().setVisibility(0);
        eventMainResultScreenBinding.awardName.setText(shopResult.getName());
        eventMainResultScreenBinding.tvDescription.setText(shopResult.getCaption());
        if (UtilsKt.isArizonaType()) {
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            String projectResourceUrl$default = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
            PicassoLoadSafeKt.loadSafe(picasso, projectResourceUrl$default + "/systems/battlepass/easter-2026/" + shopResult.getImage() + ".webp").into(eventMainResultScreenBinding.ivAward);
        } else {
            Picasso picasso2 = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso2, "get(...)");
            String projectResourceUrl$default2 = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
            PicassoLoadSafeKt.loadSafe(picasso2, projectResourceUrl$default2 + "/systems/battlepass/items/" + shopResult.getImage() + ".webp").into(eventMainResultScreenBinding.ivAward);
        }
        eventMainResultScreenBinding.count.setText(getTargetActivity().getString(R.string.event_count_amount, new Object[]{Integer.valueOf(shopResult.getCount())}));
    }

    private final void setListEvent(List<EventData> list) {
        for (CountDownTimer countDownTimer : this.eventTimers.values()) {
            countDownTimer.cancel();
        }
        this.eventTimers.clear();
        this.eventsById.clear();
        this.eventPosition.clear();
        int i = 0;
        for (Object obj : eventViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EventEventsItemBinding eventEventsItemBinding = (EventEventsItemBinding) obj;
            EventData eventData = (EventData) CollectionsKt.getOrNull(list, i);
            eventEventsItemBinding.getRoot().setVisibility(eventData != null ? 0 : 4);
            if (eventData != null) {
                this.eventsById.put(Integer.valueOf(eventData.getId()), eventData);
                this.eventPosition.put(Integer.valueOf(eventData.getId()), Integer.valueOf(i));
                Intrinsics.checkNotNull(eventEventsItemBinding);
                setEvent(eventEventsItemBinding, eventData);
            }
            i = i2;
        }
    }

    private final void updateListEvent(List<EventData> list) {
        EventData eventData;
        for (EventData eventData2 : list) {
            Integer num = this.eventPosition.get(Integer.valueOf(eventData2.getId()));
            if (num != null) {
                int intValue = num.intValue();
                EventData eventData3 = this.eventsById.get(Integer.valueOf(eventData2.getId()));
                if (eventData3 == null || (eventData = mergedWith(eventData3, eventData2)) == null) {
                    eventData = eventData2;
                }
                this.eventsById.put(Integer.valueOf(eventData2.getId()), eventData);
                EventEventsItemBinding eventEventsItemBinding = eventViews().get(intValue);
                Intrinsics.checkNotNullExpressionValue(eventEventsItemBinding, "get(...)");
                setEvent(eventEventsItemBinding, eventData);
            }
        }
    }

    private final List<EventEventsItemBinding> eventViews() {
        return CollectionsKt.listOf((Object[]) new EventEventsItemBinding[]{this.binding.events.event1, this.binding.events.event2, this.binding.events.event3});
    }

    private final EventData mergedWith(EventData eventData, EventData eventData2) {
        String name = eventData2.getName();
        if (name == null) {
            name = eventData.getName();
        }
        String str = name;
        String description = eventData2.getDescription();
        if (description == null) {
            description = eventData.getDescription();
        }
        String str2 = description;
        CountedItem attempts = eventData2.getAttempts();
        if (attempts == null) {
            attempts = eventData.getAttempts();
        }
        CountedItem countedItem = attempts;
        CountedItem players = eventData2.getPlayers();
        if (players == null) {
            players = eventData.getPlayers();
        }
        CountedItem countedItem2 = players;
        List<EasterItem> items = eventData2.getItems();
        if (items == null) {
            items = eventData.getItems();
        }
        List<EasterItem> list = items;
        String buttonType = eventData2.getButtonType();
        if (buttonType == null) {
            buttonType = eventData.getButtonType();
        }
        String str3 = buttonType;
        String image = eventData2.getImage();
        if (image == null) {
            image = eventData.getImage();
        }
        String str4 = image;
        String error = eventData2.getError();
        if (error == null) {
            error = eventData.getError();
        }
        String str5 = error;
        String timer = eventData2.getTimer();
        if (timer == null) {
            timer = eventData.getTimer();
        }
        return EventData.copy$default(eventData, 0, str, str2, countedItem, countedItem2, list, str3, str4, str5, timer, 1, null);
    }

    private final void updateBpAwards(List<Integer> list) {
        BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), Dispatchers.getIO(), null, new EventScreen$updateBpAwards$1(this, list, null), 2, null);
    }

    public final void updateLevelItems(List<AwardItemData> list) {
        MainInfo mainInfo = this.battlePassInfo;
        this.levelItemsAdapter.setData(list, mainInfo != null ? mainInfo.getLevel() : 0, (mainInfo == null || mainInfo.getMaxExp() <= 0) ? 0.0f : mainInfo.getExp() / mainInfo.getMaxExp());
    }

    private final void onClaimItem(int i) {
        SAMPUIElement.notifyClick$default(this, i, 5, null, 4, null);
    }

    private final void setEvent(final EventEventsItemBinding eventEventsItemBinding, EventData eventData) {
        Integer intOrNull;
        TextView textView = eventEventsItemBinding.tvEventName;
        String name = eventData.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        TextView textView2 = eventEventsItemBinding.tvEventDescription;
        String description = eventData.getDescription();
        textView2.setText(description != null ? description : "");
        TextView btnJoin = eventEventsItemBinding.btnJoin;
        Intrinsics.checkNotNullExpressionValue(btnJoin, "btnJoin");
        bindEventButton(btnJoin, eventData);
        eventEventsItemBinding.attempsContainer.setVisibility(eventData.getAttempts() != null ? 0 : 8);
        CountedItem attempts = eventData.getAttempts();
        if (attempts != null) {
            eventEventsItemBinding.tvAttemptsAvailable.setText(String.valueOf(attempts.getCurrent()));
        }
        eventEventsItemBinding.playersContainer.setVisibility(eventData.getPlayers() != null ? 0 : 8);
        CountedItem players = eventData.getPlayers();
        if (players != null) {
            eventEventsItemBinding.tvParticipants.setText(players.getMax() > 0 ? players.getCurrent() + " / " + players.getMax() : String.valueOf(players.getCurrent()));
        }
        Iterator it = CollectionsKt.listOf((Object[]) new EventPriseItemEventBinding[]{eventEventsItemBinding.item1, eventEventsItemBinding.item2, eventEventsItemBinding.item3}).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EventPriseItemEventBinding eventPriseItemEventBinding = (EventPriseItemEventBinding) next;
            List<EasterItem> items = eventData.getItems();
            EasterItem easterItem = items != null ? (EasterItem) CollectionsKt.getOrNull(items, i) : null;
            eventPriseItemEventBinding.getRoot().setVisibility(easterItem != null ? 0 : 4);
            if (easterItem != null) {
                Intrinsics.checkNotNull(eventPriseItemEventBinding);
                setPriseItem(eventPriseItemEventBinding, easterItem);
            }
            i = i2;
        }
        CountDownTimer remove = this.eventTimers.remove(Integer.valueOf(eventData.getId()));
        if (remove != null) {
            remove.cancel();
        }
        eventEventsItemBinding.errorOverlay.setVisibility(8);
        eventEventsItemBinding.errorOverlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setEvent$lambda$0$3(view);
            }
        });
        String timer = eventData.getTimer();
        int intValue = (timer == null || (intOrNull = StringsKt.toIntOrNull(timer)) == null) ? 0 : intOrNull.intValue();
        if (intValue > 0) {
            eventEventsItemBinding.errorOverlay.setVisibility(0);
            eventEventsItemBinding.tvErrorText.setText(getTargetActivity().getString(R.string.event_available_in, new Object[]{formatClock(intValue)}));
            Map<Integer, CountDownTimer> map = this.eventTimers;
            Integer valueOf = Integer.valueOf(eventData.getId());
            final long j = intValue * 1000;
            ?? r0 = new CountDownTimer(j) {
                @Override
                public void onTick(long j2) {
                    Activity targetActivity;
                    String formatClock;
                    TextView textView3 = EventEventsItemBinding.this.tvErrorText;
                    targetActivity = this.getTargetActivity();
                    int i3 = R.string.event_available_in;
                    formatClock = this.formatClock((int) (j2 / 1000));
                    textView3.setText(targetActivity.getString(i3, new Object[]{formatClock}));
                }

                @Override
                public void onFinish() {
                    EventEventsItemBinding.this.errorOverlay.setVisibility(8);
                }
            };
            r0.start();
            map.put(valueOf, r0);
        }
        String error = eventData.getError();
        if (error != null) {
            if (StringsKt.isBlank(error)) {
                error = null;
            }
            if (error != null) {
                eventEventsItemBinding.errorOverlay.setVisibility(0);
                eventEventsItemBinding.tvErrorText.setText(error);
            }
        }
        if (UtilsKt.isArizonaType()) {
            Integer eventArt = eventArt(eventData.getImage());
            eventEventsItemBinding.ivEventBg.setImageResource(eventArt != null ? eventArt.intValue() : eventArtByPosition(eventViews().indexOf(eventEventsItemBinding)));
            ImageView ivEventRemote = eventEventsItemBinding.ivEventRemote;
            Intrinsics.checkNotNullExpressionValue(ivEventRemote, "ivEventRemote");
            UtilKt.bindEventPassArt(ivEventRemote, Boolean.valueOf(eventArt == null).booleanValue() ? eventData.getImage() : null);
            return;
        }
        String image = eventData.getImage();
        if (image != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EventScreen$setEvent$1$10$1(image, eventEventsItemBinding, null), 3, null);
        }
    }

    private final void bindEventButton(TextView textView, EventData eventData) {
        int color = ContextCompat.getColor(getTargetActivity(), R.color.event_button_text);
        int color2 = ContextCompat.getColor(getTargetActivity(), R.color.event_button_disabled_text);
        String buttonType = eventData.getButtonType();
        if (buttonType != null) {
            switch (buttonType.hashCode()) {
                case -1512431652:
                    if (buttonType.equals("event_started")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg_transparent, R.string.event_started, color2, true);
                        return;
                    }
                    return;
                case -1500192018:
                    if (buttonType.equals("players_limit")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg_transparent, R.string.event_players_limit, color2, false);
                        return;
                    }
                    return;
                case -1367724422:
                    if (buttonType.equals("cancel")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg_white, R.string.event_cancel, color, true);
                        return;
                    }
                    return;
                case -665462704:
                    if (buttonType.equals("unavailable")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg_transparent, R.string.event_unavailable_temporarily, color2, false);
                        return;
                    }
                    return;
                case 3198785:
                    if (buttonType.equals("help")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg, R.string.event_task_track, color, true);
                        return;
                    }
                    return;
                case 3267882:
                    if (buttonType.equals("join")) {
                        bindEventButton$style(textView, this, eventData, R.drawable.event_event_btn_bg, R.string.event_join, color, true);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private static final void bindEventButton$style(TextView textView, final EventScreen eventScreen, final EventData eventData, int i, int i2, int i3, boolean z) {
        textView.setBackgroundResource(i);
        textView.setText(eventScreen.getTargetActivity().getString(i2));
        textView.setTextColor(i3);
        if (z) {
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    SAMPUIElement.notifyClick$default(EventScreen.this, eventData.getId(), 3, null, 4, null);
                }
            });
        } else {
            textView.setOnClickListener(null);
        }
    }

    private final Integer eventArt(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1291329321:
                    if (str.equals("event1")) {
                        return Integer.valueOf(R.drawable.event_activity_event1);
                    }
                    return null;
                case -1291329320:
                    if (str.equals("event2")) {
                        return Integer.valueOf(R.drawable.event_activity_event2);
                    }
                    return null;
                case -1291329319:
                    if (str.equals("event3")) {
                        return Integer.valueOf(R.drawable.event_activity_event3);
                    }
                    return null;
                default:
                    return null;
            }
        }
        return null;
    }

    private final int eventArtByPosition(int i) {
        if (i != 1) {
            if (i == 2) {
                return R.drawable.event_activity_event3;
            }
            return R.drawable.event_activity_event1;
        }
        return R.drawable.event_activity_event2;
    }

    public final String formatClock(int i) {
        int coerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        String format = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(coerceAtLeast / 3600), Integer.valueOf((coerceAtLeast % 3600) / 60), Integer.valueOf(coerceAtLeast % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final void setActivities(ActivitiesInfo activitiesInfo) {
        ActivitiesAdapter activitiesAdapter = this.activitiesAdapter;
        List<ActivityData> activities = activitiesInfo.getActivities();
        if (activities == null) {
            activities = CollectionsKt.emptyList();
        }
        activitiesAdapter.addAllItems(activities);
    }

    public final String formatSeconds(int i) {
        int i2 = i / 86400;
        int i3 = (i % 86400) / 3600;
        int i4 = (i % 3600) / 60;
        int i5 = i % 60;
        ArrayList arrayList = new ArrayList();
        if (i2 > 0) {
            String string = getTargetActivity().getString(R.string.event_time_day_short, new Object[]{Integer.valueOf(i2)});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        }
        if (i3 > 0) {
            String string2 = getTargetActivity().getString(R.string.event_time_hour_short, new Object[]{Integer.valueOf(i3)});
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        if (i4 > 0) {
            String string3 = getTargetActivity().getString(R.string.event_time_minute_short, new Object[]{Integer.valueOf(i4)});
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(string3);
        }
        if (i2 == 0 && i5 > 0) {
            String string4 = getTargetActivity().getString(R.string.event_time_second_short, new Object[]{Integer.valueOf(i5)});
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(string4);
        }
        if (arrayList.isEmpty()) {
            String string5 = getTargetActivity().getString(R.string.event_time_zero);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            arrayList.add(string5);
        }
        return CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
    }

    private final void setPriseItem(EventPriseItemEventBinding eventPriseItemEventBinding, final EasterItem easterItem) {
        int i;
        String str;
        if (UtilsKt.isArizonaType()) {
            FrameLayout root = eventPriseItemEventBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            FrameLayout frameLayout = root;
            FrameLayout bg = eventPriseItemEventBinding.bg;
            Intrinsics.checkNotNullExpressionValue(bg, "bg");
            View rarity = eventPriseItemEventBinding.rarity;
            Intrinsics.checkNotNullExpressionValue(rarity, "rarity");
            ImageView imagePrise = eventPriseItemEventBinding.imagePrise;
            Intrinsics.checkNotNullExpressionValue(imagePrise, "imagePrise");
            UtilKt.bindEventReward(frameLayout, bg, rarity, imagePrise, String.valueOf(easterItem.getItemid()), easterItem.getColor(), easterItem.getName(), new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    Unit priseItem$lambda$0$0;
                    priseItem$lambda$0$0 = EventScreen.setPriseItem$lambda$0$0(EventScreen.this, (String) obj, (View) obj2);
                    return priseItem$lambda$0$0;
                }
            });
            return;
        }
        String color = easterItem.getColor();
        switch (color.hashCode()) {
            case -976943172:
                if (color.equals("purple")) {
                    i = ru.mrlargha.commonui.R.drawable.rarity_purple;
                    break;
                }
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
            case 112785:
                if (color.equals(CasesSameCasesAdapter.NEW)) {
                    i = ru.mrlargha.commonui.R.drawable.rarity_red;
                    break;
                }
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
            case 3002044:
                if (color.equals("aqua")) {
                    i = ru.mrlargha.commonui.R.drawable.rarity_aqua;
                    break;
                }
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
            case 3178592:
                if (color.equals("gold")) {
                    i = ru.mrlargha.commonui.R.drawable.rarity_gold;
                    break;
                }
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
            case 3441014:
                if (color.equals("pink")) {
                    i = ru.mrlargha.commonui.R.drawable.rarity_pink;
                    break;
                }
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
            default:
                i = ru.mrlargha.commonui.R.drawable.rarity_default;
                break;
        }
        String color2 = easterItem.getColor();
        switch (color2.hashCode()) {
            case -976943172:
                if (color2.equals("purple")) {
                    str = "#6881FF";
                    break;
                }
                str = "#FFFFFF";
                break;
            case 112785:
                if (color2.equals(CasesSameCasesAdapter.NEW)) {
                    str = "#FF3600";
                    break;
                }
                str = "#FFFFFF";
                break;
            case 3002044:
                if (color2.equals("aqua")) {
                    str = "#6FF5FF";
                    break;
                }
                str = "#FFFFFF";
                break;
            case 3178592:
                if (color2.equals("gold")) {
                    str = "#FFBA00";
                    break;
                }
                str = "#FFFFFF";
                break;
            case 3441014:
                if (color2.equals("pink")) {
                    str = "#E500FF";
                    break;
                }
                str = "#FFFFFF";
                break;
            default:
                str = "#FFFFFF";
                break;
        }
        eventPriseItemEventBinding.bg.setBackgroundResource(i);
        eventPriseItemEventBinding.rarity.setBackgroundColor(Color.parseColor(str));
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        String projectResourceUrl$default = FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null);
        PicassoLoadSafeKt.loadSafe(picasso, projectResourceUrl$default + "systems/battlepass/items/" + easterItem.getItemid() + ".webp").into(eventPriseItemEventBinding.imagePrise);
        eventPriseItemEventBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setPriseItem$lambda$0$1(EventScreen.this, easterItem, view);
            }
        });
    }

    public static final Unit setPriseItem$lambda$0$0(EventScreen eventScreen, String text, View cell) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cell, "cell");
        eventScreen.onPriseInfo(text, cell);
        return Unit.INSTANCE;
    }

    public static final void setPriseItem$lambda$0$1(EventScreen eventScreen, EasterItem easterItem, View view) {
        String name = easterItem.getName();
        Intrinsics.checkNotNull(view);
        eventScreen.onPriseInfo(name, view);
    }

    private final void stopVideo() {
        this.binding.video.playerView.setVisibility(8);
        releasePlayer();
    }

    private final void releasePlayer() {
        ExoPlayer exoPlayer = this.player;
        this.player = null;
        this.binding.video.playerView.setPlayer(null);
        if (exoPlayer != null) {
            try {
                exoPlayer.stop();
            } finally {
                if (exoPlayer != null) {
                    exoPlayer.release();
                }
            }
        }
    }

    private final void setVideo() {
        try {
            releasePlayer();
            this.binding.video.playerView.setVisibility(0);
            File file = new File(getTargetActivity().getExternalFilesDir(null), "/video/easter_video.webm");
            if (file.exists()) {
                Uri parse = Uri.parse(file.getPath());
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                ExoPlayer build = new ExoPlayer.Builder(getTargetActivity()).build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                this.player = build;
                this.binding.video.playerView.setPlayer(build);
                MediaItem fromUri = MediaItem.fromUri(parse);
                Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
                build.setMediaItem(fromUri);
                build.prepare();
                build.play();
                return;
            }
            Toast.makeText(getTargetActivity(), getTargetActivity().getString(R.string.event_video_not_found), 1).show();
        } catch (Exception e) {
            Toast.makeText(getTargetActivity(), getTargetActivity().getString(R.string.event_video_error), 1).show();
            e.printStackTrace();
            Log.e("videoEasterBinding", "Can't start video");
        }
    }

    private final void onTaskItemClick(QuestData questData) {
        SAMPUIElement.notifyClick$default(this, questData.getId(), 2, null, 4, null);
    }

    private final void onShopItemClick(ShopItem shopItem) {
        SAMPUIElement.notifyClick$default(this, shopItem.getId(), 4, null, 4, null);
    }

    private final void onPriseInfo(final String str, final View view) {
        Log.d("onPriseInfo", str);
        final EventScreenBinding eventScreenBinding = this.binding;
        view.post(new Runnable() {
            @Override
            public final void run() {
                EventScreen.onPriseInfo$lambda$0$0(view, eventScreenBinding, str);
            }
        });
    }

    public static final void onPriseInfo$lambda$0$0(View view, final EventScreenBinding eventScreenBinding, final String str) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        final float width = iArr[0] + (view.getWidth() / 2);
        final float height = iArr[1] + (view.getHeight() / 2);
        Log.d("onPriseInfo", width + " , " + height);
        eventScreenBinding.infoText.post(new Runnable() {
            @Override
            public final void run() {
                EventScreen.onPriseInfo$lambda$0$0$0(EventScreenBinding.this, width, height, str);
            }
        });
    }

    public static final void onPriseInfo$lambda$0$0$0(final EventScreenBinding eventScreenBinding, float f, float f2, String str) {
        eventScreenBinding.infoText.setX(f);
        eventScreenBinding.infoText.setY(f2 - eventScreenBinding.infoText.getHeight());
        eventScreenBinding.infoText.setText(str);
        eventScreenBinding.infoTextBg.setVisibility(0);
        eventScreenBinding.infoTextBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.onPriseInfo$lambda$0$0$0$0(EventScreenBinding.this, view);
            }
        });
    }

    public static final void onPriseInfo$lambda$0$0$0$0(EventScreenBinding eventScreenBinding, View view) {
        eventScreenBinding.infoTextBg.setVisibility(8);
    }

    private final void setupAdapters() {
        EventScreenBinding eventScreenBinding = this.binding;
        eventScreenBinding.task.rvTask.setAdapter(this.questAdapter);
        eventScreenBinding.main.rvPrice.setAdapter(this.levelItemsAdapter);
        eventScreenBinding.shop.rvItems.setAdapter(this.shopAdapter);
        eventScreenBinding.rating.rv.setAdapter(this.ratingAdapter);
        eventScreenBinding.traders.rvTraders.setAdapter(this.tradersAdapter);
        eventScreenBinding.activities.rvActivities.setAdapter(this.activitiesAdapter);
        setActivities(new ActivitiesInfo(0, 1, CollectionsKt.emptyList()));
    }

    private final void clearAdapters() {
        this.questAdapter.clearList();
        this.ratingAdapter.clearList();
        this.tradersAdapter.clearList();
        this.activitiesAdapter.clearList();
    }

    private final void clearTimers() {
        for (CountDownTimer countDownTimer : this.timersList) {
            countDownTimer.cancel();
        }
        for (CountDownTimer countDownTimer2 : this.eventTimers.values()) {
            countDownTimer2.cancel();
        }
        this.eventTimers.clear();
    }

    private final void setupNavigation() {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$0(view);
            }
        });
        EventTopbarBinding eventTopbarBinding = this.binding.topElements;
        eventTopbarBinding.tabMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$0(EventScreen.this, view);
            }
        });
        eventTopbarBinding.tabShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$1(EventScreen.this, view);
            }
        });
        eventTopbarBinding.tabTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$2(EventScreen.this, view);
            }
        });
        eventTopbarBinding.tabEvent.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$3(EventScreen.this, view);
            }
        });
        eventTopbarBinding.tabActivities.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$4(EventScreen.this, view);
            }
        });
        eventTopbarBinding.tabTraders.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$5(EventScreen.this, view);
            }
        });
        this.binding.main.buyLevels.setVisibility(UtilsKt.isArizonaType() ? 0 : 8);
        this.binding.main.buyLevels.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$6(EventScreen.this, view);
            }
        });
        if (UtilsKt.isArizonaType()) {
            LinearLayout linearLayout = this.binding.main.levelContainer;
            linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), linearLayout.getPaddingTop(), getTargetActivity().getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._6sdp), linearLayout.getPaddingBottom());
        }
        eventTopbarBinding.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$1$8(EventScreen.this, view);
            }
        });
        if (!UtilsKt.isArizonaType()) {
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, FirebaseConfigHelper.INSTANCE.getProjectResourceUrl(false) + "/systems/pirate-event/preview.webp").into(this.binding.main.ivVideo);
        }
        this.binding.main.ivVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SAMPUIElement.notifyClick$default(EventScreen.this, 1, 10, null, 4, null);
            }
        });
        this.binding.topElements.tabVideoBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$3(EventScreen.this, view);
            }
        });
        final EventShopSceenBinding eventShopSceenBinding = this.binding.shop;
        eventShopSceenBinding.resultBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$4$0(EventShopSceenBinding.this, view);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EventScreen$setupNavigation$5$2(eventShopSceenBinding, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new EventScreen$setupNavigation$5$3(eventShopSceenBinding, this, null), 3, null);
        final EventMainResultScreenBinding eventMainResultScreenBinding = this.binding.resultMain;
        eventMainResultScreenBinding.resultBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EventScreen.setupNavigation$lambda$5$0(EventMainResultScreenBinding.this, view);
            }
        });
    }

    public static final void setupNavigation$lambda$1$0(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Main.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$1(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Shop.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$2(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Task.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$3(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Event.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$4(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Activities.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$5(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, EasterBites.Traders.getValue(), 1, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$6(EventScreen eventScreen, View view) {
        SAMPUIElement.notifyClick$default(eventScreen, 0, 7, null, 4, null);
    }

    public static final void setupNavigation$lambda$1$8(EventScreen eventScreen, View view) {
        eventScreen.stopVideo();
        SAMPUIElement.notifyClick$default(eventScreen, 0, 0, null, 4, null);
    }

    static final void setupNavigation$lambda$3(EventScreen eventScreen, View view) {
        eventScreen.navigateTo(Navigation.Main);
        eventScreen.stopVideo();
    }

    public static final void setupNavigation$lambda$4$0(EventShopSceenBinding eventShopSceenBinding, View view) {
        eventShopSceenBinding.result.setVisibility(8);
        eventShopSceenBinding.rvItems.setVisibility(0);
    }

    public static final void setupNavigation$lambda$5$0(EventMainResultScreenBinding eventMainResultScreenBinding, View view) {
        eventMainResultScreenBinding.getRoot().setVisibility(8);
    }

    private final void showBackground(int i) {
        if (this.shownBackground == i) {
            return;
        }
        this.shownBackground = i;
        LinearLayout linearLayout = this.binding.bg;
        Resources resources = getTargetActivity().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        linearLayout.setBackground(new LazyBitmapDrawable(resources, i));
    }

    private final void navigateTo(Navigation navigation) {
        this.binding.main.getRoot().setVisibility(8);
        this.binding.task.getRoot().setVisibility(8);
        this.binding.events.getRoot().setVisibility(8);
        this.binding.shop.getRoot().setVisibility(8);
        this.binding.traders.getRoot().setVisibility(8);
        this.binding.activities.getRoot().setVisibility(8);
        this.binding.video.getRoot().setVisibility(8);
        this.binding.resultMain.getRoot().setVisibility(8);
        this.binding.ship.getRoot().setVisibility(8);
        this.binding.rating.getRoot().setVisibility(8);
        this.binding.shop.result.setVisibility(8);
        showBackground(navigation == Navigation.Main ? R.drawable.event_main_bg : R.drawable.event_main_bg2);
        this.binding.infoTextBg.setVisibility(8);
        EventTopbarBinding eventTopbarBinding = this.binding.topElements;
        eventTopbarBinding.tabsContainer.setVisibility(0);
        eventTopbarBinding.videoTabsContainer.setVisibility(8);
        eventTopbarBinding.tabMain.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabShop.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabTask.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabTraders.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabEvent.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabActivities.setBackgroundResource(R.drawable.event_tab_unselect_bg);
        eventTopbarBinding.tabMain.setTextColor(-1);
        eventTopbarBinding.tabShop.setTextColor(-1);
        eventTopbarBinding.tabTask.setTextColor(-1);
        eventTopbarBinding.tabTraders.setTextColor(-1);
        eventTopbarBinding.tabEvent.setTextColor(-1);
        eventTopbarBinding.tabActivities.setTextColor(-1);
        switch (WhenMappings.$EnumSwitchMapping$0[navigation.ordinal()]) {
            case 1:
                this.binding.main.getRoot().setVisibility(0);
                this.binding.topElements.tabMain.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabMain.setTextColor(this.textSelectedColor);
                return;
            case 2:
                clearTimers();
                this.binding.task.getRoot().setVisibility(0);
                this.binding.topElements.tabTask.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabTask.setTextColor(this.textSelectedColor);
                return;
            case 3:
                this.binding.events.getRoot().setVisibility(0);
                this.binding.topElements.tabEvent.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabEvent.setTextColor(this.textSelectedColor);
                return;
            case 4:
                this.binding.activities.getRoot().setVisibility(0);
                this.binding.topElements.tabActivities.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabActivities.setTextColor(this.textSelectedColor);
                return;
            case 5:
                this.binding.traders.getRoot().setVisibility(0);
                this.binding.topElements.tabTraders.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabTraders.setTextColor(this.textSelectedColor);
                return;
            case 6:
                this.binding.shop.getRoot().setVisibility(0);
                this.binding.topElements.tabShop.setBackgroundResource(R.drawable.event_main_tab_select_bg);
                this.binding.topElements.tabShop.setTextColor(this.textSelectedColor);
                return;
            case 7:
                this.binding.video.getRoot().setVisibility(0);
                this.binding.topElements.tabsContainer.setVisibility(8);
                this.binding.topElements.moneyContainer.setVisibility(8);
                this.binding.topElements.videoTabsContainer.setVisibility(0);
                setVideo();
                return;
            default:
                return;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lru/mrlargha/event/EventScreen$Companion;", "", "<init>", "()V", "DAY_MILLIS", "", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lru/mrlargha/event/EventScreen$EasterBites;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Main", "Task", "Event", "Shop", "Activities", "Traders", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class EasterBites {
        private static final EnumEntries $ENTRIES;
        private static final EasterBites[] $VALUES;
        private final int value;
        public static final EasterBites Main = new EasterBites("Main", 0, 1);
        public static final EasterBites Task = new EasterBites("Task", 1, 2);
        public static final EasterBites Event = new EasterBites("Event", 2, 4);
        public static final EasterBites Shop = new EasterBites("Shop", 3, 8);
        public static final EasterBites Activities = new EasterBites("Activities", 4, 32);
        public static final EasterBites Traders = new EasterBites("Traders", 5, 64);

        private static final EasterBites[] $values() {
            return new EasterBites[]{Main, Task, Event, Shop, Activities, Traders};
        }

        public static EnumEntries<EasterBites> getEntries() {
            return $ENTRIES;
        }

        public static EasterBites valueOf(String str) {
            return (EasterBites) Enum.valueOf(EasterBites.class, str);
        }

        public static EasterBites[] values() {
            return (EasterBites[]) $VALUES.clone();
        }

        private EasterBites(String str, int i, int i2) {
            this.value = i2;
        }

        public final int getValue() {
            return this.value;
        }

        static {
            EasterBites[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lru/mrlargha/event/EventScreen$Navigation;", "", "<init>", "(Ljava/lang/String;I)V", "Main", "Task", "Events", "Activities", "Traders", "Shop", "Video", "Ship", "Rating", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Navigation {
        private static final EnumEntries $ENTRIES;
        private static final Navigation[] $VALUES;
        public static final Navigation Main = new Navigation("Main", 0);
        public static final Navigation Task = new Navigation("Task", 1);
        public static final Navigation Events = new Navigation("Events", 2);
        public static final Navigation Activities = new Navigation("Activities", 3);
        public static final Navigation Traders = new Navigation("Traders", 4);
        public static final Navigation Shop = new Navigation("Shop", 5);
        public static final Navigation Video = new Navigation("Video", 6);
        public static final Navigation Ship = new Navigation("Ship", 7);
        public static final Navigation Rating = new Navigation("Rating", 8);

        private static final Navigation[] $values() {
            return new Navigation[]{Main, Task, Events, Activities, Traders, Shop, Video, Ship, Rating};
        }

        public static EnumEntries<Navigation> getEntries() {
            return $ENTRIES;
        }

        public static Navigation valueOf(String str) {
            return (Navigation) Enum.valueOf(Navigation.class, str);
        }

        public static Navigation[] values() {
            return (Navigation[]) $VALUES.clone();
        }

        private Navigation(String str, int i) {
        }

        static {
            Navigation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/event/EventScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "event"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf((Object[]) new UIElementID[]{UIElementID.ARIZONA_EVENT, UIElementID.RODINA_EVENT});

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new EventScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}
