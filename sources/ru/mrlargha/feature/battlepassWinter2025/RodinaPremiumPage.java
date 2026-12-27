package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumItem;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumOffer;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumPlusOffer;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumScreenData;
import ru.mrlargha.feature.battlepassWinter2025.data.RodinaPremiumTariff;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkBenefitRowBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkTariffChipBinding;
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 I2\u00020\u0001:\u0001IB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\u0005\u00126\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011J\b\u0010(\u001a\u00020\u000bH\u0002J\b\u0010)\u001a\u00020\u000bH\u0002J \u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020&H\u0002J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0006H\u0002J\n\u00100\u001a\u0004\u0018\u000101H\u0002JI\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u00062\b\u00104\u001a\u0004\u0018\u00010\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u000207H\u0002¢\u0006\u0002\u0010;J'\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u0002072\b\u0010@\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0006H\u0002J\b\u0010D\u001a\u00020\u000bH\u0002J\u001e\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010HR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\r\u0012\t\u0012\u00070\u001a¢\u0006\u0002\b\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\r\u0012\t\u0012\u00070\u001d¢\u0006\u0002\b\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001e\u001a\r\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/RodinaPremiumPage;", "", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "notifyClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", TtmlNode.ATTR_ID, "subId", "", "showHint", "Landroid/view/View;", "", "onGiftClick", "pass", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumScreenData;", "data", "<init>", "(Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "tariffChips", "", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkTariffChipBinding;", "Lkotlin/jvm/internal/EnhancedNullability;", "itemRows", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkBenefitRowBinding;", "prizeImages", "Landroid/widget/ImageView;", "selectedTariffId", "Ljava/lang/Integer;", "imagesJob", "Lkotlinx/coroutines/Job;", "setVisible", "visible", "", "bind", "render", "renderTariffs", "applyTariffChipState", "chip", "available", "selected", "onTariffClick", FirebaseAnalytics.Param.INDEX, "selectedTariff", "Lru/mrlargha/feature/battlepassWinter2025/data/RodinaPremiumTariff;", "bindPrice", "finalPrice", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.DISCOUNT, "priceText", "Landroid/widget/TextView;", "oldPriceText", "badge", "badgeText", "(Ljava/lang/Integer;Ljava/lang/Integer;ILandroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Landroid/widget/TextView;)V", "bindBuyButton", "button", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "text", RemoteConfigConstants.ResponseFieldKey.STATE, "(Lru/mrlargha/commonui/utils/ui/CustomCardView;Landroid/widget/TextView;Ljava/lang/Integer;)V", "bindBenefit", "row", "loadPrizeImages", "loadArchiveImage", "view", "imageId", "(Landroid/widget/ImageView;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RodinaPremiumPage {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float DISABLED_ALPHA = 0.5f;
    @Deprecated
    public static final int PLUS_STATE_UNAVAILABLE = 2;
    @Deprecated
    public static final int STATE_BOUGHT = 1;
    @Deprecated
    public static final int STATE_CAN_BUY = 0;
    private final WinterBattlepassPinkPremiumLayoutBinding binding;
    private final Context context;
    private RodinaPremiumScreenData data;
    private Job imagesJob;
    private final List<WinterBattlepassPinkBenefitRowBinding> itemRows;
    private final Function2<Integer, Integer, Unit> notifyClick;
    private final Function2<Integer, RodinaPremiumScreenData, Unit> onGiftClick;
    private final List<ImageView> prizeImages;
    private Integer selectedTariffId;
    private final Function2<View, CharSequence, Unit> showHint;
    private final List<WinterBattlepassPinkTariffChipBinding> tariffChips;

    public RodinaPremiumPage(WinterBattlepassPinkPremiumLayoutBinding binding, Function2<? super Integer, ? super Integer, Unit> notifyClick, Function2<? super View, ? super CharSequence, Unit> showHint, Function2<? super Integer, ? super RodinaPremiumScreenData, Unit> onGiftClick) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(notifyClick, "notifyClick");
        Intrinsics.checkNotNullParameter(showHint, "showHint");
        Intrinsics.checkNotNullParameter(onGiftClick, "onGiftClick");
        this.binding = binding;
        this.notifyClick = notifyClick;
        this.showHint = showHint;
        this.onGiftClick = onGiftClick;
        Context context = binding.getRoot().getContext();
        this.context = context;
        final int i = 0;
        List<WinterBattlepassPinkTariffChipBinding> listOf = CollectionsKt.listOf((Object[]) new WinterBattlepassPinkTariffChipBinding[]{binding.rodinaPremiumPlusTariff10, binding.rodinaPremiumPlusTariff20, binding.rodinaPremiumPlusTariff50, binding.rodinaPremiumPlusTariffAll});
        this.tariffChips = listOf;
        this.itemRows = CollectionsKt.listOf((Object[]) new WinterBattlepassPinkBenefitRowBinding[]{binding.rodinaPremiumPlusBenefitVip, binding.rodinaPremiumPlusBenefitCase, binding.rodinaPremiumPlusBenefitAccessory});
        this.prizeImages = CollectionsKt.listOf((Object[]) new ImageView[]{binding.rodinaPremiumPlusPrize1, binding.rodinaPremiumPlusPrize2, binding.rodinaPremiumPlusPrize3});
        CustomCardView rodinaPremiumPlusCard = binding.rodinaPremiumPlusCard;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusCard, "rodinaPremiumPlusCard");
        BattlePassTextureKt.setStretchedTexture(rodinaPremiumPlusCard, R.drawable.bp_rodina_premium_texture);
        WinterBattlepassPinkBenefitRowBinding rodinaPremiumBenefitRewards = binding.rodinaPremiumBenefitRewards;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumBenefitRewards, "rodinaPremiumBenefitRewards");
        bindBenefit(rodinaPremiumBenefitRewards, R.string.battlepass_rodina_premium_benefit_rewards);
        WinterBattlepassPinkBenefitRowBinding rodinaPremiumBenefitProgress = binding.rodinaPremiumBenefitProgress;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumBenefitProgress, "rodinaPremiumBenefitProgress");
        bindBenefit(rodinaPremiumBenefitProgress, R.string.battlepass_rodina_premium_benefit_progress);
        WinterBattlepassPinkBenefitRowBinding rodinaPremiumPlusBenefitAll = binding.rodinaPremiumPlusBenefitAll;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusBenefitAll, "rodinaPremiumPlusBenefitAll");
        bindBenefit(rodinaPremiumPlusBenefitAll, R.string.battlepass_rodina_premium_plus_benefit_all);
        WinterBattlepassPinkBenefitRowBinding rodinaPremiumPlusBenefitLevels = binding.rodinaPremiumPlusBenefitLevels;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusBenefitLevels, "rodinaPremiumPlusBenefitLevels");
        bindBenefit(rodinaPremiumPlusBenefitLevels, R.string.battlepass_premium_plus_benefit_levels);
        binding.rodinaPremiumBenefitRewards.benefitText.setTextColor(ContextCompat.getColor(context, R.color.winter_bp_pink_action));
        binding.rodinaPremiumOldPrice.setPaintFlags(16);
        binding.rodinaPremiumPlusOldPrice.setPaintFlags(16);
        binding.rodinaPremiumBuyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaPremiumPage.this.notifyClick.invoke(0, 6);
            }
        });
        binding.rodinaPremiumPlusBuyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaPremiumPage.lambda$0$1(RodinaPremiumPage.this, view);
            }
        });
        binding.rodinaPremiumGiftButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaPremiumPage.lambda$0$2(RodinaPremiumPage.this, view);
            }
        });
        binding.rodinaPremiumPlusGiftButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RodinaPremiumPage.lambda$0$3(RodinaPremiumPage.this, view);
            }
        });
        for (Object obj : listOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((WinterBattlepassPinkTariffChipBinding) obj).getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    RodinaPremiumPage.this.onTariffClick(i);
                }
            });
            i = i2;
        }
        render();
    }

    static final void lambda$0$1(RodinaPremiumPage rodinaPremiumPage, View view) {
        Integer id;
        RodinaPremiumTariff selectedTariff = rodinaPremiumPage.selectedTariff();
        if (selectedTariff == null || (id = selectedTariff.getId()) == null) {
            return;
        }
        rodinaPremiumPage.notifyClick.invoke(Integer.valueOf(id.intValue()), 23);
    }

    static final void lambda$0$2(RodinaPremiumPage rodinaPremiumPage, View view) {
        RodinaPremiumScreenData rodinaPremiumScreenData = rodinaPremiumPage.data;
        if (rodinaPremiumScreenData != null) {
            rodinaPremiumPage.onGiftClick.invoke(1, rodinaPremiumScreenData);
        }
    }

    static final void lambda$0$3(RodinaPremiumPage rodinaPremiumPage, View view) {
        RodinaPremiumScreenData rodinaPremiumScreenData = rodinaPremiumPage.data;
        if (rodinaPremiumScreenData != null) {
            rodinaPremiumPage.onGiftClick.invoke(2, rodinaPremiumScreenData);
        }
    }

    public final void setVisible(boolean z) {
        FrameLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(z ? 0 : 8);
    }

    public final void bind(RodinaPremiumScreenData data) {
        Object obj;
        Object obj2;
        Object obj3;
        Integer id;
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        RodinaPremiumPlusOffer plus = data.getPlus();
        Integer num = null;
        List<RodinaPremiumTariff> tariffs = plus != null ? plus.getTariffs() : null;
        if (tariffs == null) {
            tariffs = CollectionsKt.emptyList();
        }
        List<RodinaPremiumTariff> list = tariffs;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((RodinaPremiumTariff) obj).getId(), this.selectedTariffId)) {
                break;
            }
        }
        RodinaPremiumTariff rodinaPremiumTariff = (RodinaPremiumTariff) obj;
        if (rodinaPremiumTariff == null || !rodinaPremiumTariff.isAvailable()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                RodinaPremiumTariff rodinaPremiumTariff2 = (RodinaPremiumTariff) obj2;
                Integer id2 = rodinaPremiumTariff2.getId();
                RodinaPremiumPlusOffer plus2 = data.getPlus();
                if (Intrinsics.areEqual(id2, plus2 != null ? plus2.getTariff() : null) && rodinaPremiumTariff2.isAvailable()) {
                    break;
                }
            }
            RodinaPremiumTariff rodinaPremiumTariff3 = (RodinaPremiumTariff) obj2;
            if (rodinaPremiumTariff3 == null || (id = rodinaPremiumTariff3.getId()) == null) {
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj3 = null;
                        break;
                    }
                    obj3 = it3.next();
                    if (((RodinaPremiumTariff) obj3).isAvailable()) {
                        break;
                    }
                }
                RodinaPremiumTariff rodinaPremiumTariff4 = (RodinaPremiumTariff) obj3;
                if (rodinaPremiumTariff4 != null) {
                    num = rodinaPremiumTariff4.getId();
                }
            } else {
                num = id;
            }
            this.selectedTariffId = num;
        }
        render();
        loadPrizeImages();
    }

    private final void render() {
        Integer discount;
        Integer discount2;
        WinterBattlepassPinkPremiumLayoutBinding winterBattlepassPinkPremiumLayoutBinding = this.binding;
        RodinaPremiumScreenData rodinaPremiumScreenData = this.data;
        RodinaPremiumOffer premium = rodinaPremiumScreenData != null ? rodinaPremiumScreenData.getPremium() : null;
        RodinaPremiumScreenData rodinaPremiumScreenData2 = this.data;
        RodinaPremiumPlusOffer plus = rodinaPremiumScreenData2 != null ? rodinaPremiumScreenData2.getPlus() : null;
        Integer finalPrice = premium != null ? premium.getFinalPrice() : null;
        Integer price = premium != null ? premium.getPrice() : null;
        int intValue = (premium == null || (discount2 = premium.getDiscount()) == null) ? 0 : discount2.intValue();
        TextView rodinaPremiumPrice = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPrice;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPrice, "rodinaPremiumPrice");
        TextView rodinaPremiumOldPrice = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumOldPrice;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumOldPrice, "rodinaPremiumOldPrice");
        CustomCardView rodinaPremiumDiscountBadge = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumDiscountBadge;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumDiscountBadge, "rodinaPremiumDiscountBadge");
        TextView rodinaPremiumDiscountBadgeText = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumDiscountBadgeText;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumDiscountBadgeText, "rodinaPremiumDiscountBadgeText");
        bindPrice(finalPrice, price, intValue, rodinaPremiumPrice, rodinaPremiumOldPrice, rodinaPremiumDiscountBadge, rodinaPremiumDiscountBadgeText);
        RodinaPremiumTariff selectedTariff = selectedTariff();
        Integer finalPrice2 = selectedTariff != null ? selectedTariff.getFinalPrice() : null;
        Integer price2 = selectedTariff != null ? selectedTariff.getPrice() : null;
        int intValue2 = (plus == null || (discount = plus.getDiscount()) == null) ? 0 : discount.intValue();
        TextView rodinaPremiumPlusPrice = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusPrice;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusPrice, "rodinaPremiumPlusPrice");
        TextView rodinaPremiumPlusOldPrice = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusOldPrice;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusOldPrice, "rodinaPremiumPlusOldPrice");
        CustomCardView rodinaPremiumPlusDiscountBadge = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusDiscountBadge;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusDiscountBadge, "rodinaPremiumPlusDiscountBadge");
        TextView rodinaPremiumPlusDiscountBadgeText = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusDiscountBadgeText;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusDiscountBadgeText, "rodinaPremiumPlusDiscountBadgeText");
        bindPrice(finalPrice2, price2, intValue2, rodinaPremiumPlusPrice, rodinaPremiumPlusOldPrice, rodinaPremiumPlusDiscountBadge, rodinaPremiumPlusDiscountBadgeText);
        CustomCardView rodinaPremiumBuyButton = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumBuyButton;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumBuyButton, "rodinaPremiumBuyButton");
        TextView rodinaPremiumBuyText = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumBuyText;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumBuyText, "rodinaPremiumBuyText");
        bindBuyButton(rodinaPremiumBuyButton, rodinaPremiumBuyText, premium != null ? premium.getState() : null);
        CustomCardView rodinaPremiumPlusBuyButton = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusBuyButton;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusBuyButton, "rodinaPremiumPlusBuyButton");
        TextView rodinaPremiumPlusBuyText = winterBattlepassPinkPremiumLayoutBinding.rodinaPremiumPlusBuyText;
        Intrinsics.checkNotNullExpressionValue(rodinaPremiumPlusBuyText, "rodinaPremiumPlusBuyText");
        Integer state = plus != null ? plus.getState() : null;
        if (selectedTariff == null) {
            state = null;
        }
        bindBuyButton(rodinaPremiumPlusBuyButton, rodinaPremiumPlusBuyText, Integer.valueOf(state != null ? state.intValue() : 2));
        List<RodinaPremiumItem> items = plus != null ? plus.getItems() : null;
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        int i = 0;
        for (Object obj : this.itemRows) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WinterBattlepassPinkBenefitRowBinding winterBattlepassPinkBenefitRowBinding = (WinterBattlepassPinkBenefitRowBinding) obj;
            RodinaPremiumItem rodinaPremiumItem = (RodinaPremiumItem) CollectionsKt.getOrNull(items, i);
            String title = rodinaPremiumItem != null ? rodinaPremiumItem.getTitle() : null;
            LinearLayout root = winterBattlepassPinkBenefitRowBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            String str = title;
            root.setVisibility(!(str == null || StringsKt.isBlank(str)) ? 0 : 8);
            TextView textView = winterBattlepassPinkBenefitRowBinding.benefitText;
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            i = i2;
        }
        renderTariffs();
    }

    private final void renderTariffs() {
        String string;
        RodinaPremiumPlusOffer plus;
        RodinaPremiumScreenData rodinaPremiumScreenData = this.data;
        List<RodinaPremiumTariff> tariffs = (rodinaPremiumScreenData == null || (plus = rodinaPremiumScreenData.getPlus()) == null) ? null : plus.getTariffs();
        if (tariffs == null) {
            tariffs = CollectionsKt.emptyList();
        }
        Iterator<T> it = this.tariffChips.iterator();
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
            WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding = (WinterBattlepassPinkTariffChipBinding) next;
            RodinaPremiumTariff rodinaPremiumTariff = (RodinaPremiumTariff) CollectionsKt.getOrNull(tariffs, i);
            CustomCardView root = winterBattlepassPinkTariffChipBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(rodinaPremiumTariff != null ? 0 : 8);
            if (rodinaPremiumTariff != null) {
                TextView textView = winterBattlepassPinkTariffChipBinding.tariffText;
                Integer id = rodinaPremiumTariff.getId();
                if (id != null && id.intValue() == 3) {
                    string = this.context.getString(R.string.battlepass_premium_plus_tariff_all);
                } else {
                    Context context = this.context;
                    int i3 = R.string.battlepass_premium_plus_tariff_levels;
                    Integer levels = rodinaPremiumTariff.getLevels();
                    string = context.getString(i3, Integer.valueOf(levels != null ? levels.intValue() : 0));
                }
                textView.setText(string);
                Intrinsics.checkNotNull(winterBattlepassPinkTariffChipBinding);
                applyTariffChipState(winterBattlepassPinkTariffChipBinding, rodinaPremiumTariff.isAvailable(), Intrinsics.areEqual(rodinaPremiumTariff.getId(), this.selectedTariffId));
            }
            i = i2;
        }
        RodinaPremiumTariff selectedTariff = selectedTariff();
        Integer levels2 = selectedTariff != null ? selectedTariff.getLevels() : null;
        CustomCardView benefitBadge = this.binding.rodinaPremiumPlusBenefitLevels.benefitBadge;
        Intrinsics.checkNotNullExpressionValue(benefitBadge, "benefitBadge");
        benefitBadge.setVisibility(levels2 != null ? 0 : 8);
        if (levels2 != null) {
            this.binding.rodinaPremiumPlusBenefitLevels.benefitBadgeText.setText(this.context.getString(R.string.battlepass_premium_plus_levels_badge, Integer.valueOf(levels2.intValue())));
        }
    }

    private final void applyTariffChipState(WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding, boolean z, boolean z2) {
        int i;
        int i2;
        CustomCardView root = winterBattlepassPinkTariffChipBinding.getRoot();
        Context context = this.context;
        if (z2) {
            i = R.color.winter_bp_pink_tariff_selected;
        } else if (z) {
            i = R.color.winter_bp_pink_tariff;
        } else {
            i = R.color.winter_bp_pink_tariff_disabled;
        }
        root.setBackground(ContextCompat.getColor(context, i));
        TextView textView = winterBattlepassPinkTariffChipBinding.tariffText;
        Context context2 = this.context;
        if (z2) {
            i2 = R.color.winter_bp_pink_premium_plus_accent;
        } else if (z) {
            i2 = R.color.winter_bp_pink_text_light;
        } else {
            i2 = R.color.winter_bp_pink_text_disabled;
        }
        textView.setTextColor(ContextCompat.getColor(context2, i2));
    }

    public final void onTariffClick(int i) {
        RodinaPremiumPlusOffer plus;
        List<RodinaPremiumTariff> tariffs;
        RodinaPremiumTariff rodinaPremiumTariff;
        Integer remaining;
        RodinaPremiumScreenData rodinaPremiumScreenData = this.data;
        if (rodinaPremiumScreenData == null || (plus = rodinaPremiumScreenData.getPlus()) == null || (tariffs = plus.getTariffs()) == null || (rodinaPremiumTariff = (RodinaPremiumTariff) CollectionsKt.getOrNull(tariffs, i)) == null) {
            return;
        }
        if (!rodinaPremiumTariff.isAvailable()) {
            Function2<View, CharSequence, Unit> function2 = this.showHint;
            CustomCardView root = this.tariffChips.get(i).getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            Context context = this.context;
            int i2 = R.string.battlepass_premium_plus_tariff_unavailable;
            RodinaPremiumScreenData rodinaPremiumScreenData2 = this.data;
            String string = context.getString(i2, Integer.valueOf((rodinaPremiumScreenData2 == null || (remaining = rodinaPremiumScreenData2.getRemaining()) == null) ? 0 : remaining.intValue()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function2.invoke(root, string);
            return;
        }
        this.selectedTariffId = rodinaPremiumTariff.getId();
        render();
    }

    private final RodinaPremiumTariff selectedTariff() {
        RodinaPremiumPlusOffer plus;
        List<RodinaPremiumTariff> tariffs;
        RodinaPremiumScreenData rodinaPremiumScreenData = this.data;
        Object obj = null;
        if (rodinaPremiumScreenData == null || (plus = rodinaPremiumScreenData.getPlus()) == null || (tariffs = plus.getTariffs()) == null) {
            return null;
        }
        Iterator<T> it = tariffs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((RodinaPremiumTariff) next).getId(), this.selectedTariffId)) {
                obj = next;
                break;
            }
        }
        return (RodinaPremiumTariff) obj;
    }

    private final void bindPrice(Integer num, Integer num2, int i, TextView textView, TextView textView2, View view, TextView textView3) {
        boolean z = i > 0 && num2 != null;
        String string = num != null ? this.context.getString(R.string.battlepass_premium_price, Integer.valueOf(num.intValue())) : null;
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        textView2.setVisibility(z ? 0 : 8);
        String string2 = num2 != null ? this.context.getString(R.string.battlepass_premium_price, Integer.valueOf(num2.intValue())) : null;
        textView2.setText(string2 != null ? string2 : "");
        view.setVisibility(z ? 0 : 4);
        textView3.setText(this.context.getString(R.string.battlepass_premium_discount, Integer.valueOf(i)));
    }

    private final void bindBuyButton(CustomCardView customCardView, TextView textView, Integer num) {
        int i;
        boolean z = true;
        if (num != null && num.intValue() == 0) {
            i = R.string.battlepass_premium_buy;
        } else {
            i = (num != null && num.intValue() == 1) ? R.string.battlepass_premium_bought : R.string.battlepass_unavailable;
        }
        textView.setText(i);
        z = (num == null || num.intValue() != 0) ? false : false;
        customCardView.setEnabled(z);
        customCardView.setAlpha(z ? 1.0f : 0.5f);
    }

    private final void bindBenefit(WinterBattlepassPinkBenefitRowBinding winterBattlepassPinkBenefitRowBinding, int i) {
        winterBattlepassPinkBenefitRowBinding.benefitText.setText(i);
    }

    private final void loadPrizeImages() {
        Job launch$default;
        Integer itemId;
        RodinaPremiumPlusOffer plus;
        RodinaPremiumScreenData rodinaPremiumScreenData = this.data;
        List<RodinaPremiumItem> items = (rodinaPremiumScreenData == null || (plus = rodinaPremiumScreenData.getPlus()) == null) ? null : plus.getItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        Job job = this.imagesJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        int i = 0;
        for (Object obj : this.prizeImages) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ViewParent parent = ((ImageView) obj).getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            RodinaPremiumItem rodinaPremiumItem = (RodinaPremiumItem) CollectionsKt.getOrNull(items, i);
            view.setVisibility(((rodinaPremiumItem == null || (itemId = rodinaPremiumItem.getItemId()) == null) ? 0 : itemId.intValue()) > 0 ? 0 : 8);
            i = i2;
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new RodinaPremiumPage$loadPrizeImages$2(items, this, null), 3, null);
        this.imagesJob = launch$default;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadArchiveImage(android.widget.ImageView r6, int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$1
            if (r0 == 0) goto L14
            r0 = r8
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$1 r0 = (ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$1 r0 = new ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.I$0
            java.lang.Object r6 = r0.L$0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$bitmap$1 r2 = new ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage$loadArchiveImage$bitmap$1
            r4 = 0
            r2.<init>(r7, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L56
            return r1
        L56:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 == 0) goto L5e
            ru.mrlargha.commonui.utils.UtilsKt.setImage(r6, r8)
            goto L68
        L5e:
            android.content.Context r5 = r5.context
            java.lang.String r7 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
            ru.mrlargha.commonui.utils.UtilsKt.setNotLoadedImage(r6, r5)
        L68:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.RodinaPremiumPage.loadArchiveImage(android.widget.ImageView, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/RodinaPremiumPage$Companion;", "", "<init>", "()V", "STATE_CAN_BUY", "", "STATE_BOUGHT", "PLUS_STATE_UNAVAILABLE", "DISABLED_ALPHA", "", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
