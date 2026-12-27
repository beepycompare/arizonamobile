package ru.mrlargha.commonui.elements.donate.presentation;

import android.app.Activity;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.core.cache.UIElementEvictionReason;
import ru.mrlargha.commonui.databinding.DonateAuctionOverlayBinding;
import ru.mrlargha.commonui.databinding.DonateAuctionPageBinding;
import ru.mrlargha.commonui.databinding.DonateMainPageBinding;
import ru.mrlargha.commonui.databinding.DonateOrdinaryPageBinding;
import ru.mrlargha.commonui.databinding.DonatePayPassBinding;
import ru.mrlargha.commonui.databinding.DonatePurchasePageBinding;
import ru.mrlargha.commonui.databinding.DonateReplenishmentDialogBinding;
import ru.mrlargha.commonui.databinding.DonateScreenBinding;
import ru.mrlargha.commonui.databinding.DonateTopBarBinding;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateCategoryModel;
import ru.mrlargha.commonui.elements.donate.domain.models.DonateItemModel;
import ru.mrlargha.commonui.elements.donate.presentation.adapters.DonateCategoryAdapter;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCategory;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionCategoryModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateAuctionStateKt;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateBoostModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemModelUi;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateItemType;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateRateModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateScreenModel;
import ru.mrlargha.commonui.elements.donate.presentation.models.GridTemplateType;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonateMainPage;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonateOrdinaryPage;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonatePage;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonatePayPass;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonatePurchasePage;
import ru.mrlargha.commonui.elements.donate.presentation.pages.DonateReplenishmentDialogPage;
import ru.mrlargha.commonui.elements.donate.utils.DonateUtilsKt;
import ru.mrlargha.commonui.elements.donate.utils.ImageFader;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.StringKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
@Metadata(d1 = {"\u0000Ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00017\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0003klmB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020&H\u0016J\u0018\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u0006H\u0016J\b\u0010?\u001a\u00020:H\u0002J\u0010\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u000205H\u0002J\u0010\u0010B\u001a\u00020&2\u0006\u0010A\u001a\u00020,H\u0002J\b\u0010C\u001a\u00020:H\u0002J\b\u0010D\u001a\u00020:H\u0002J\u0018\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020$2\u0006\u0010G\u001a\u000202H\u0002J\u0010\u0010H\u001a\u00020:2\u0006\u0010=\u001a\u00020\u001fH\u0002J!\u0010I\u001a\u00020:2\b\u0010J\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010K\u001a\u00020&H\u0002¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020:H\u0002J\u0017\u0010N\u001a\u0004\u0018\u00010:2\u0006\u0010O\u001a\u00020PH\u0002¢\u0006\u0002\u0010QJ\b\u0010R\u001a\u00020:H\u0002J\u0018\u0010S\u001a\u00020T2\u0006\u0010F\u001a\u00020$2\u0006\u0010U\u001a\u000202H\u0002J\b\u0010V\u001a\u00020:H\u0002J\u0010\u0010W\u001a\u00020:2\u0006\u0010O\u001a\u00020)H\u0002J\u0010\u0010X\u001a\u00020:2\u0006\u0010O\u001a\u00020,H\u0002J\u0018\u0010Y\u001a\u00020:2\u0006\u0010O\u001a\u00020,2\u0006\u0010K\u001a\u00020&H\u0002J\u0010\u0010Z\u001a\u00020:2\u0006\u0010[\u001a\u00020\u0006H\u0002J\u0010\u0010\\\u001a\u00020&2\u0006\u0010[\u001a\u00020\u0006H\u0002J\u0010\u0010]\u001a\u00020&2\u0006\u0010[\u001a\u00020\u0006H\u0002J\b\u0010^\u001a\u00020&H\u0002J\b\u0010_\u001a\u00020`H\u0002J\b\u0010a\u001a\u00020bH\u0002J\u0014\u0010c\u001a\u00020:2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010dH\u0002J\u0010\u0010e\u001a\u00020:2\u0006\u0010f\u001a\u00020\u0014H\u0002J\b\u0010g\u001a\u00020:H\u0016J\u0010\u0010h\u001a\u00020:2\u0006\u0010i\u001a\u00020jH\u0016R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u000b*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0012\u0010/\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u000e\u00100\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0004\n\u0002\u00108¨\u0006n"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "Lru/mrlargha/commonui/elements/donate/presentation/DonateOnItemCompleteListeners;", "targetActivity", "Landroid/app/Activity;", "backendId", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroid/view/View;", "kotlin.jvm.PlatformType", "binding", "Lru/mrlargha/commonui/databinding/DonateScreenBinding;", "fader", "Lru/mrlargha/commonui/elements/donate/utils/ImageFader;", "getFader", "()Lru/mrlargha/commonui/elements/donate/utils/ImageFader;", "pages", "", "Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen$Pages;", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonatePage;", "currentPage", "categoryAdapter", "Lru/mrlargha/commonui/elements/donate/presentation/adapters/DonateCategoryAdapter;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sharedPref", "Landroid/content/SharedPreferences;", "serverId", "_token", "", "token", "getToken", "()Ljava/lang/String;", "states", "Lru/mrlargha/commonui/elements/donate/presentation/DonateStates;", "isHasUpdate", "", "isChangeCategory", "dialogModel", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateBoostModelUi;", "categories", "", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateCategoryModelUi;", "selectedCategoryId", "Ljava/lang/Integer;", "pendingOpenCategoryId", "hasInitializedCategory", "x", "", "sessionGeneration", "auctionCategory", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateAuctionCategory;", "auctionBadgeTick", "ru/mrlargha/commonui/elements/donate/presentation/DonateScreen$auctionBadgeTick$1", "Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen$auctionBadgeTick$1;", "setVisibility", "", "visible", "onBackendMessageHandled", "data", "subId", "ensureSession", "applyAuctionCategory", "category", "isCategoryShown", "submitVisibleCategories", "stopSession", "isCurrentSession", "sessionStates", "expectedGeneration", "openBackendDialog", "openCategory", TtmlNode.ATTR_ID, "notifyBackend", "(Ljava/lang/Integer;Z)V", "checkArizonaType", "initDopInfo", CommonUrlParts.MODEL, "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateScreenModel;", "(Lru/mrlargha/commonui/elements/donate/presentation/models/DonateScreenModel;)Lkotlin/Unit;", "initAdapters", "setupCollectors", "Lkotlinx/coroutines/Job;", "currentSessionGeneration", "setupListeners", "sendDialogData", "onCategoryClick", "selectCategory", "openPurchaseCategory", "categoryId", "isCurrentPurchaseCategory", "isTopBarPurchaseCategory", "isRubAccountAvailable", "purchasePage", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonatePurchasePage;", "auctionPage", "Lru/mrlargha/commonui/elements/donate/presentation/pages/DonateAuctionPage;", "openReverseDialog", "Lru/mrlargha/commonui/elements/donate/presentation/models/DonateItemModelUi;", "setPage", "page", "itemReadyToShow", "onRemovedFromStore", "reason", "Lru/mrlargha/commonui/core/cache/UIElementEvictionReason;", "Pages", "Companion", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DonateScreen extends SAMPUIElement implements DonateOnItemCompleteListeners {
    @Deprecated
    public static final long AUCTION_BADGE_TICK_MS = 1000;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int DONATE_AZ_COINS_CATEGORY_ID = 10;
    private final String _token;
    private final DonateScreen$auctionBadgeTick$1 auctionBadgeTick;
    private DonateAuctionCategory auctionCategory;
    private final DonateScreenBinding binding;
    private List<DonateCategoryModelUi> categories;
    private final DonateCategoryAdapter categoryAdapter;
    private Pages currentPage;
    private DonateBoostModelUi dialogModel;
    private final ImageFader fader;
    private boolean hasInitializedCategory;
    private boolean isChangeCategory;
    private boolean isHasUpdate;
    private final Map<Pages, DonatePage> pages;
    private Integer pendingOpenCategoryId;
    private CoroutineScope scope;
    private final View screen;
    private Integer selectedCategoryId;
    private final int serverId;
    private long sessionGeneration;
    private final SharedPreferences sharedPref;
    private DonateStates states;
    private long x;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GridTemplateType.values().length];
            try {
                iArr[GridTemplateType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GridTemplateType.GRID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GridTemplateType.ROW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GridTemplateType.PAYPASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GridTemplateType.AUCTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void setupListeners$lambda$0$0(View view) {
    }

    public DonateScreen(Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View screen = targetActivity.getLayoutInflater().inflate(R.layout.donate_screen, (ViewGroup) null);
        this.screen = screen;
        DonateScreenBinding bind = DonateScreenBinding.bind(screen);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        ImageView btnAddAzCoins = bind.topBar.btnAddAzCoins;
        Intrinsics.checkNotNullExpressionValue(btnAddAzCoins, "btnAddAzCoins");
        this.fader = new ImageFader(btnAddAzCoins, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.donate_add_az_coins_button), Integer.valueOf(R.drawable.donate_add_az_coins_button_spin)}), 500L, 1500L);
        Pages pages = Pages.MAIN;
        DonateScreen donateScreen = this;
        DonateMainPageBinding mainPage = bind.mainPage;
        Intrinsics.checkNotNullExpressionValue(mainPage, "mainPage");
        Pages pages2 = Pages.ORDINARY;
        DonateOrdinaryPageBinding ordinaryPage = bind.ordinaryPage;
        Intrinsics.checkNotNullExpressionValue(ordinaryPage, "ordinaryPage");
        Pages pages3 = Pages.PURCHASE;
        DonatePurchasePageBinding purchasePage = bind.purchasePage;
        Intrinsics.checkNotNullExpressionValue(purchasePage, "purchasePage");
        Pages pages4 = Pages.DIALOG;
        DonateReplenishmentDialogBinding replenishmentDialogPage = bind.replenishmentDialogPage;
        Intrinsics.checkNotNullExpressionValue(replenishmentDialogPage, "replenishmentDialogPage");
        Pages pages5 = Pages.PAYPASS;
        DonatePayPassBinding payPassPage = bind.payPassPage;
        Intrinsics.checkNotNullExpressionValue(payPassPage, "payPassPage");
        Pages pages6 = Pages.AUCTION;
        DonateAuctionPageBinding auctionPage = bind.auctionPage;
        Intrinsics.checkNotNullExpressionValue(auctionPage, "auctionPage");
        DonateAuctionOverlayBinding auctionOverlay = bind.auctionOverlay;
        Intrinsics.checkNotNullExpressionValue(auctionOverlay, "auctionOverlay");
        this.pages = MapsKt.mapOf(TuplesKt.to(pages, new DonateMainPage(i, targetActivity, donateScreen, mainPage, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return DonateScreen.pages$lambda$0(DonateScreen.this, (DonateItemModelUi) obj);
            }
        })), TuplesKt.to(pages2, new DonateOrdinaryPage(i, targetActivity, donateScreen, ordinaryPage, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return DonateScreen.pages$lambda$1(DonateScreen.this, (DonateItemModelUi) obj);
            }
        })), TuplesKt.to(pages3, new DonatePurchasePage(i, targetActivity, donateScreen, purchasePage, new Function0() {
            @Override
            public final Object invoke() {
                return DonateScreen.pages$lambda$2(DonateScreen.this);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return DonateScreen.pages$lambda$3(DonateScreen.this, (DonateBoostModelUi) obj);
            }
        })), TuplesKt.to(pages4, new DonateReplenishmentDialogPage(i, targetActivity, donateScreen, replenishmentDialogPage, new Function0() {
            @Override
            public final Object invoke() {
                return DonateScreen.pages$lambda$4(DonateScreen.this);
            }
        })), TuplesKt.to(pages5, new DonatePayPass(i, targetActivity, donateScreen, payPassPage, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return DonateScreen.pages$lambda$5(DonateScreen.this, ((Integer) obj).intValue());
            }
        })), TuplesKt.to(pages6, new DonateAuctionPage(i, targetActivity, donateScreen, auctionPage, auctionOverlay)));
        this.currentPage = Pages.NONE;
        this.categoryAdapter = new DonateCategoryAdapter(new DonateScreen$categoryAdapter$1(this));
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        SharedPreferences sharedPreferences = targetActivity.getSharedPreferences("flavorType", 0);
        this.sharedPref = sharedPreferences;
        this.serverId = sharedPreferences.getInt("server_id", 0);
        this._token = sharedPreferences.getString("api_token", "");
        this.categories = CollectionsKt.emptyList();
        this.auctionBadgeTick = new Runnable() {
            @Override
            public void run() {
                DonateCategoryAdapter donateCategoryAdapter;
                DonateAuctionCategory donateAuctionCategory;
                DonateScreenBinding donateScreenBinding;
                donateCategoryAdapter = DonateScreen.this.categoryAdapter;
                donateAuctionCategory = DonateScreen.this.auctionCategory;
                donateCategoryAdapter.setAuctionCategory(donateAuctionCategory);
                donateScreenBinding = DonateScreen.this.binding;
                donateScreenBinding.getRoot().postDelayed(this, 1000L);
            }
        };
        Intrinsics.checkNotNullExpressionValue(screen, "screen");
        SAMPUIElement.addViewToConstraintLayout$default(this, screen, -1, -1, false, 8, null);
        checkArizonaType();
    }

    public final ImageFader getFader() {
        return this.fader;
    }

    static final Unit pages$lambda$0(DonateScreen donateScreen, DonateItemModelUi donateItemModelUi) {
        donateScreen.openReverseDialog(donateItemModelUi);
        return Unit.INSTANCE;
    }

    static final Unit pages$lambda$1(DonateScreen donateScreen, DonateItemModelUi donateItemModelUi) {
        donateScreen.openReverseDialog(donateItemModelUi);
        return Unit.INSTANCE;
    }

    static final Unit pages$lambda$2(DonateScreen donateScreen) {
        Object obj;
        Iterator<T> it = donateScreen.categories.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            DonateCategoryModelUi donateCategoryModelUi = (DonateCategoryModelUi) obj;
            if (donateCategoryModelUi.getVisible() && donateCategoryModelUi.m11936getGridTemplateType() == GridTemplateType.PAYPASS) {
                break;
            }
        }
        DonateCategoryModelUi donateCategoryModelUi2 = (DonateCategoryModelUi) obj;
        if (donateCategoryModelUi2 != null) {
            donateScreen.onCategoryClick(donateCategoryModelUi2);
        }
        return Unit.INSTANCE;
    }

    static final Unit pages$lambda$3(DonateScreen donateScreen, DonateBoostModelUi it) {
        Intrinsics.checkNotNullParameter(it, "it");
        donateScreen.setPage(Pages.DIALOG);
        donateScreen.sendDialogData(it);
        return Unit.INSTANCE;
    }

    static final Unit pages$lambda$4(DonateScreen donateScreen) {
        donateScreen.setPage(donateScreen.currentPage);
        return Unit.INSTANCE;
    }

    static final Unit pages$lambda$5(DonateScreen donateScreen, int i) {
        donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), i, DonateSubIds.CLAIM_PAYPASS_LEVEL.getSubIds());
        return Unit.INSTANCE;
    }

    private final String getToken() {
        return String.valueOf(this._token);
    }

    @Override
    public void setVisibility(boolean z) {
        super.setVisibility(z);
        if (z) {
            ensureSession();
            return;
        }
        DonatePage donatePage = this.pages.get(Pages.PAYPASS);
        DonatePayPass donatePayPass = donatePage instanceof DonatePayPass ? (DonatePayPass) donatePage : null;
        if (donatePayPass != null) {
            donatePayPass.onHidden();
        }
        auctionPage().onHidden();
        this.fader.stop();
        stopSession();
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Object m9987constructorimpl;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == DonateSubIds.UPDATE_CATEGORY_LIST.getSubIds()) {
            ensureSession();
            DonateStates donateStates = this.states;
            if (donateStates != null) {
                donateStates.updateCategories((DonateCategoryModel) MapperKt.toModel(data, DonateCategoryModel.class));
            }
        } else if (i == DonateSubIds.UPDATE_ITEM_LIST.getSubIds()) {
            if (data.length() > 0) {
                ensureSession();
                DonateStates donateStates2 = this.states;
                if (donateStates2 != null) {
                    donateStates2.updateItems((DonateItemModel) MapperKt.toModel(data, DonateItemModel.class), this.isHasUpdate);
                }
            }
        } else if (i == DonateSubIds.GET_DOP_INFO.getSubIds()) {
            ensureSession();
            initDopInfo((DonateScreenModel) MapperKt.toModel(data, DonateScreenModel.class));
        } else if (i == DonateSubIds.OPEN_CATEGORY.getSubIds()) {
            ensureSession();
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) data).toString());
            openCategory(intOrNull, false);
            Log.d(DonateUtilsKt.DONATE_TAG, "data: open category: " + data);
            if (intOrNull != null) {
                getNotifier().clickedWrapper(getBackendID(), intOrNull.intValue(), 4);
            }
        } else if (i == DonateSubIds.PAYPASS_STATE.getSubIds()) {
            ensureSession();
            DonatePage donatePage = this.pages.get(Pages.PAYPASS);
            if (donatePage != null) {
                donatePage.onBackendMessage(i, data);
            }
        } else if (i == DonateSubIds.DIALOG_INIT.getSubIds()) {
            ensureSession();
            openBackendDialog(data);
        } else if (i == DonateSubIds.AUCTION_CATEGORY.getSubIds()) {
            ensureSession();
            try {
                Result.Companion companion = Result.Companion;
                DonateScreen donateScreen = this;
                m9987constructorimpl = Result.m9987constructorimpl((DonateAuctionCategoryModel) MapperKt.toModel(data, DonateAuctionCategoryModel.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                m9987constructorimpl = null;
            }
            DonateAuctionCategoryModel donateAuctionCategoryModel = (DonateAuctionCategoryModel) m9987constructorimpl;
            if (donateAuctionCategoryModel != null) {
                Integer key = donateAuctionCategoryModel.getKey();
                if ((key != null ? key.intValue() : 12) != 12) {
                    donateAuctionCategoryModel = null;
                }
                if (donateAuctionCategoryModel != null) {
                    applyAuctionCategory(DonateAuctionStateKt.toUi$default(donateAuctionCategoryModel, 0L, 1, null));
                }
            }
        } else if (i == DonateSubIds.AUCTION_STATE.getSubIds() || i == DonateSubIds.AUCTION_BIDS.getSubIds() || i == DonateSubIds.AUCTION_BID_ADDED.getSubIds() || i == DonateSubIds.AUCTION_BID_RESULT.getSubIds() || i == DonateSubIds.AUCTION_TOAST.getSubIds() || i == DonateSubIds.AUCTION_EXTENDED.getSubIds() || i == DonateSubIds.AUCTION_LOTS_CHANGED.getSubIds() || i == DonateSubIds.AUCTION_INFO.getSubIds()) {
            ensureSession();
            DonatePage donatePage2 = this.pages.get(Pages.AUCTION);
            if (donatePage2 != null) {
                donatePage2.onBackendMessage(i, data);
            }
        }
    }

    private final void ensureSession() {
        if (this.states != null) {
            return;
        }
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        DonateStates donateStates = new DonateStates(getTargetActivity(), getBackendID());
        this.states = donateStates;
        long j = this.sessionGeneration;
        this.isHasUpdate = false;
        this.categories = CollectionsKt.emptyList();
        this.selectedCategoryId = null;
        this.pendingOpenCategoryId = null;
        this.hasInitializedCategory = false;
        this.categoryAdapter.refreshSelectItem();
        initAdapters();
        setupCollectors(donateStates, j);
        setupListeners();
    }

    private final void applyAuctionCategory(DonateAuctionCategory donateAuctionCategory) {
        Object obj;
        DonateAuctionCategory donateAuctionCategory2 = this.auctionCategory;
        boolean z = false;
        if (donateAuctionCategory2 != null && donateAuctionCategory2.getVisible()) {
            z = true;
        }
        this.auctionCategory = donateAuctionCategory;
        this.categoryAdapter.setAuctionCategory(donateAuctionCategory);
        this.binding.getRoot().removeCallbacks(this.auctionBadgeTick);
        if (donateAuctionCategory.getVisible() && !donateAuctionCategory.getLive() && donateAuctionCategory.getStartUnix() > 0) {
            this.binding.getRoot().postDelayed(this.auctionBadgeTick, 1000L);
        }
        if (z != donateAuctionCategory.getVisible()) {
            submitVisibleCategories();
        }
        if (donateAuctionCategory.getVisible() || this.currentPage != Pages.AUCTION) {
            return;
        }
        Iterator<T> it = this.categories.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((DonateCategoryModelUi) obj).getVisible()) {
                break;
            }
        }
        DonateCategoryModelUi donateCategoryModelUi = (DonateCategoryModelUi) obj;
        if (donateCategoryModelUi != null) {
            this.categoryAdapter.selectItemById(donateCategoryModelUi.getId());
            selectCategory(donateCategoryModelUi, true);
        }
    }

    public final boolean isCategoryShown(DonateCategoryModelUi donateCategoryModelUi) {
        DonateAuctionCategory donateAuctionCategory;
        return donateCategoryModelUi.getVisible() || (donateCategoryModelUi.m11936getGridTemplateType() == GridTemplateType.AUCTION && (donateAuctionCategory = this.auctionCategory) != null && donateAuctionCategory.getVisible());
    }

    private final void submitVisibleCategories() {
        if (this.categories.isEmpty()) {
            return;
        }
        DonateCategoryAdapter donateCategoryAdapter = this.categoryAdapter;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.categories) {
            if (isCategoryShown((DonateCategoryModelUi) obj)) {
                arrayList.add(obj);
            }
        }
        donateCategoryAdapter.submitList(arrayList);
    }

    private final void stopSession() {
        this.binding.getRoot().removeCallbacks(this.auctionBadgeTick);
        this.auctionCategory = null;
        this.sessionGeneration++;
        for (DonatePage donatePage : this.pages.values()) {
            donatePage.stopPendingWork();
        }
        purchasePage().setPayPassShortcutAvailable(false);
        DonateStates donateStates = this.states;
        if (donateStates != null) {
            donateStates.clearJobs();
        }
        this.states = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    public final boolean isCurrentSession(DonateStates donateStates, long j) {
        return this.states == donateStates && this.sessionGeneration == j;
    }

    private final void openBackendDialog(String str) {
        setPage(Pages.DIALOG);
        DonatePage donatePage = this.pages.get(Pages.DIALOG);
        if (donatePage != null) {
            donatePage.onBackendMessage(DonateSubIds.DIALOG_INIT.getSubIds(), str);
        }
    }

    static void openCategory$default(DonateScreen donateScreen, Integer num, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        donateScreen.openCategory(num, z);
    }

    private final void openCategory(Integer num, boolean z) {
        Object obj;
        Integer num2;
        if (num != null) {
            int intValue = num.intValue();
            if (this.hasInitializedCategory && (num2 = this.selectedCategoryId) != null && num2.intValue() == intValue) {
                this.pendingOpenCategoryId = null;
                return;
            }
            Iterator<T> it = this.categories.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((DonateCategoryModelUi) obj).getId() == intValue) {
                    break;
                }
            }
            DonateCategoryModelUi donateCategoryModelUi = (DonateCategoryModelUi) obj;
            if (donateCategoryModelUi == null) {
                if (UtilsKt.isArizonaType() && isTopBarPurchaseCategory(intValue)) {
                    openPurchaseCategory(intValue);
                    return;
                } else {
                    this.pendingOpenCategoryId = Integer.valueOf(intValue);
                    return;
                }
            }
            this.pendingOpenCategoryId = null;
            this.hasInitializedCategory = true;
            this.categoryAdapter.selectItemById(intValue);
            this.binding.rvCategories.scrollToPosition(this.categories.indexOf(donateCategoryModelUi));
            selectCategory(donateCategoryModelUi, z);
        }
    }

    private final void checkArizonaType() {
        DonateTopBarBinding donateTopBarBinding = this.binding.topBar;
        if (UtilsKt.isArizonaType()) {
            donateTopBarBinding.ivMoneyIc.setImageResource(R.drawable.donate_ic_rub);
        } else {
            donateTopBarBinding.ivMoneyIc.setImageResource(R.drawable.blueprint_ic_rub);
        }
    }

    private final Unit initDopInfo(DonateScreenModel donateScreenModel) {
        DonateScreenBinding donateScreenBinding = this.binding;
        this.x = donateScreenModel.getGetBoostPayment();
        LinearLayout btnEvent = donateScreenBinding.topBar.btnEvent;
        Intrinsics.checkNotNullExpressionValue(btnEvent, "btnEvent");
        btnEvent.setVisibility(donateScreenModel.isShowButtonEventStatus() ? 0 : 8);
        donateScreenBinding.topBar.tvEvent.setText(ChatEmoji.toSpannable$default(ChatEmoji.INSTANCE, donateScreenModel.getButtonEventName(), 0.0f, null, 3, null));
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + "assets/images/donate_icons/mobile/event.webp").into(donateScreenBinding.topBar.ivEvent);
        donateScreenBinding.topBar.tvMoneyCount.setText(String.valueOf(donateScreenModel.getCountMoney()));
        donateScreenBinding.topBar.tvAzCoin.setText(DonateUtilsKt.formatWithSpaces(donateScreenModel.getCountAzCoins()));
        CardView boostContainer = donateScreenBinding.topBar.boostContainer;
        Intrinsics.checkNotNullExpressionValue(boostContainer, "boostContainer");
        boostContainer.setVisibility((donateScreenModel.getGetBoostPayment() > 4L ? 1 : (donateScreenModel.getGetBoostPayment() == 4L ? 0 : -1)) >= 0 ? 0 : 8);
        donateScreenBinding.topBar.tvBoostPayment.setText("x" + donateScreenModel.getGetBoostPayment());
        Integer freeSpinAvailable = donateScreenModel.getFreeSpinAvailable();
        if (freeSpinAvailable != null) {
            int intValue = freeSpinAvailable.intValue();
            ImageFader imageFader = this.fader;
            if (intValue == 1) {
                imageFader.start();
            } else {
                imageFader.stop();
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    private final void initAdapters() {
        DonateScreenBinding donateScreenBinding = this.binding;
        setPage(Pages.MAIN);
        donateScreenBinding.rvCategories.setAdapter(this.categoryAdapter);
        donateScreenBinding.rvCategories.setVerticalScrollBarEnabled(true);
    }

    private final Job setupCollectors(DonateStates donateStates, long j) {
        Job launch$default;
        DonateScreenBinding donateScreenBinding = this.binding;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$setupCollectors$1$1(donateStates, this, j, donateScreenBinding, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$setupCollectors$1$2(donateStates, this, j, donateScreenBinding, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$setupCollectors$1$3(donateStates, this, j, null), 3, null);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$setupCollectors$1$4(donateStates, this, j, null), 3, null);
        return launch$default;
    }

    private final void setupListeners() {
        final DonateScreenBinding donateScreenBinding = this.binding;
        donateScreenBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateScreen.setupListeners$lambda$0$0(view);
            }
        });
        donateScreenBinding.topBar.btnEvent.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateScreen.setupListeners$lambda$0$1(DonateScreen.this, view);
            }
        });
        donateScreenBinding.topBar.btnAddMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateScreen.setupListeners$lambda$0$2(DonateScreenBinding.this, this, view);
            }
        });
        donateScreenBinding.topBar.btnAddAzCoins.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateScreen.setupListeners$lambda$0$3(DonateScreenBinding.this, this, view);
            }
        });
        donateScreenBinding.topBar.btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DonateScreen.setupListeners$lambda$0$4(DonateScreen.this, view);
            }
        });
    }

    public static final void setupListeners$lambda$0$1(DonateScreen donateScreen, View view) {
        donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 0, 2);
    }

    public static final void setupListeners$lambda$0$2(DonateScreenBinding donateScreenBinding, DonateScreen donateScreen, View view) {
        FrameLayout pagesContainer = donateScreenBinding.pagesContainer;
        Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
        if (pagesContainer.getVisibility() == 0) {
            if (donateScreen.isRubAccountAvailable()) {
                int donateRubCategoryId = DonateUtilsKt.getDonateRubCategoryId();
                if (donateScreen.isCurrentPurchaseCategory(donateRubCategoryId)) {
                    return;
                }
                if (UtilsKt.isArizonaType()) {
                    donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 0, 8);
                } else {
                    donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 1, 2);
                }
                donateScreen.openPurchaseCategory(donateRubCategoryId);
                return;
            }
            donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 1, 2);
            donateScreen.openReverseDialog(null);
        }
    }

    public static final void setupListeners$lambda$0$3(DonateScreenBinding donateScreenBinding, DonateScreen donateScreen, View view) {
        Object obj;
        int id;
        FrameLayout pagesContainer = donateScreenBinding.pagesContainer;
        Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
        if (pagesContainer.getVisibility() == 0) {
            if (UtilsKt.isArizonaType()) {
                id = 10;
            } else {
                List<DonateCategoryModelUi> currentList = donateScreen.categoryAdapter.getCurrentList();
                Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                Iterator<T> it = currentList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((DonateCategoryModelUi) obj).getTitle(), "Деньги (скрытый)")) {
                        break;
                    }
                }
                DonateCategoryModelUi donateCategoryModelUi = (DonateCategoryModelUi) obj;
                id = donateCategoryModelUi != null ? donateCategoryModelUi.getId() : 13;
            }
            if (UtilsKt.isArizonaType() && donateScreen.isCurrentPurchaseCategory(id)) {
                return;
            }
            donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 2, 2);
            Log.d(donateScreen.getCLASS_TAG(), "setupListeners: " + id);
            donateScreen.categoryAdapter.rateCategory();
            donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), id, 4);
            donateScreen.openPurchaseCategory(id);
        }
    }

    public static final void setupListeners$lambda$0$4(DonateScreen donateScreen, View view) {
        donateScreen.getNotifier().clickedWrapper(donateScreen.getBackendID(), 3, 2);
        if (UtilsKt.isArizonaType()) {
            donateScreen.setVisibility(false);
            donateScreen.getNotifier().requestRemoveUIElement(donateScreen);
        }
    }

    private final void sendDialogData(DonateBoostModelUi donateBoostModelUi) {
        DonatePage donatePage;
        if (UtilsKt.isArizonaType() || donateBoostModelUi.isRubAccount()) {
            DonatePage donatePage2 = this.pages.get(Pages.DIALOG);
            if (donatePage2 != null) {
                donatePage2.onBackendMessage(DonateSubIds.DIALOG_INIT.getSubIds(), StringKt.toStringJson(donateBoostModelUi));
                return;
            }
            return;
        }
        DonateBoostModelUi donateBoostModelUi2 = this.dialogModel;
        if (donateBoostModelUi2 == null || (donatePage = this.pages.get(Pages.DIALOG)) == null) {
            return;
        }
        donatePage.onBackendMessage(DonateSubIds.DIALOG_INIT.getSubIds(), StringKt.toStringJson(DonateBoostModelUi.copy$default(donateBoostModelUi2, new DonateRateModel(1, this.x), 0L, null, true, this.x, 0L, null, null, false, 486, null)));
    }

    public final void onCategoryClick(DonateCategoryModelUi donateCategoryModelUi) {
        if (this.states != null) {
            this.hasInitializedCategory = true;
            selectCategory(donateCategoryModelUi, true);
        }
    }

    public final void selectCategory(DonateCategoryModelUi donateCategoryModelUi, boolean z) {
        DonateScreenBinding donateScreenBinding = this.binding;
        DonateStates donateStates = this.states;
        if (donateStates == null) {
            return;
        }
        long j = this.sessionGeneration;
        this.selectedCategoryId = Integer.valueOf(donateCategoryModelUi.getId());
        LinearLayout errorPlaceholderItems = donateScreenBinding.errorPlaceholderItems;
        Intrinsics.checkNotNullExpressionValue(errorPlaceholderItems, "errorPlaceholderItems");
        errorPlaceholderItems.setVisibility(8);
        this.isChangeCategory = true;
        GridTemplateType m11936getGridTemplateType = donateCategoryModelUi.m11936getGridTemplateType();
        if (m11936getGridTemplateType == GridTemplateType.AUCTION) {
            setPage(Pages.AUCTION);
            return;
        }
        if (z) {
            getNotifier().clickedWrapper(getBackendID(), donateCategoryModelUi.getId(), 4);
        }
        Log.d("TAG", "selectCategory: " + donateCategoryModelUi.getId());
        FrameLayout pagesContainer = donateScreenBinding.pagesContainer;
        Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
        pagesContainer.setVisibility(4);
        ProgressBar pageProgressBar = donateScreenBinding.pageProgressBar;
        Intrinsics.checkNotNullExpressionValue(pageProgressBar, "pageProgressBar");
        pageProgressBar.setVisibility(0);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$selectCategory$1$1(this, donateStates, j, donateCategoryModelUi, null), 3, null);
        int i = WhenMappings.$EnumSwitchMapping$0[m11936getGridTemplateType.ordinal()];
        if (i == 1) {
            setPage(Pages.MAIN);
        } else if (i == 2) {
            setPage(Pages.ORDINARY);
        } else if (i == 3) {
            setPage(Pages.PURCHASE);
        } else if (i == 4) {
            setPage(Pages.PAYPASS);
        } else if (i != 5) {
            throw new NoWhenBranchMatchedException();
        } else {
            setPage(Pages.AUCTION);
        }
    }

    private final void openPurchaseCategory(int i) {
        DonateScreenBinding donateScreenBinding = this.binding;
        DonateStates donateStates = this.states;
        if (donateStates == null) {
            return;
        }
        long j = this.sessionGeneration;
        if (isCurrentPurchaseCategory(i)) {
            this.pendingOpenCategoryId = null;
            return;
        }
        this.pendingOpenCategoryId = null;
        this.hasInitializedCategory = true;
        this.selectedCategoryId = Integer.valueOf(i);
        this.categoryAdapter.selectItemById(i);
        FrameLayout pagesContainer = donateScreenBinding.pagesContainer;
        Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
        pagesContainer.setVisibility(4);
        ProgressBar pageProgressBar = donateScreenBinding.pageProgressBar;
        Intrinsics.checkNotNullExpressionValue(pageProgressBar, "pageProgressBar");
        pageProgressBar.setVisibility(0);
        LinearLayout errorPlaceholderItems = donateScreenBinding.errorPlaceholderItems;
        Intrinsics.checkNotNullExpressionValue(errorPlaceholderItems, "errorPlaceholderItems");
        errorPlaceholderItems.setVisibility(8);
        this.isChangeCategory = true;
        setPage(Pages.PURCHASE);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DonateScreen$openPurchaseCategory$1$1(this, donateStates, j, i, null), 3, null);
    }

    private final boolean isCurrentPurchaseCategory(int i) {
        Integer num;
        if (this.hasInitializedCategory && this.currentPage == Pages.PURCHASE && (num = this.selectedCategoryId) != null && num.intValue() == i) {
            FrameLayout pagesContainer = this.binding.pagesContainer;
            Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
            return pagesContainer.getVisibility() == 0;
        }
        return false;
    }

    private final boolean isTopBarPurchaseCategory(int i) {
        return i == 10 || i == DonateUtilsKt.getDonateRubCategoryId();
    }

    private final boolean isRubAccountAvailable() {
        if (UtilsKt.isArizonaType()) {
            return true;
        }
        List<DonateCategoryModelUi> list = this.categories;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (DonateCategoryModelUi donateCategoryModelUi : list) {
            if (donateCategoryModelUi.getId() == 15) {
                return true;
            }
        }
        return false;
    }

    public final DonatePurchasePage purchasePage() {
        DonatePage donatePage = this.pages.get(Pages.PURCHASE);
        Intrinsics.checkNotNull(donatePage, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.donate.presentation.pages.DonatePurchasePage");
        return (DonatePurchasePage) donatePage;
    }

    private final DonateAuctionPage auctionPage() {
        DonatePage donatePage = this.pages.get(Pages.AUCTION);
        Intrinsics.checkNotNull(donatePage, "null cannot be cast to non-null type ru.mrlargha.commonui.elements.donate.presentation.pages.DonateAuctionPage");
        return (DonateAuctionPage) donatePage;
    }

    static void openReverseDialog$default(DonateScreen donateScreen, DonateItemModelUi donateItemModelUi, int i, Object obj) {
        if ((i & 1) != 0) {
            donateItemModelUi = null;
        }
        donateScreen.openReverseDialog(donateItemModelUi);
    }

    private final void openReverseDialog(DonateItemModelUi donateItemModelUi) {
        DonatePage donatePage;
        DonateRateModel donateRateModel;
        setPage(Pages.DIALOG);
        if (donateItemModelUi == null) {
            DonateBoostModelUi donateBoostModelUi = this.dialogModel;
            if (donateBoostModelUi == null || (donatePage = this.pages.get(Pages.DIALOG)) == null) {
                return;
            }
            int subIds = DonateSubIds.DIALOG_INIT.getSubIds();
            DonateBoostModelUi donateBoostModelUi2 = this.dialogModel;
            long boost = donateBoostModelUi2 != null ? donateBoostModelUi2.getBoost() : 0L;
            DonateItemType donateItemType = DonateItemType.RATE;
            DonateBoostModelUi donateBoostModelUi3 = this.dialogModel;
            if (donateBoostModelUi3 == null || (donateRateModel = donateBoostModelUi3.getRate()) == null) {
                donateRateModel = new DonateRateModel(1, 1L);
            }
            donatePage.onBackendMessage(subIds, StringKt.toStringJson(DonateBoostModelUi.copy$default(donateBoostModelUi, donateRateModel, 0L, null, false, boost, 0L, donateItemType, null, false, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, null)));
            return;
        }
        DonatePage donatePage2 = this.pages.get(Pages.DIALOG);
        if (donatePage2 != null) {
            donatePage2.onBackendMessage(DonateSubIds.DIALOG_INIT.getSubIds(), StringKt.toStringJson(new DonateBoostModelUi(new DonateRateModel(1, donateItemModelUi.getTotalEarnings() >= 1 ? donateItemModelUi.getTotalEarnings() : 1L), 0L, CollectionsKt.emptyList(), false, 0L, 0L, donateItemModelUi.getItemType(), null, donateItemModelUi.getCategoryId() == DonateUtilsKt.getDonateRubCategoryId(), 128, null)));
        }
    }

    private final void setPage(Pages pages) {
        DonateScreenBinding donateScreenBinding = this.binding;
        Log.i(DonateUtilsKt.DONATE_TAG, "setPage: " + pages + " ");
        if (pages != Pages.DIALOG) {
            if (this.currentPage == Pages.PAYPASS && pages != Pages.PAYPASS) {
                DonatePage donatePage = this.pages.get(Pages.PAYPASS);
                DonatePayPass donatePayPass = donatePage instanceof DonatePayPass ? (DonatePayPass) donatePage : null;
                if (donatePayPass != null) {
                    donatePayPass.onHidden();
                }
            }
            if (this.currentPage == Pages.AUCTION && pages != Pages.AUCTION) {
                auctionPage().onPageLeft();
            }
            this.currentPage = pages;
            LinearLayout root = donateScreenBinding.mainPage.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(Pages.MAIN != pages ? 8 : 0);
            RecyclerView root2 = donateScreenBinding.ordinaryPage.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.setVisibility(Pages.ORDINARY != pages ? 4 : 0);
            LinearLayout root3 = donateScreenBinding.purchasePage.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            root3.setVisibility(Pages.PURCHASE != pages ? 8 : 0);
            FrameLayout root4 = donateScreenBinding.payPassPage.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
            root4.setVisibility(Pages.PAYPASS != pages ? 8 : 0);
            LinearLayout root5 = donateScreenBinding.auctionPage.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            root5.setVisibility(Pages.AUCTION != pages ? 8 : 0);
            if (pages == Pages.PAYPASS) {
                DonatePage donatePage2 = this.pages.get(Pages.PAYPASS);
                DonatePayPass donatePayPass2 = donatePage2 instanceof DonatePayPass ? (DonatePayPass) donatePage2 : null;
                if (donatePayPass2 != null) {
                    donatePayPass2.onPageSelected();
                }
            }
            if (pages == Pages.AUCTION) {
                auctionPage().onPageSelected();
            }
        }
        FrameLayout root6 = donateScreenBinding.replenishmentDialogPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
        root6.setVisibility(Pages.DIALOG != pages ? 8 : 0);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen$Pages;", "", "hasOwnState", "", "<init>", "(Ljava/lang/String;IZ)V", "getHasOwnState", "()Z", "NONE", "MAIN", "ORDINARY", "PURCHASE", "PAYPASS", "AUCTION", "DIALOG", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Pages {
        private static final EnumEntries $ENTRIES;
        private static final Pages[] $VALUES;
        private final boolean hasOwnState;
        public static final Pages NONE = new Pages("NONE", 0, false, 1, null);
        public static final Pages MAIN = new Pages("MAIN", 1, false, 1, null);
        public static final Pages ORDINARY = new Pages("ORDINARY", 2, false, 1, null);
        public static final Pages PURCHASE = new Pages("PURCHASE", 3, false, 1, null);
        public static final Pages PAYPASS = new Pages("PAYPASS", 4, true);
        public static final Pages AUCTION = new Pages("AUCTION", 5, true);
        public static final Pages DIALOG = new Pages("DIALOG", 6, false, 1, null);

        private static final Pages[] $values() {
            return new Pages[]{NONE, MAIN, ORDINARY, PURCHASE, PAYPASS, AUCTION, DIALOG};
        }

        public static EnumEntries<Pages> getEntries() {
            return $ENTRIES;
        }

        public static Pages valueOf(String str) {
            return (Pages) Enum.valueOf(Pages.class, str);
        }

        public static Pages[] values() {
            return (Pages[]) $VALUES.clone();
        }

        private Pages(String str, int i, boolean z) {
            this.hasOwnState = z;
        }

        Pages(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 1) != 0 ? false : z);
        }

        public final boolean getHasOwnState() {
            return this.hasOwnState;
        }

        static {
            Pages[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen$Companion;", "", "<init>", "()V", "DONATE_AZ_COINS_CATEGORY_ID", "", "AUCTION_BADGE_TICK_MS", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/donate/presentation/DonateScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.ARIZONA_DONATE_SHOP);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new DonateScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Override
    public void itemReadyToShow() {
        DonateScreenBinding donateScreenBinding = this.binding;
        final long j = this.sessionGeneration;
        if (this.states != null) {
            this.isChangeCategory = false;
            FrameLayout pagesContainer = donateScreenBinding.pagesContainer;
            Intrinsics.checkNotNullExpressionValue(pagesContainer, "pagesContainer");
            pagesContainer.setVisibility(0);
            donateScreenBinding.pagesContainer.post(new Runnable() {
                @Override
                public final void run() {
                    DonateScreen.itemReadyToShow$lambda$0$0(DonateScreen.this, j);
                }
            });
        }
    }

    public static final void itemReadyToShow$lambda$0$0(DonateScreen donateScreen, long j) {
        if (donateScreen.sessionGeneration != j) {
            return;
        }
        ProgressBar pageProgressBar = donateScreen.binding.pageProgressBar;
        Intrinsics.checkNotNullExpressionValue(pageProgressBar, "pageProgressBar");
        pageProgressBar.setVisibility(8);
    }

    @Override
    public void onRemovedFromStore(UIElementEvictionReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.fader.stop();
        stopSession();
        super.onRemovedFromStore(reason);
    }
}
