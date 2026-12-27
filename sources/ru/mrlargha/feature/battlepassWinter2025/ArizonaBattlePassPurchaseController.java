package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Picasso;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaLevelPackage;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumPrize;
import ru.mrlargha.feature.battlepassWinter2025.data.BpModalWindowModel;
import ru.mrlargha.feature.battlepassWinter2025.data.MainBattlePassInfo;
import ru.mrlargha.ui.kit.ParseColoredTextKt;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u0088\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001Bx\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012K\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\u001dJ\u0014\u00107\u001a\u00020\r2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\"0\u001fJ\u0014\u00109\u001a\u00020\r2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0014\u0010;\u001a\u00020\r2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020$0\u001fJ\u000e\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020(J\u0006\u0010?\u001a\u00020\rJ\u0006\u0010@\u001a\u00020\rJ\u0006\u0010A\u001a\u00020\rJ\u000e\u0010B\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010C\u001a\u00020\rJ\u0006\u0010D\u001a\u00020\rJ\u0010\u0010E\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010-J\u0006\u0010G\u001a\u00020\rJ\u0006\u0010H\u001a\u00020\rJ\b\u0010I\u001a\u00020\rH\u0002J\b\u0010J\u001a\u00020\rH\u0002JC\u0010K\u001a\u00020\r2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u00062\b\u0010R\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010SJ\u0018\u0010T\u001a\u00020\r2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u0018H\u0002J\u0010\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u0006H\u0002J\u0017\u0010Z\u001a\u00020\r2\b\u0010[\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010\\J\u0017\u0010]\u001a\u00020\r2\b\u0010[\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010\\J\u0010\u0010^\u001a\u00020\r2\u0006\u0010F\u001a\u00020-H\u0002J\u0017\u0010_\u001a\u00020\r2\b\u0010[\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0002\u0010\\J\u0010\u0010`\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u0006H\u0002J\b\u0010a\u001a\u00020\rH\u0002J\b\u0010b\u001a\u00020\rH\u0002J\b\u0010c\u001a\u00020\rH\u0002J\b\u0010d\u001a\u00020\rH\u0002J\u0010\u0010e\u001a\u00020\r2\u0006\u0010f\u001a\u00020\u0006H\u0002J\b\u0010g\u001a\u00020\rH\u0002J\b\u0010h\u001a\u00020\rH\u0002J\b\u0010i\u001a\u00020\u0018H\u0002J\b\u0010j\u001a\u00020\u0018H\u0002J\u000f\u0010k\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010lJ\u000f\u0010m\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010lJ\b\u0010n\u001a\u00020\rH\u0002J\u0010\u0010o\u001a\u00020\r2\u0006\u0010F\u001a\u00020-H\u0002J\u0012\u0010p\u001a\u0004\u0018\u00010\u000b2\u0006\u0010F\u001a\u00020-H\u0002J\b\u0010q\u001a\u00020\rH\u0002J\b\u0010r\u001a\u00020\rH\u0002J\b\u0010s\u001a\u00020\rH\u0002J\b\u0010t\u001a\u00020\u0018H\u0002J\b\u0010u\u001a\u00020\rH\u0002J\b\u0010v\u001a\u00020\u0018H\u0002J\b\u0010w\u001a\u00020\rH\u0002J\u0010\u0010x\u001a\u00020\u00182\u0006\u0010y\u001a\u00020-H\u0002J\u0017\u0010z\u001a\u0004\u0018\u00010(2\u0006\u0010F\u001a\u00020-H\u0002¢\u0006\u0002\u0010{J\u0010\u0010|\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020(H\u0002J\u0010\u0010~\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020(H\u0002J\b\u0010\u007f\u001a\u00020\rH\u0002J\t\u0010\u0080\u0001\u001a\u00020\rH\u0002J\t\u0010\u0081\u0001\u001a\u00020\rH\u0002J\u0018\u0010\u0082\u0001\u001a\u00020\r2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J\t\u0010\u0084\u0001\u001a\u00020(H\u0002J\u001b\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001f*\t\u0012\u0005\u0012\u00030\u0086\u00010\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u000e\u0010+\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006\u0089\u0001"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassPurchaseController;", "", "views", "Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "onClick", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_ID, "subId", "", "message", "", "onRefreshPremium", "Lkotlin/Function0;", "onModalVisibilityChanged", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "mainHandler", "Landroid/os/Handler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "disposed", "", "visible", "page", "Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassPurchaseController$Page;", "mainInfo", "Lru/mrlargha/feature/battlepassWinter2025/data/MainBattlePassInfo;", "premiumOffers", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOffer;", "premiumCards", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumCard;", "levelPackages", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLevelPackage;", "selectedLevels", "Ljava/lang/Integer;", "premiumDeadline", "", "premiumRefreshSentForDeadline", "Ljava/lang/Long;", "cooldownDeadline", "modal", "Lru/mrlargha/feature/battlepassWinter2025/data/BpModalWindowModel;", "modalVisible", "premiumTimerJob", "Lkotlinx/coroutines/Job;", "cooldownTimerJob", "modalTimerJob", "isModalVisible", "()Z", "updateMain", "info", "bindPremiumCards", "cards", "bindPremium", "offers", "bindLevels", "packages", "updateCooldown", "deadlineSeconds", "showPremium", "showLevels", "hidePages", "setVisible", "resume", "hide", "showModal", CommonUrlParts.MODEL, "closeByServer", "dispose", "renderPremium", "renderLevels", "bindPrice", "priceText", "Landroid/widget/TextView;", "basePriceText", "discountText", FirebaseAnalytics.Param.PRICE, "basePrice", FirebaseAnalytics.Param.DISCOUNT, "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "stylePremiumOption", "option", "Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumOptionViews;", "selected", "optionLabel", "levels", "renderPremiumTimer", "remainingSeconds", "(Ljava/lang/Long;)V", "renderCooldown", "bindModal", "renderModalTimer", "selectLevels", "buyPremium", "buyPremiumPlus", "giftPremium", "giftPremiumPlus", "buyLevelPackage", FirebaseAnalytics.Param.INDEX, "acceptModal", "closeModal", "canBuyPremium", "canBuyPremiumPlus", "selectedBuyableLevels", "()Ljava/lang/Integer;", "selectedGiftLevels", "closeByServerInternal", "loadModalImage", "modalImageUrl", "restartActiveTimers", "resumeTimers", "restartPremiumTimer", "updatePremiumTimer", "restartCooldownTimer", "updateCooldownTimer", "restartModalTimer", "updateModalTimer", UpdateServiceContract.BundleKey.CURRENT, "modalRemainingSeconds", "(Lru/mrlargha/feature/battlepassWinter2025/data/BpModalWindowModel;)Ljava/lang/Long;", "formatDuration", "totalSeconds", "formatMinutes", "stopPremiumTimer", "stopCooldownTimer", "stopModalTimer", "onMain", "block", "nowSeconds", "validOptions", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumOption;", "Page", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaBattlePassPurchaseController {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int DEFAULT_LEVELS = 10;
    private static final List<Integer> LEVEL_OPTIONS;
    @Deprecated
    public static final int LEVEL_PACKAGE_AVAILABLE = 1;
    @Deprecated
    public static final int OPTION_AVAILABLE = 1;
    @Deprecated
    public static final int PREMIUM_AVAILABLE = 0;
    @Deprecated
    public static final int PREMIUM_PLUS = 2;
    @Deprecated
    public static final int REMAINING_HINT_LEVEL = 80;
    @Deprecated
    public static final int SELECTED_OPTION_GRADIENT_ANGLE = 90;
    private static final Set<Integer> SUPPORTED_LEVELS;
    private long cooldownDeadline;
    private Job cooldownTimerJob;
    private boolean disposed;
    private List<ArizonaLevelPackage> levelPackages;
    private final Handler mainHandler;
    private MainBattlePassInfo mainInfo;
    private BpModalWindowModel modal;
    private Job modalTimerJob;
    private boolean modalVisible;
    private final Function3<Integer, Integer, String, Unit> onClick;
    private final Function0<Unit> onModalVisibilityChanged;
    private final Function0<Unit> onRefreshPremium;
    private Page page;
    private List<ArizonaPremiumCard> premiumCards;
    private long premiumDeadline;
    private List<ArizonaPremiumOffer> premiumOffers;
    private Long premiumRefreshSentForDeadline;
    private Job premiumTimerJob;
    private final CoroutineScope scope;
    private Integer selectedLevels;
    private final WildNightBattlePassViews views;
    private boolean visible;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Page.values().length];
            try {
                iArr[Page.PREMIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Page.LEVELS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Page.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ArizonaBattlePassPurchaseController(WildNightBattlePassViews views, Function3<? super Integer, ? super Integer, ? super String, Unit> onClick, Function0<Unit> onRefreshPremium, Function0<Unit> onModalVisibilityChanged) {
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onRefreshPremium, "onRefreshPremium");
        Intrinsics.checkNotNullParameter(onModalVisibilityChanged, "onModalVisibilityChanged");
        this.views = views;
        this.onClick = onClick;
        this.onRefreshPremium = onRefreshPremium;
        this.onModalVisibilityChanged = onModalVisibilityChanged;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.page = Page.NONE;
        this.premiumOffers = CollectionsKt.emptyList();
        this.levelPackages = CollectionsKt.emptyList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassPurchaseController$Page;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "PREMIUM", "LEVELS", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Page {
        private static final EnumEntries $ENTRIES;
        private static final Page[] $VALUES;
        public static final Page NONE = new Page("NONE", 0);
        public static final Page PREMIUM = new Page("PREMIUM", 1);
        public static final Page LEVELS = new Page("LEVELS", 2);

        private static final Page[] $values() {
            return new Page[]{NONE, PREMIUM, LEVELS};
        }

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        private Page(String str, int i) {
        }

        static {
            Page[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final boolean isModalVisible() {
        return this.modalVisible;
    }

    public final void updateMain(final MainBattlePassInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.updateMain$lambda$0(ArizonaBattlePassPurchaseController.this, info);
            }
        });
    }

    static final Unit updateMain$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, MainBattlePassInfo mainBattlePassInfo) {
        arizonaBattlePassPurchaseController.mainInfo = mainBattlePassInfo;
        arizonaBattlePassPurchaseController.renderPremium();
        arizonaBattlePassPurchaseController.renderLevels();
        arizonaBattlePassPurchaseController.restartActiveTimers();
        return Unit.INSTANCE;
    }

    public final void bindPremiumCards(final List<ArizonaPremiumCard> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.bindPremiumCards$lambda$0(ArizonaBattlePassPurchaseController.this, cards);
            }
        });
    }

    static final Unit bindPremiumCards$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, List list) {
        arizonaBattlePassPurchaseController.premiumCards = CollectionsKt.take(list, 2);
        arizonaBattlePassPurchaseController.renderPremium();
        return Unit.INSTANCE;
    }

    public final void bindPremium(final List<ArizonaPremiumOffer> offers) {
        Intrinsics.checkNotNullParameter(offers, "offers");
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.bindPremium$lambda$0(ArizonaBattlePassPurchaseController.this, offers);
            }
        });
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit bindPremium$lambda$0(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController r6, java.util.List r7) {
        /*
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r0 = 2
            java.util.List r7 = kotlin.collections.CollectionsKt.take(r7, r0)
            r6.premiumOffers = r7
            r0 = 1
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer r7 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer) r7
            r1 = 0
            if (r7 == 0) goto L18
            java.util.List r7 = r7.getOptions()
            goto L19
        L18:
            r7 = r1
        L19:
            if (r7 != 0) goto L1f
            java.util.List r7 = kotlin.collections.CollectionsKt.emptyList()
        L1f:
            java.util.List r7 = r6.validOptions(r7)
            java.lang.Integer r2 = r6.selectedLevels
            if (r2 == 0) goto L61
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = r7
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L3f
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3f
            goto L5d
        L3f:
            java.util.Iterator r4 = r4.iterator()
        L43:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5d
            java.lang.Object r5 = r4.next()
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption r5 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption) r5
            java.lang.Integer r5 = r5.getLevels()
            if (r5 != 0) goto L56
            goto L43
        L56:
            int r5 = r5.intValue()
            if (r5 != r3) goto L43
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r2 == 0) goto L61
            goto La0
        L61:
            r2 = r7
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L68:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L85
            java.lang.Object r3 = r2.next()
            r4 = r3
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption r4 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption) r4
            java.lang.Integer r4 = r4.getLevels()
            if (r4 != 0) goto L7c
            goto L68
        L7c:
            int r4 = r4.intValue()
            r5 = 10
            if (r4 != r5) goto L68
            goto L86
        L85:
            r3 = r1
        L86:
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption r3 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption) r3
            if (r3 == 0) goto L8f
            java.lang.Integer r2 = r3.getLevels()
            goto L90
        L8f:
            r2 = r1
        L90:
            if (r2 != 0) goto La0
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption r7 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOption) r7
            if (r7 == 0) goto L9f
            java.lang.Integer r2 = r7.getLevels()
            goto La0
        L9f:
            r2 = r1
        La0:
            r6.selectedLevels = r2
            java.util.List<ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer> r7 = r6.premiumOffers
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer r7 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumOffer) r7
            r2 = 0
            if (r7 == 0) goto Lc7
            java.lang.Long r7 = r7.getPersonalDiscountUntil()
            if (r7 == 0) goto Lc7
            r0 = r7
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lc0
            goto Lc1
        Lc0:
            r7 = r1
        Lc1:
            if (r7 == 0) goto Lc7
            long r2 = r7.longValue()
        Lc7:
            long r4 = r6.premiumDeadline
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto Lcf
            r6.premiumRefreshSentForDeadline = r1
        Lcf:
            r6.premiumDeadline = r2
            r6.renderPremium()
            r6.restartPremiumTimer()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.bindPremium$lambda$0(ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController, java.util.List):kotlin.Unit");
    }

    public final void bindLevels(final List<ArizonaLevelPackage> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.bindLevels$lambda$0(ArizonaBattlePassPurchaseController.this, packages);
            }
        });
    }

    static final Unit bindLevels$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, List list) {
        arizonaBattlePassPurchaseController.levelPackages = list;
        arizonaBattlePassPurchaseController.renderLevels();
        arizonaBattlePassPurchaseController.restartCooldownTimer();
        return Unit.INSTANCE;
    }

    public final void updateCooldown(final long j) {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.updateCooldown$lambda$0(ArizonaBattlePassPurchaseController.this, j);
            }
        });
    }

    static final Unit updateCooldown$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, long j) {
        Long valueOf = Long.valueOf(j);
        if (valueOf.longValue() <= 0) {
            valueOf = null;
        }
        arizonaBattlePassPurchaseController.cooldownDeadline = valueOf != null ? valueOf.longValue() : 0L;
        arizonaBattlePassPurchaseController.renderLevels();
        arizonaBattlePassPurchaseController.restartCooldownTimer();
        return Unit.INSTANCE;
    }

    public final void showPremium() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.showPremium$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit showPremium$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        arizonaBattlePassPurchaseController.page = Page.PREMIUM;
        arizonaBattlePassPurchaseController.views.showPremium(true);
        arizonaBattlePassPurchaseController.views.showLevels(false);
        arizonaBattlePassPurchaseController.renderPremium();
        arizonaBattlePassPurchaseController.restartPremiumTimer();
        arizonaBattlePassPurchaseController.stopCooldownTimer();
        return Unit.INSTANCE;
    }

    public final void showLevels() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.showLevels$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit showLevels$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        arizonaBattlePassPurchaseController.page = Page.LEVELS;
        arizonaBattlePassPurchaseController.views.showPremium(false);
        arizonaBattlePassPurchaseController.views.showLevels(true);
        arizonaBattlePassPurchaseController.renderLevels();
        arizonaBattlePassPurchaseController.restartCooldownTimer();
        arizonaBattlePassPurchaseController.stopPremiumTimer();
        return Unit.INSTANCE;
    }

    public final void hidePages() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.hidePages$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit hidePages$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        arizonaBattlePassPurchaseController.page = Page.NONE;
        arizonaBattlePassPurchaseController.views.showPremium(false);
        arizonaBattlePassPurchaseController.views.showLevels(false);
        arizonaBattlePassPurchaseController.stopPremiumTimer();
        arizonaBattlePassPurchaseController.stopCooldownTimer();
        return Unit.INSTANCE;
    }

    public final void setVisible(final boolean z) {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.setVisible$lambda$0(ArizonaBattlePassPurchaseController.this, z);
            }
        });
    }

    static final Unit setVisible$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, boolean z) {
        if (arizonaBattlePassPurchaseController.visible == z) {
            if (z) {
                arizonaBattlePassPurchaseController.restartActiveTimers();
            }
            return Unit.INSTANCE;
        }
        arizonaBattlePassPurchaseController.visible = z;
        if (z) {
            arizonaBattlePassPurchaseController.resumeTimers();
        } else {
            arizonaBattlePassPurchaseController.stopPremiumTimer();
            arizonaBattlePassPurchaseController.stopCooldownTimer();
            arizonaBattlePassPurchaseController.stopModalTimer();
            arizonaBattlePassPurchaseController.renderPremiumTimer(null);
            arizonaBattlePassPurchaseController.renderCooldown(null);
            if (arizonaBattlePassPurchaseController.modalVisible) {
                arizonaBattlePassPurchaseController.renderModalTimer(null);
            }
        }
        return Unit.INSTANCE;
    }

    public final void resume() {
        setVisible(true);
    }

    public final void hide() {
        setVisible(false);
    }

    public final void showModal(final BpModalWindowModel bpModalWindowModel) {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.showModal$lambda$0(BpModalWindowModel.this, this);
            }
        });
    }

    static final Unit showModal$lambda$0(BpModalWindowModel bpModalWindowModel, ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (bpModalWindowModel == null) {
            arizonaBattlePassPurchaseController.closeByServerInternal();
            return Unit.INSTANCE;
        }
        boolean z = arizonaBattlePassPurchaseController.modalVisible;
        arizonaBattlePassPurchaseController.modal = bpModalWindowModel;
        arizonaBattlePassPurchaseController.modalVisible = true;
        arizonaBattlePassPurchaseController.bindModal(bpModalWindowModel);
        arizonaBattlePassPurchaseController.loadModalImage(bpModalWindowModel);
        if (!z) {
            arizonaBattlePassPurchaseController.onModalVisibilityChanged.invoke();
        }
        arizonaBattlePassPurchaseController.restartModalTimer();
        return Unit.INSTANCE;
    }

    public final void closeByServer() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.closeByServer$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit closeByServer$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        arizonaBattlePassPurchaseController.closeByServerInternal();
        return Unit.INSTANCE;
    }

    public final void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.visible = false;
        Job job = this.premiumTimerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.cooldownTimerJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.modalTimerJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.premiumTimerJob = null;
        this.cooldownTimerJob = null;
        this.modalTimerJob = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.mainHandler.removeCallbacksAndMessages(null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderPremium() {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.renderPremium():void");
    }

    static final Unit renderPremium$lambda$1(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, ArizonaPremiumPrize prize) {
        Intrinsics.checkNotNullParameter(prize, "prize");
        Integer id = prize.getId();
        if (id != null) {
            arizonaBattlePassPurchaseController.onClick.invoke(Integer.valueOf(id.intValue()), 43, "");
        }
        return Unit.INSTANCE;
    }

    public static final void renderPremium$lambda$4$0(int i, ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, View view) {
        if (i == 0) {
            arizonaBattlePassPurchaseController.buyPremium();
        } else {
            arizonaBattlePassPurchaseController.buyPremiumPlus();
        }
    }

    public static final void renderPremium$lambda$4$1(int i, ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, View view) {
        if (i == 0) {
            arizonaBattlePassPurchaseController.giftPremium();
        } else {
            arizonaBattlePassPurchaseController.giftPremiumPlus();
        }
    }

    public static final void renderPremium$lambda$5$1(boolean z, ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, int i, View view) {
        if (z) {
            arizonaBattlePassPurchaseController.selectLevels(i);
        }
    }

    private final void renderLevels() {
        String string;
        Integer status;
        MainBattlePassInfo mainBattlePassInfo = this.mainInfo;
        int level = mainBattlePassInfo != null ? mainBattlePassInfo.getLevel() : 0;
        boolean z = this.mainInfo != null;
        boolean z2 = this.cooldownDeadline > nowSeconds();
        boolean z3 = level >= 90;
        final int i = 0;
        for (Object obj : this.views.getLevels().getPackageViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WildNightLevelPackageViews wildNightLevelPackageViews = (WildNightLevelPackageViews) obj;
            ArizonaLevelPackage arizonaLevelPackage = (ArizonaLevelPackage) CollectionsKt.getOrNull(this.levelPackages, i);
            wildNightLevelPackageViews.getRoot().setVisibility(arizonaLevelPackage != null ? 0 : 8);
            if (arizonaLevelPackage != null) {
                wildNightLevelPackageViews.bind(i, arizonaLevelPackage.getCount());
                bindPrice(wildNightLevelPackageViews.getPriceText(), wildNightLevelPackageViews.getBasePriceText(), wildNightLevelPackageViews.getDiscountText(), arizonaLevelPackage.getPrice(), arizonaLevelPackage.getBasePrice(), arizonaLevelPackage.getDiscount());
                boolean z4 = z && !z3 && (status = arizonaLevelPackage.getStatus()) != null && status.intValue() == 1;
                boolean z5 = z4 && !z2;
                wildNightLevelPackageViews.getRoot().setAlpha(z4 ? 1.0f : 0.55f);
                wildNightLevelPackageViews.getBuyButton().setEnabled(z5);
                wildNightLevelPackageViews.getBuyButton().setAlpha(z5 ? 1.0f : 0.5f);
                TextView buyText = wildNightLevelPackageViews.getBuyText();
                if (z5) {
                    string = this.views.getRoot().getContext().getString(R.string.wild_night_buy);
                } else if (z2) {
                    string = formatDuration(this.cooldownDeadline - nowSeconds());
                } else {
                    string = this.views.getRoot().getContext().getString(R.string.wild_night_locked);
                }
                buyText.setText(string);
                wildNightLevelPackageViews.getBuyButton().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        ArizonaBattlePassPurchaseController.this.buyLevelPackage(i);
                    }
                });
            }
            i = i2;
        }
        Long valueOf = Long.valueOf(this.cooldownDeadline);
        valueOf.longValue();
        if (!z2) {
            valueOf = null;
        }
        renderCooldown(valueOf != null ? Long.valueOf(valueOf.longValue() - nowSeconds()) : null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindPrice(android.widget.TextView r6, android.widget.TextView r7, android.widget.TextView r8, java.lang.Integer r9, java.lang.Integer r10, java.lang.Integer r11) {
        /*
            r5 = this;
            ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViews r5 = r5.views
            android.view.View r5 = r5.getRoot()
            android.content.Context r5 = r5.getContext()
            if (r9 == 0) goto L25
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r0 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_price_rub
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r9 = r5.getString(r0, r9)
            if (r9 == 0) goto L25
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            goto L32
        L25:
            int r9 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_price_dash
            java.lang.String r9 = r5.getString(r9)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
        L32:
            r6.setText(r9)
            r6 = 0
            if (r10 == 0) goto L42
            r9 = r10
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r9 <= 0) goto L42
            goto L43
        L42:
            r10 = r6
        L43:
            r9 = 1
            r0 = 0
            if (r10 == 0) goto L49
            r1 = r9
            goto L4a
        L49:
            r1 = r0
        L4a:
            r2 = r7
            android.view.View r2 = (android.view.View) r2
            r3 = 8
            if (r1 == 0) goto L53
            r4 = r0
            goto L54
        L53:
            r4 = r3
        L54:
            r2.setVisibility(r4)
            if (r1 == 0) goto L60
            int r2 = r7.getPaintFlags()
            r2 = r2 | 16
            goto L66
        L60:
            int r2 = r7.getPaintFlags()
            r2 = r2 & (-17)
        L66:
            r7.setPaintFlags(r2)
            if (r1 == 0) goto L82
            int r10 = r10.intValue()
            int r1 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_price_rub
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r10 = r5.getString(r1, r10)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r7.setText(r10)
        L82:
            if (r11 == 0) goto L8e
            r7 = r11
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 <= 0) goto L8e
            goto L8f
        L8e:
            r11 = r6
        L8f:
            if (r11 == 0) goto L92
            goto L93
        L92:
            r9 = r0
        L93:
            r6 = r8
            android.view.View r6 = (android.view.View) r6
            if (r9 == 0) goto L99
            goto L9a
        L99:
            r0 = r3
        L9a:
            r6.setVisibility(r0)
            if (r11 == 0) goto Lb8
            java.lang.Number r11 = (java.lang.Number) r11
            int r6 = r11.intValue()
            int r7 = ru.mrlargha.feature.battlepassWinter2025.R.string.wild_night_discount
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r5 = r5.getString(r7, r6)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r8.setText(r5)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.ArizonaBattlePassPurchaseController.bindPrice(android.widget.TextView, android.widget.TextView, android.widget.TextView, java.lang.Integer, java.lang.Integer, java.lang.Integer):void");
    }

    private final void stylePremiumOption(WildNightPremiumOptionViews wildNightPremiumOptionViews, boolean z) {
        View root = wildNightPremiumOptionViews.getRoot();
        CustomCardView customCardView = root instanceof CustomCardView ? (CustomCardView) root : null;
        if (customCardView == null) {
            return;
        }
        Context context = ((CustomCardView) wildNightPremiumOptionViews.getRoot()).getContext();
        if (z) {
            CustomCardView.setBackground$default(customCardView, ContextCompat.getColor(context, R.color.wild_night_action_start), ContextCompat.getColor(context, R.color.wild_night_action_end), 90, null, 8, null);
        } else {
            customCardView.setBackground(ContextCompat.getColor(context, R.color.wild_night_premium_plus_chip));
        }
        int color = ContextCompat.getColor(context, z ? R.color.wild_night_action_start : R.color.wild_night_premium_plus_chip_border);
        CustomCardView.setBorder$default(customCardView, color, color, null, 4, null);
        wildNightPremiumOptionViews.getLevelsText().setTextColor(ContextCompat.getColor(context, R.color.wild_night_premium_plus_text));
    }

    public final String optionLabel(int i) {
        if (i == 90) {
            String string = this.views.getRoot().getContext().getString(R.string.wild_night_option_all);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return "+" + i;
    }

    private final void renderPremiumTimer(Long l) {
        TextView personalDiscountText = this.views.getPremium().getPersonalDiscountText();
        personalDiscountText.setVisibility(l != null ? 0 : 8);
        if (l != null) {
            personalDiscountText.setText(this.views.getRoot().getContext().getString(R.string.wild_night_personal_discount, formatMinutes(l.longValue())));
        }
    }

    private final void renderCooldown(Long l) {
        this.views.getLevels().getCooldownText().setVisibility(l != null ? 0 : 8);
        if (l != null) {
            this.views.getLevels().getCooldownText().setText(this.views.getRoot().getContext().getString(R.string.wild_night_cooldown, formatDuration(l.longValue())));
        }
    }

    private final void bindModal(BpModalWindowModel bpModalWindowModel) {
        this.views.showModal(true);
        this.views.getModal().getTitle().setText(bpModalWindowModel.getTitle());
        TextView info = this.views.getModal().getInfo();
        String info2 = bpModalWindowModel.getInfo();
        if (info2 == null) {
            info2 = "";
        }
        info.setText(ParseColoredTextKt.toStyledColoredText(info2, ContextCompat.getColor(this.views.getRoot().getContext(), R.color.wild_night_text)));
        this.views.getModal().getAcceptText().setText(bpModalWindowModel.getButtonAcceptText());
        this.views.getModal().getCloseText().setText(bpModalWindowModel.getButtonCloseText());
        this.views.getModal().getAcceptButton().setVisibility(!StringsKt.isBlank(bpModalWindowModel.getButtonAcceptText()) ? 0 : 8);
        this.views.getModal().getCloseButton().setVisibility(StringsKt.isBlank(bpModalWindowModel.getButtonCloseText()) ? 8 : 0);
        this.views.getModal().getAcceptButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ArizonaBattlePassPurchaseController.this.acceptModal();
            }
        });
        this.views.getModal().getCloseButton().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ArizonaBattlePassPurchaseController.this.closeModal();
            }
        });
        renderModalTimer(modalRemainingSeconds(bpModalWindowModel));
    }

    private final void renderModalTimer(Long l) {
        this.views.getModal().getDiscountTimer().setVisibility(l != null ? 0 : 8);
        if (l != null) {
            this.views.getModal().getDiscountTimer().setText(this.views.getRoot().getContext().getString(R.string.wild_night_modal_discount, formatMinutes(l.longValue())));
        }
    }

    private final void selectLevels(final int i) {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.selectLevels$lambda$0(ArizonaBattlePassPurchaseController.this, i);
            }
        });
    }

    static final Unit selectLevels$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, int i) {
        ArizonaPremiumOffer arizonaPremiumOffer = (ArizonaPremiumOffer) CollectionsKt.getOrNull(arizonaBattlePassPurchaseController.premiumOffers, 1);
        Object obj = null;
        List<ArizonaPremiumOption> options = arizonaPremiumOffer != null ? arizonaPremiumOffer.getOptions() : null;
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        Iterator<T> it = arizonaBattlePassPurchaseController.validOptions(options).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer levels = ((ArizonaPremiumOption) next).getLevels();
            if (levels != null && levels.intValue() == i) {
                obj = next;
                break;
            }
        }
        if (((ArizonaPremiumOption) obj) == null) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassPurchaseController.selectedLevels = Integer.valueOf(i);
        arizonaBattlePassPurchaseController.renderPremium();
        return Unit.INSTANCE;
    }

    private final void buyPremium() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.buyPremium$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit buyPremium$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (arizonaBattlePassPurchaseController.canBuyPremium()) {
            arizonaBattlePassPurchaseController.onClick.invoke(0, 6, "");
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void buyPremiumPlus() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.buyPremiumPlus$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit buyPremiumPlus$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        Integer selectedBuyableLevels = arizonaBattlePassPurchaseController.selectedBuyableLevels();
        if (selectedBuyableLevels == null) {
            return Unit.INSTANCE;
        }
        int intValue = selectedBuyableLevels.intValue();
        if (arizonaBattlePassPurchaseController.canBuyPremiumPlus()) {
            arizonaBattlePassPurchaseController.onClick.invoke(1, 6, String.valueOf(intValue));
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void giftPremium() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.giftPremium$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit giftPremium$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (CollectionsKt.getOrNull(arizonaBattlePassPurchaseController.premiumOffers, 0) == null) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassPurchaseController.onClick.invoke(0, 41, "");
        return Unit.INSTANCE;
    }

    private final void giftPremiumPlus() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.giftPremiumPlus$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit giftPremiumPlus$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        Integer selectedGiftLevels = arizonaBattlePassPurchaseController.selectedGiftLevels();
        if (selectedGiftLevels == null) {
            return Unit.INSTANCE;
        }
        int intValue = selectedGiftLevels.intValue();
        if (CollectionsKt.getOrNull(arizonaBattlePassPurchaseController.premiumOffers, 1) == null) {
            return Unit.INSTANCE;
        }
        arizonaBattlePassPurchaseController.onClick.invoke(1, 41, String.valueOf(intValue));
        return Unit.INSTANCE;
    }

    public final void buyLevelPackage(final int i) {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.buyLevelPackage$lambda$0(i, this);
            }
        });
    }

    static final Unit buyLevelPackage$lambda$0(int i, ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (i < 0 || i >= arizonaBattlePassPurchaseController.levelPackages.size()) {
            return Unit.INSTANCE;
        }
        MainBattlePassInfo mainBattlePassInfo = arizonaBattlePassPurchaseController.mainInfo;
        if (mainBattlePassInfo == null) {
            return Unit.INSTANCE;
        }
        if (mainBattlePassInfo.getLevel() >= 90 || arizonaBattlePassPurchaseController.cooldownDeadline > arizonaBattlePassPurchaseController.nowSeconds()) {
            return Unit.INSTANCE;
        }
        Integer status = arizonaBattlePassPurchaseController.levelPackages.get(i).getStatus();
        if (status != null && status.intValue() == 1) {
            arizonaBattlePassPurchaseController.onClick.invoke(Integer.valueOf(i), 7, "");
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void acceptModal() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.acceptModal$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit acceptModal$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (arizonaBattlePassPurchaseController.modalVisible) {
            arizonaBattlePassPurchaseController.onClick.invoke(0, 19, "");
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void closeModal() {
        onMain(new Function0() {
            @Override
            public final Object invoke() {
                return ArizonaBattlePassPurchaseController.closeModal$lambda$0(ArizonaBattlePassPurchaseController.this);
            }
        });
    }

    static final Unit closeModal$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController) {
        if (arizonaBattlePassPurchaseController.modalVisible) {
            arizonaBattlePassPurchaseController.onClick.invoke(0, 20, "");
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final boolean canBuyPremium() {
        ArizonaPremiumOffer arizonaPremiumOffer;
        Integer status;
        MainBattlePassInfo mainBattlePassInfo = this.mainInfo;
        if (mainBattlePassInfo != null) {
            if ((mainBattlePassInfo != null ? mainBattlePassInfo.getPremium() : 0) == 0 && (arizonaPremiumOffer = (ArizonaPremiumOffer) CollectionsKt.getOrNull(this.premiumOffers, 0)) != null && (status = arizonaPremiumOffer.getStatus()) != null && status.intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean canBuyPremiumPlus() {
        ArizonaPremiumOffer arizonaPremiumOffer;
        Integer status;
        MainBattlePassInfo mainBattlePassInfo = this.mainInfo;
        if (mainBattlePassInfo != null) {
            if ((mainBattlePassInfo != null ? mainBattlePassInfo.getPremium() : 0) < 2 && (arizonaPremiumOffer = (ArizonaPremiumOffer) CollectionsKt.getOrNull(this.premiumOffers, 1)) != null && (status = arizonaPremiumOffer.getStatus()) != null && status.intValue() == 0 && selectedBuyableLevels() != null) {
                return true;
            }
        }
        return false;
    }

    private final Integer selectedBuyableLevels() {
        Object obj;
        Integer available;
        Integer num = this.selectedLevels;
        if (num != null) {
            int intValue = num.intValue();
            ArizonaPremiumOffer arizonaPremiumOffer = (ArizonaPremiumOffer) CollectionsKt.getOrNull(this.premiumOffers, 1);
            List<ArizonaPremiumOption> options = arizonaPremiumOffer != null ? arizonaPremiumOffer.getOptions() : null;
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            Iterator<T> it = validOptions(options).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                ArizonaPremiumOption arizonaPremiumOption = (ArizonaPremiumOption) obj;
                Integer levels = arizonaPremiumOption.getLevels();
                if (levels != null && levels.intValue() == intValue && (available = arizonaPremiumOption.getAvailable()) != null && available.intValue() == 1) {
                    break;
                }
            }
            ArizonaPremiumOption arizonaPremiumOption2 = (ArizonaPremiumOption) obj;
            if (arizonaPremiumOption2 != null) {
                return arizonaPremiumOption2.getLevels();
            }
        }
        return null;
    }

    private final Integer selectedGiftLevels() {
        Object obj;
        Integer num = this.selectedLevels;
        if (num != null) {
            int intValue = num.intValue();
            ArizonaPremiumOffer arizonaPremiumOffer = (ArizonaPremiumOffer) CollectionsKt.getOrNull(this.premiumOffers, 1);
            List<ArizonaPremiumOption> options = arizonaPremiumOffer != null ? arizonaPremiumOffer.getOptions() : null;
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            Iterator<T> it = validOptions(options).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer levels = ((ArizonaPremiumOption) obj).getLevels();
                if (levels != null && levels.intValue() == intValue) {
                    break;
                }
            }
            ArizonaPremiumOption arizonaPremiumOption = (ArizonaPremiumOption) obj;
            if (arizonaPremiumOption != null) {
                return arizonaPremiumOption.getLevels();
            }
        }
        return null;
    }

    private final void closeByServerInternal() {
        boolean z = this.modalVisible;
        if (z || this.modal != null) {
            this.modalVisible = false;
            this.modal = null;
            stopModalTimer();
            this.views.showModal(false);
            if (z) {
                this.onModalVisibilityChanged.invoke();
            }
        }
    }

    private final void loadModalImage(BpModalWindowModel bpModalWindowModel) {
        String modalImageUrl = modalImageUrl(bpModalWindowModel);
        this.views.getModal().getImage().setMaxHeight(this.views.getRoot().getResources().getDimensionPixelSize(bpModalWindowModel.getItemID() != null && bpModalWindowModel.getItemID().intValue() > 0 ? ru.mrlargha.commonui.R.dimen._95sdp : ru.mrlargha.commonui.R.dimen._142sdp));
        Picasso picasso = Picasso.get();
        Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
        PicassoLoadSafeKt.loadSafe(picasso, modalImageUrl).placeholder(ru.mrlargha.commonui.R.drawable.image_placeholder).error(ru.mrlargha.commonui.R.drawable.image_placeholder).into(this.views.getModal().getImage());
    }

    private final String modalImageUrl(BpModalWindowModel bpModalWindowModel) {
        String image;
        String str = StringsKt.trimEnd(FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null), '/') + "/";
        if (bpModalWindowModel.getItemID() == null || bpModalWindowModel.getItemID().intValue() <= 0) {
            String imageSrc = bpModalWindowModel.getImageSrc();
            if (imageSrc != null && !StringsKt.isBlank(imageSrc)) {
                String obj = StringsKt.trim((CharSequence) bpModalWindowModel.getImageSrc()).toString();
                return (StringsKt.startsWith$default(obj, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(obj, "https://", false, 2, (Object) null)) ? obj : str + StringsKt.trimStart(obj, '/');
            }
            String image2 = bpModalWindowModel.getImage();
            if (image2 == null) {
                image2 = "";
            }
            if (StringsKt.isBlank(image2)) {
                return null;
            }
            return str + "systems/battlepass/image_modal/" + StringsKt.trimStart(bpModalWindowModel.getImage() != null ? image : "", '/') + ".webp";
        }
        return str + "assets/images/donate/128/" + bpModalWindowModel.getItemID() + ".webp";
    }

    private final void restartActiveTimers() {
        if (this.visible) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.page.ordinal()];
            if (i == 1) {
                restartPremiumTimer();
                stopCooldownTimer();
            } else if (i == 2) {
                restartCooldownTimer();
                stopPremiumTimer();
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                stopPremiumTimer();
                stopCooldownTimer();
            }
            if (this.modalVisible) {
                restartModalTimer();
            }
        }
    }

    private final void resumeTimers() {
        restartActiveTimers();
        if (this.modalVisible) {
            restartModalTimer();
        }
    }

    private final void restartPremiumTimer() {
        Job launch$default;
        Job job = this.premiumTimerJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        stopPremiumTimer();
        if (this.visible && this.page == Page.PREMIUM) {
            long j = this.premiumDeadline;
            if (j > 0) {
                if (j <= nowSeconds() && !z) {
                    renderPremiumTimer(null);
                    return;
                } else if (updatePremiumTimer()) {
                    launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassPurchaseController$restartPremiumTimer$1(this, null), 3, null);
                    this.premiumTimerJob = launch$default;
                    return;
                } else {
                    return;
                }
            }
        }
        renderPremiumTimer(null);
    }

    public final boolean updatePremiumTimer() {
        long nowSeconds = this.premiumDeadline - nowSeconds();
        if (nowSeconds <= 0) {
            renderPremiumTimer(null);
            Long l = this.premiumRefreshSentForDeadline;
            long j = this.premiumDeadline;
            if (l != null && l.longValue() == j) {
                return false;
            }
            this.premiumRefreshSentForDeadline = Long.valueOf(this.premiumDeadline);
            this.onRefreshPremium.invoke();
            return false;
        }
        renderPremiumTimer(Long.valueOf(nowSeconds));
        return true;
    }

    private final void restartCooldownTimer() {
        Job launch$default;
        stopCooldownTimer();
        if (!this.visible || this.page != Page.LEVELS || this.cooldownDeadline <= 0) {
            renderLevels();
        } else if (updateCooldownTimer()) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassPurchaseController$restartCooldownTimer$1(this, null), 3, null);
            this.cooldownTimerJob = launch$default;
        }
    }

    public final boolean updateCooldownTimer() {
        if (this.cooldownDeadline - nowSeconds() <= 0) {
            this.cooldownDeadline = 0L;
            renderLevels();
            return false;
        }
        renderLevels();
        return true;
    }

    private final void restartModalTimer() {
        Job launch$default;
        stopModalTimer();
        BpModalWindowModel bpModalWindowModel = this.modal;
        if (bpModalWindowModel == null) {
            return;
        }
        if (!this.visible || !this.modalVisible) {
            renderModalTimer(null);
        } else if (updateModalTimer(bpModalWindowModel)) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ArizonaBattlePassPurchaseController$restartModalTimer$1(this, bpModalWindowModel, null), 3, null);
            this.modalTimerJob = launch$default;
        }
    }

    public final boolean updateModalTimer(BpModalWindowModel bpModalWindowModel) {
        Long modalRemainingSeconds = modalRemainingSeconds(bpModalWindowModel);
        renderModalTimer(modalRemainingSeconds);
        return modalRemainingSeconds != null;
    }

    private final Long modalRemainingSeconds(BpModalWindowModel bpModalWindowModel) {
        long nowSeconds = nowSeconds();
        Long discountUntil = bpModalWindowModel.getDiscountUntil();
        if (discountUntil != null) {
            if (discountUntil.longValue() <= nowSeconds) {
                discountUntil = null;
            }
            if (discountUntil != null) {
                return Long.valueOf(discountUntil.longValue() - nowSeconds);
            }
        }
        return null;
    }

    private final String formatDuration(long j) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.ROOT, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(coerceAtLeast / 3600), Long.valueOf((coerceAtLeast % 3600) / 60), Long.valueOf(coerceAtLeast % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String formatMinutes(long j) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        String string = this.views.getRoot().getContext().getString(R.string.wild_night_minutes_seconds, Integer.valueOf((int) (coerceAtLeast / 60)), Integer.valueOf((int) (coerceAtLeast % 60)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void stopPremiumTimer() {
        Job job = this.premiumTimerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.premiumTimerJob = null;
    }

    private final void stopCooldownTimer() {
        Job job = this.cooldownTimerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.cooldownTimerJob = null;
    }

    private final void stopModalTimer() {
        Job job = this.modalTimerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.modalTimerJob = null;
    }

    private final void onMain(final Function0<Unit> function0) {
        if (this.disposed) {
            return;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            this.mainHandler.post(new Runnable() {
                @Override
                public final void run() {
                    ArizonaBattlePassPurchaseController.onMain$lambda$0(ArizonaBattlePassPurchaseController.this, function0);
                }
            });
        }
    }

    static final void onMain$lambda$0(ArizonaBattlePassPurchaseController arizonaBattlePassPurchaseController, Function0 function0) {
        if (arizonaBattlePassPurchaseController.disposed) {
            return;
        }
        function0.invoke();
    }

    private final long nowSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    private final List<ArizonaPremiumOption> validOptions(List<ArizonaPremiumOption> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ArizonaPremiumOption arizonaPremiumOption = (ArizonaPremiumOption) obj;
            if (arizonaPremiumOption.getLevels() != null && SUPPORTED_LEVELS.contains(arizonaPremiumOption.getLevels())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/ArizonaBattlePassPurchaseController$Companion;", "", "<init>", "()V", "SELECTED_OPTION_GRADIENT_ANGLE", "", "DEFAULT_LEVELS", "PREMIUM_AVAILABLE", "PREMIUM_PLUS", "OPTION_AVAILABLE", "LEVEL_PACKAGE_AVAILABLE", "REMAINING_HINT_LEVEL", "LEVEL_OPTIONS", "", "getLEVEL_OPTIONS", "()Ljava/util/List;", "SUPPORTED_LEVELS", "", "getSUPPORTED_LEVELS", "()Ljava/util/Set;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Integer> getLEVEL_OPTIONS() {
            return ArizonaBattlePassPurchaseController.LEVEL_OPTIONS;
        }

        public final Set<Integer> getSUPPORTED_LEVELS() {
            return ArizonaBattlePassPurchaseController.SUPPORTED_LEVELS;
        }
    }

    static {
        List<Integer> listOf = CollectionsKt.listOf((Object[]) new Integer[]{10, 20, 30, 90});
        LEVEL_OPTIONS = listOf;
        SUPPORTED_LEVELS = CollectionsKt.toSet(listOf);
    }
}
