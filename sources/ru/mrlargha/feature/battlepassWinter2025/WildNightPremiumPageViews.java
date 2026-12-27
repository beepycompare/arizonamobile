package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.picasso.Picasso;
import io.appmetrica.analytics.impl.M2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.arizona.cases.pages.adapters.CasesSameCasesAdapter;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaBattlePassContractKt;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumFeature;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumPrize;
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 C2\u00020\u0001:\u0001CB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020%H\u0002J\u0018\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0002J2\u0010*\u001a\u00020%2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\u00112\u0006\u0010-\u001a\u00020\u000b2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020%0/J\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u000bH\u0002J&\u00103\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00112\u0006\u0010-\u001a\u00020\u000bH\u0002J(\u00106\u001a\u0002072\u0006\u00108\u001a\u0002052\u0006\u0010-\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J2\u0010:\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\f\u0010;\u001a\b\u0012\u0004\u0012\u0002000\u00112\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020%0/H\u0002J\u001e\u0010<\u001a\u00020%2\u0006\u0010\b\u001a\u00020\t2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002J\u0018\u0010>\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u00102\u001a\u00020\u000bH\u0002J\u0019\u0010?\u001a\u0004\u0018\u00010\u000b2\b\u0010@\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0002\u0010BR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010 \u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumPageViews;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "offer", "Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumOfferViews;", TtmlNode.ATTR_ID, "", "light", "", "option", "Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumOptionViews;", "offerViews", "", "getOfferViews", "()Ljava/util/List;", "optionViews", "getOptionViews", "paidPriceText", "Landroid/widget/TextView;", "getPaidPriceText", "()Landroid/widget/TextView;", "repeatDiscountText", "getRepeatDiscountText", "personalDiscountText", "getPersonalDiscountText", "remainingLevelsText", "getRemainingLevelsText", "optionLockedHintText", "getOptionLockedHintText", M2.g, "Landroid/widget/ImageView;", "stylePlusOffer", "", "applyBackgroundImageTransform", "setBackgroundImageMatrix", "width", "height", "renderCards", "cards", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumCard;", "selectedLevels", "onPrizeClick", "Lkotlin/Function1;", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumPrize;", "fallbackCard", FirebaseAnalytics.Param.INDEX, "renderFeatures", "features", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaPremiumFeature;", "featureText", "", "feature", "accentColor", "renderPrizes", "prizes", "renderFallbackPrizes", "images", "addPrizeTile", "prizeStyleColor", "style", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightPremiumPageViews {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final float FIGMA_BACKGROUND_HEIGHT = 1304.0f;
    @Deprecated
    public static final float FIGMA_BACKGROUND_WIDTH = 2830.0f;
    @Deprecated
    public static final float FIGMA_BACKGROUND_X = -12.0f;
    @Deprecated
    public static final float FIGMA_BACKGROUND_Y = -218.0f;
    @Deprecated
    public static final float FIGMA_PAGE_HEIGHT = 1080.0f;
    @Deprecated
    public static final float FIGMA_PAGE_WIDTH = 2344.0f;
    @Deprecated
    public static final float FIGMA_SOURCE_HEIGHT = 1536.0f;
    @Deprecated
    public static final float FIGMA_SOURCE_WIDTH = 3334.0f;
    private final ImageView background;
    private final List<WildNightPremiumOfferViews> offerViews;
    private final TextView optionLockedHintText;
    private final List<WildNightPremiumOptionViews> optionViews;
    private final TextView paidPriceText;
    private final TextView personalDiscountText;
    private final TextView remainingLevelsText;
    private final TextView repeatDiscountText;
    private final View root;

    public WildNightPremiumPageViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        List<WildNightPremiumOfferViews> listOf = CollectionsKt.listOf((Object[]) new WildNightPremiumOfferViews[]{offer(R.id.wild_night_premium_offer_standard, false), offer(R.id.wild_night_premium_offer_plus, true)});
        this.offerViews = listOf;
        this.optionViews = CollectionsKt.listOf((Object[]) new WildNightPremiumOptionViews[]{option(R.id.wild_night_premium_option_10), option(R.id.wild_night_premium_option_20), option(R.id.wild_night_premium_option_30), option(R.id.wild_night_premium_option_90)});
        View findViewById = root.findViewById(R.id.wild_night_premium_paid_price);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.paidPriceText = (TextView) findViewById;
        View findViewById2 = root.findViewById(R.id.wild_night_premium_repeat_discount);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.repeatDiscountText = (TextView) findViewById2;
        View findViewById3 = root.findViewById(R.id.wild_night_premium_personal_discount);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.personalDiscountText = (TextView) findViewById3;
        View findViewById4 = root.findViewById(R.id.wild_night_premium_remaining_levels);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.remainingLevelsText = (TextView) findViewById4;
        View findViewById5 = root.findViewById(R.id.wild_night_premium_option_locked_hint);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.optionLockedHintText = (TextView) findViewById5;
        View findViewById6 = root.findViewById(R.id.wild_night_premium_background);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.background = (ImageView) findViewById6;
        applyBackgroundImageTransform();
        WildNightPremiumOfferViews wildNightPremiumOfferViews = (WildNightPremiumOfferViews) CollectionsKt.getOrNull(listOf, 1);
        if (wildNightPremiumOfferViews != null) {
            stylePlusOffer(wildNightPremiumOfferViews);
        }
        renderCards(null, 10, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return WildNightPremiumPageViews._init_$lambda$0((ArizonaPremiumPrize) obj);
            }
        });
    }

    public final View getRoot() {
        return this.root;
    }

    private final WildNightPremiumOfferViews offer(int i, boolean z) {
        View findViewById = this.root.findViewById(i);
        Intrinsics.checkNotNull(findViewById);
        View findViewById2 = findViewById.findViewById(R.id.wild_night_premium_offer_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        View findViewById3 = findViewById.findViewById(R.id.wild_night_premium_offer_features);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        View findViewById4 = findViewById.findViewById(R.id.wild_night_premium_offer_prizes);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        View findViewById5 = findViewById.findViewById(R.id.wild_night_premium_offer_price_box);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        View findViewById6 = findViewById.findViewById(R.id.wild_night_premium_offer_price);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        View findViewById7 = findViewById.findViewById(R.id.wild_night_premium_offer_base_price);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        View findViewById8 = findViewById.findViewById(R.id.wild_night_premium_offer_discount_chip);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        View findViewById9 = findViewById.findViewById(R.id.wild_night_premium_offer_discount);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        View findViewById10 = findViewById.findViewById(R.id.wild_night_premium_offer_buy);
        Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
        View findViewById11 = findViewById.findViewById(R.id.wild_night_premium_offer_buy_text);
        Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
        View findViewById12 = findViewById.findViewById(R.id.wild_night_premium_offer_owned_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
        View findViewById13 = findViewById.findViewById(R.id.wild_night_premium_offer_gift);
        Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(...)");
        return new WildNightPremiumOfferViews(findViewById, (TextView) findViewById2, (LinearLayout) findViewById3, (LinearLayout) findViewById4, findViewById5, (TextView) findViewById6, (TextView) findViewById7, findViewById8, (TextView) findViewById9, findViewById10, (TextView) findViewById11, findViewById12, findViewById13, z);
    }

    private final WildNightPremiumOptionViews option(int i) {
        View findViewById = this.root.findViewById(i);
        Intrinsics.checkNotNull(findViewById);
        View findViewById2 = findViewById.findViewById(R.id.wild_night_premium_option_levels);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView = (TextView) findViewById2;
        View findViewById3 = findViewById.findViewById(R.id.wild_night_premium_option_price);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) findViewById3;
        View findViewById4 = findViewById.findViewById(R.id.wild_night_premium_option_base_price);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        TextView textView3 = (TextView) findViewById4;
        View findViewById5 = findViewById.findViewById(R.id.wild_night_premium_option_discount);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        TextView textView4 = (TextView) findViewById5;
        View findViewById6 = findViewById.findViewById(R.id.wild_night_premium_option_lock);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        return new WildNightPremiumOptionViews(findViewById, textView, textView2, textView3, textView4, findViewById6);
    }

    public final List<WildNightPremiumOfferViews> getOfferViews() {
        return this.offerViews;
    }

    public final List<WildNightPremiumOptionViews> getOptionViews() {
        return this.optionViews;
    }

    public final TextView getPaidPriceText() {
        return this.paidPriceText;
    }

    public final TextView getRepeatDiscountText() {
        return this.repeatDiscountText;
    }

    public final TextView getPersonalDiscountText() {
        return this.personalDiscountText;
    }

    public final TextView getRemainingLevelsText() {
        return this.remainingLevelsText;
    }

    public final TextView getOptionLockedHintText() {
        return this.optionLockedHintText;
    }

    static final Unit _init_$lambda$0(ArizonaPremiumPrize it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final void stylePlusOffer(WildNightPremiumOfferViews wildNightPremiumOfferViews) {
        Context context = this.root.getContext();
        int color = ContextCompat.getColor(context, R.color.wild_night_premium_plus_text);
        int color2 = ContextCompat.getColor(context, R.color.wild_night_action);
        wildNightPremiumOfferViews.getTitleText().setTextColor(color);
        wildNightPremiumOfferViews.getPriceText().setTextColor(color);
        wildNightPremiumOfferViews.getBasePriceText().setTextColor(color);
        wildNightPremiumOfferViews.getBasePriceText().setAlpha(1.0f);
        wildNightPremiumOfferViews.getPriceBox().setBackgroundResource(R.drawable.wild_night_price_box_dark);
        View discountChip = wildNightPremiumOfferViews.getDiscountChip();
        CustomCardView customCardView = discountChip instanceof CustomCardView ? (CustomCardView) discountChip : null;
        if (customCardView != null) {
            customCardView.setBackground(color2);
        }
        wildNightPremiumOfferViews.getDiscountText().setTextColor(ContextCompat.getColor(context, R.color.wild_night_premium_buy_text));
        View buyButton = wildNightPremiumOfferViews.getBuyButton();
        CustomCardView customCardView2 = buyButton instanceof CustomCardView ? (CustomCardView) buyButton : null;
        if (customCardView2 != null) {
            customCardView2.setBackground(color2);
        }
        View giftButton = wildNightPremiumOfferViews.getGiftButton();
        CustomCardView customCardView3 = giftButton instanceof CustomCardView ? (CustomCardView) giftButton : null;
        if (customCardView3 != null) {
            customCardView3.setBackground(color2);
        }
    }

    private final void applyBackgroundImageTransform() {
        this.background.setScaleType(ImageView.ScaleType.MATRIX);
        this.background.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WildNightPremiumPageViews.this.setBackgroundImageMatrix(i3 - i, i4 - i2);
            }
        });
        this.background.post(new Runnable() {
            @Override
            public final void run() {
                r0.setBackgroundImageMatrix(r0.background.getWidth(), WildNightPremiumPageViews.this.background.getHeight());
            }
        });
    }

    public final void setBackgroundImageMatrix(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = i / 2344.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(0.8488302f * f, 0.8489583f * f);
        matrix.postTranslate(f * (-12.0f), (i2 / 1080.0f) * (-218.0f));
        this.background.setImageMatrix(matrix);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumPageViews$Companion;", "", "<init>", "()V", "FIGMA_PAGE_WIDTH", "", "FIGMA_PAGE_HEIGHT", "FIGMA_SOURCE_WIDTH", "FIGMA_SOURCE_HEIGHT", "FIGMA_BACKGROUND_WIDTH", "FIGMA_BACKGROUND_HEIGHT", "FIGMA_BACKGROUND_X", "FIGMA_BACKGROUND_Y", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderCards(java.util.List<ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard> r12, int r13, kotlin.jvm.functions.Function1<? super ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumPrize, kotlin.Unit> r14) {
        /*
            r11 = this;
            java.lang.String r0 = "onPrizeClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.util.List<ru.mrlargha.feature.battlepassWinter2025.WildNightPremiumOfferViews> r0 = r11.offerViews
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        Le:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L92
            java.lang.Object r2 = r0.next()
            int r3 = r1 + 1
            if (r1 >= 0) goto L1f
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L1f:
            ru.mrlargha.feature.battlepassWinter2025.WildNightPremiumOfferViews r2 = (ru.mrlargha.feature.battlepassWinter2025.WildNightPremiumOfferViews) r2
            r4 = 0
            if (r12 == 0) goto L2b
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r12, r1)
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard r5 = (ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard) r5
            goto L2c
        L2b:
            r5 = r4
        L2c:
            ru.mrlargha.feature.battlepassWinter2025.data.ArizonaPremiumCard r6 = r11.fallbackCard(r1)
            android.widget.TextView r7 = r2.getTitleText()
            r8 = 1
            if (r5 == 0) goto L53
            java.lang.String r9 = r5.getTitle()
            if (r9 == 0) goto L53
            r10 = r9
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r10 = kotlin.text.StringsKt.isBlank(r10)
            r10 = r10 ^ r8
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L50
            r4 = r9
        L50:
            if (r4 == 0) goto L53
            goto L57
        L53:
            java.lang.String r4 = r6.getTitle()
        L57:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r7.setText(r4)
            if (r5 == 0) goto L64
            java.util.List r4 = r5.getFeatures()
            if (r4 != 0) goto L6e
        L64:
            java.util.List r4 = r6.getFeatures()
            if (r4 != 0) goto L6e
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L6e:
            r11.renderFeatures(r2, r4, r13)
            if (r5 == 0) goto L81
            java.util.List r1 = r5.getPrizes()
            if (r1 != 0) goto L7d
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L7d:
            r11.renderPrizes(r2, r1, r14)
            goto L8f
        L81:
            if (r1 != r8) goto L88
            java.util.List r1 = ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViewsKt.access$getFALLBACK_PLUS_PRIZES$p()
            goto L8c
        L88:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L8c:
            r11.renderFallbackPrizes(r2, r1)
        L8f:
            r1 = r3
            goto Le
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightPremiumPageViews.renderCards(java.util.List, int, kotlin.jvm.functions.Function1):void");
    }

    private final ArizonaPremiumCard fallbackCard(int i) {
        Context context = this.root.getContext();
        if (i == 0) {
            return new ArizonaPremiumCard(context.getString(R.string.wild_night_premium_title), CollectionsKt.listOf((Object[]) new ArizonaPremiumFeature[]{fallbackCard$feature(context, R.string.wild_night_premium_benefit_track), fallbackCard$feature(context, R.string.wild_night_premium_benefit_progress)}), null);
        }
        return new ArizonaPremiumCard(context.getString(R.string.wild_night_premium_plus_title), CollectionsKt.listOf((Object[]) new ArizonaPremiumFeature[]{fallbackCard$feature(context, R.string.wild_night_premium_plus_benefit_all), fallbackCard$feature(context, R.string.wild_night_premium_plus_benefit_levels), fallbackCard$feature(context, R.string.wild_night_premium_plus_benefit_vip)}), null);
    }

    private static final ArizonaPremiumFeature fallbackCard$feature(Context context, int i) {
        return new ArizonaPremiumFeature(context.getString(i), null);
    }

    private final void renderFeatures(WildNightPremiumOfferViews wildNightPremiumOfferViews, List<ArizonaPremiumFeature> list, int i) {
        Context context = this.root.getContext();
        LayoutInflater from = LayoutInflater.from(context);
        int color = ContextCompat.getColor(context, wildNightPremiumOfferViews.getLight() ? R.color.wild_night_premium_plus_text : R.color.wild_night_text);
        int color2 = ContextCompat.getColor(context, R.color.wild_night_action);
        wildNightPremiumOfferViews.getFeatures().removeAllViews();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String text = ((ArizonaPremiumFeature) next).getText();
            if (!((text == null || StringsKt.isBlank(text)) ? true : true)) {
                arrayList.add(next);
            }
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ArizonaPremiumFeature arizonaPremiumFeature = (ArizonaPremiumFeature) obj;
            View inflate = from.inflate(R.layout.wild_night_premium_feature_row, (ViewGroup) wildNightPremiumOfferViews.getFeatures(), false);
            if (i2 > 0) {
                ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).topMargin = context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._4sdp);
            }
            ((ImageView) inflate.findViewById(R.id.wild_night_premium_feature_check)).setImageResource(wildNightPremiumOfferViews.getLight() ? R.drawable.wild_night_ic_check_dark : R.drawable.wild_night_ic_check_light);
            TextView textView = (TextView) inflate.findViewById(R.id.wild_night_premium_feature_text);
            textView.setTextColor(color);
            textView.setText(featureText(arizonaPremiumFeature, i, color2, wildNightPremiumOfferViews.getLight()));
            wildNightPremiumOfferViews.getFeatures().addView(inflate);
            i2 = i3;
        }
    }

    private final CharSequence featureText(ArizonaPremiumFeature arizonaPremiumFeature, int i, int i2, boolean z) {
        String obj;
        String replace$default;
        String text = arizonaPremiumFeature.getText();
        if (text == null) {
            text = "";
        }
        String replace$default2 = StringsKt.replace$default(text, "{levels}", String.valueOf(i), false, 4, (Object) null);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = replace$default2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String accent = arizonaPremiumFeature.getAccent();
        if (accent != null && (obj = StringsKt.trim((CharSequence) accent).toString()) != null) {
            if (obj.length() <= 0) {
                obj = null;
            }
            String str = obj;
            if (str != null && (replace$default = StringsKt.replace$default(str, "{levels}", String.valueOf(i), false, 4, (Object) null)) != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = replace$default.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (upperCase2 != null) {
                    String str2 = upperCase;
                    int indexOf$default = StringsKt.indexOf$default((CharSequence) str2, upperCase2, 0, false, 6, (Object) null);
                    if (indexOf$default < 0) {
                        return str2;
                    }
                    SpannableString spannableString = new SpannableString(str2);
                    spannableString.setSpan(z ? new StyleSpan(1) : new ForegroundColorSpan(i2), indexOf$default, upperCase2.length() + indexOf$default, 33);
                    return spannableString;
                }
            }
        }
        return upperCase;
    }

    private final void renderPrizes(WildNightPremiumOfferViews wildNightPremiumOfferViews, List<ArizonaPremiumPrize> list, final Function1<? super ArizonaPremiumPrize, Unit> function1) {
        wildNightPremiumOfferViews.getPrizes().removeAllViews();
        wildNightPremiumOfferViews.getPrizes().setVisibility(!list.isEmpty() ? 0 : 8);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ArizonaPremiumPrize arizonaPremiumPrize = (ArizonaPremiumPrize) obj;
            View addPrizeTile = addPrizeTile(wildNightPremiumOfferViews, i);
            addPrizeTile.setContentDescription(arizonaPremiumPrize.getTitle());
            View findViewById = addPrizeTile.findViewById(R.id.wild_night_premium_reward_rarity);
            Integer prizeStyleColor = prizeStyleColor(arizonaPremiumPrize.getStyle());
            Intrinsics.checkNotNull(findViewById);
            findViewById.setVisibility(prizeStyleColor != null ? 0 : 8);
            if (prizeStyleColor != null) {
                findViewById.setBackgroundColor(prizeStyleColor.intValue());
            }
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, ArizonaBattlePassContractKt.arizonaBattlePassImageUrl(arizonaPremiumPrize.getImage())).placeholder(R.drawable.wild_night_premium_reward_case).error(R.drawable.wild_night_premium_reward_case).into((ImageView) addPrizeTile.findViewById(R.id.wild_night_premium_reward_image));
            addPrizeTile.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    Function1.this.invoke(arizonaPremiumPrize);
                }
            });
            i = i2;
        }
    }

    private final void renderFallbackPrizes(WildNightPremiumOfferViews wildNightPremiumOfferViews, List<Integer> list) {
        wildNightPremiumOfferViews.getPrizes().removeAllViews();
        int i = 0;
        wildNightPremiumOfferViews.getPrizes().setVisibility(!list.isEmpty() ? 0 : 8);
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((ImageView) addPrizeTile(wildNightPremiumOfferViews, i).findViewById(R.id.wild_night_premium_reward_image)).setImageResource(((Number) obj).intValue());
            i = i2;
        }
    }

    private final View addPrizeTile(WildNightPremiumOfferViews wildNightPremiumOfferViews, int i) {
        Context context = this.root.getContext();
        View inflate = LayoutInflater.from(context).inflate(R.layout.wild_night_premium_reward_tile, (ViewGroup) wildNightPremiumOfferViews.getPrizes(), false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (i > 0) {
            layoutParams.setMarginStart(context.getResources().getDimensionPixelSize(ru.mrlargha.commonui.R.dimen._5sdp));
        }
        inflate.setLayoutParams(layoutParams);
        wildNightPremiumOfferViews.getPrizes().addView(inflate);
        Intrinsics.checkNotNull(inflate);
        return inflate;
    }

    private final Integer prizeStyleColor(String str) {
        String str2;
        String obj;
        if (str == null || (obj = StringsKt.trim((CharSequence) str).toString()) == null) {
            str2 = null;
        } else {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            str2 = obj.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
        }
        if (str2 != null) {
            int hashCode = str2.hashCode();
            if (hashCode == 112785) {
                if (str2.equals(CasesSameCasesAdapter.NEW)) {
                    return Integer.valueOf(Color.parseColor("#FF3600"));
                }
                return null;
            } else if (hashCode == 3178592) {
                if (str2.equals("gold")) {
                    return Integer.valueOf(Color.parseColor("#FFBA00"));
                }
                return null;
            } else if (hashCode == 3441014 && str2.equals("pink")) {
                return Integer.valueOf(Color.parseColor("#E500FF"));
            } else {
                return null;
            }
        }
        return null;
    }
}
