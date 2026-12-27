package ru.mrlargha.feature.battlepassWinter2025;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import java.text.DecimalFormat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.CategoryType;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLevelSetsLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkCodexHostBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\nJ\b\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\fH\u0016J\u0010\u00100\u001a\u00020-2\u0006\u0010/\u001a\u00020\fH\u0016J\u0010\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020 H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020 H\u0016J\u0018\u00106\u001a\u0002042\u0006\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020 H\u0016J \u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020 H\u0016J@\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\f2\u0006\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020 2\u0006\u0010F\u001a\u00020 H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/PinkCodexBattlePassUi;", "Lru/mrlargha/feature/battlepassWinter2025/BindingBattlePassUi;", "context", "Landroid/content/Context;", "hostBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkCodexHostBinding;", "<init>", "(Landroid/content/Context;Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkCodexHostBinding;)V", "inflater", "Landroid/view/LayoutInflater;", "(Landroid/view/LayoutInflater;Landroid/content/Context;)V", "keepInactiveNavigationOpaque", "", "getKeepInactiveNavigationOpaque", "()Z", "ratingPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "getRatingPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "superPrizesEnabled", "getSuperPrizesEnabled", "premiumPageBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "getPremiumPageBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "giftDialogBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "getGiftDialogBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "keepMainNavigationSelectedOnSecondaryPages", "getKeepMainNavigationSelectedOnSecondaryPages", "actionEdgeColor", "", "actionHighlightColor", "actionBorderColor", "inactiveNavigationColor", "taskSelectedSurfaceColor", "taskUnselectedSurfaceColor", "premiumCategorySelectedGradient", "", "taskTextColor", "taskLightTextColor", "currencyFormatter", "Ljava/text/DecimalFormat;", "prepare", "", "setChromeVisible", "visible", "setMainPageControlsVisible", "bindCompletedLevel", "completedLevel", "formatAzCoins", "", "amount", "formatExperience", UpdateServiceContract.BundleKey.CURRENT, "maximum", "applyTaskCategoryState", "selectedCategory", "Lru/mrlargha/feature/battlepassWinter2025/data/CategoryType;", "activeTextColor", "inactiveTextColor", "applyNavigationState", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "text", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", "selected", "selectedBackgroundColor", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PinkCodexBattlePassUi extends BindingBattlePassUi {
    private final int actionBorderColor;
    private final int actionEdgeColor;
    private final int actionHighlightColor;
    private final DecimalFormat currencyFormatter;
    private final WinterBattlepassPinkGiftDialogBinding giftDialogBinding;
    private final WinterBattlepassPinkCodexHostBinding hostBinding;
    private final int inactiveNavigationColor;
    private final boolean keepInactiveNavigationOpaque;
    private final boolean keepMainNavigationSelectedOnSecondaryPages;
    private final int[] premiumCategorySelectedGradient;
    private final WinterBattlepassPinkPremiumLayoutBinding premiumPageBinding;
    private final BattlePassRatingPage ratingPage;
    private final boolean superPrizesEnabled;
    private final int taskLightTextColor;
    private final int taskSelectedSurfaceColor;
    private final int taskTextColor;
    private final int taskUnselectedSurfaceColor;

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private PinkCodexBattlePassUi(android.content.Context r45, ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkCodexHostBinding r46) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.PinkCodexBattlePassUi.<init>(android.content.Context, ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkCodexHostBinding):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PinkCodexBattlePassUi(android.view.LayoutInflater r2, android.content.Context r3) {
        /*
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkCodexHostBinding r2 = ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkCodexHostBinding.inflate(r2)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.PinkCodexBattlePassUi.<init>(android.view.LayoutInflater, android.content.Context):void");
    }

    @Override
    protected boolean getKeepInactiveNavigationOpaque() {
        return this.keepInactiveNavigationOpaque;
    }

    @Override
    public BattlePassRatingPage getRatingPage() {
        return this.ratingPage;
    }

    @Override
    public boolean getSuperPrizesEnabled() {
        return this.superPrizesEnabled;
    }

    @Override
    public WinterBattlepassPinkPremiumLayoutBinding mo12038getPremiumPageBinding() {
        return this.premiumPageBinding;
    }

    @Override
    public WinterBattlepassPinkGiftDialogBinding mo12037getGiftDialogBinding() {
        return this.giftDialogBinding;
    }

    @Override
    public boolean getKeepMainNavigationSelectedOnSecondaryPages() {
        return this.keepMainNavigationSelectedOnSecondaryPages;
    }

    @Override
    public void prepare() {
        WinterBattlepassLayoutBinding binding = getBinding();
        CustomCardView btnPremium = binding.btnPremium;
        Intrinsics.checkNotNullExpressionValue(btnPremium, "btnPremium");
        BattlePassTextureKt.setStretchedTexture(btnPremium, R.drawable.bp_rodina_premium_texture);
        WinterBattlepassLevelSetsLayoutBinding winterBattlepassLevelSetsLayoutBinding = binding.battlepassLevelSetsPage;
        for (CustomCardView customCardView : CollectionsKt.listOf((Object[]) new CustomCardView[]{winterBattlepassLevelSetsLayoutBinding.silverSetCard, winterBattlepassLevelSetsLayoutBinding.goldSetCard, winterBattlepassLevelSetsLayoutBinding.epicSetCard, winterBattlepassLevelSetsLayoutBinding.legendarySetCard})) {
            Intrinsics.checkNotNull(customCardView);
            BattlePassTextureKt.setStretchedTexture(customCardView, R.drawable.bp_rodina_premium_texture);
        }
        ImageView backButton = binding.backButton;
        Intrinsics.checkNotNullExpressionValue(backButton, "backButton");
        backButton.setVisibility(4);
        LinearLayout mainNavMenuHeadersContainer = binding.mainNavMenuHeadersContainer;
        Intrinsics.checkNotNullExpressionValue(mainNavMenuHeadersContainer, "mainNavMenuHeadersContainer");
        mainNavMenuHeadersContainer.setVisibility(4);
        LinearLayout buyContainer = binding.buyContainer;
        Intrinsics.checkNotNullExpressionValue(buyContainer, "buyContainer");
        buyContainer.setVisibility(4);
        CustomCardView buyPremiumBtn = binding.buyPremiumBtn;
        Intrinsics.checkNotNullExpressionValue(buyPremiumBtn, "buyPremiumBtn");
        buyPremiumBtn.setVisibility(4);
        LinearLayout remainingTime = binding.remainingTime;
        Intrinsics.checkNotNullExpressionValue(remainingTime, "remainingTime");
        remainingTime.setVisibility(4);
        LinearLayout bpLevel = binding.bpLevel;
        Intrinsics.checkNotNullExpressionValue(bpLevel, "bpLevel");
        bpLevel.setVisibility(4);
        LinearLayout levelContainer = binding.levelContainer;
        Intrinsics.checkNotNullExpressionValue(levelContainer, "levelContainer");
        levelContainer.setVisibility(4);
        LinearLayout root = binding.battlepassTasksPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        this.hostBinding.rodinaCurrentPassLevelContainer.setVisibility(8);
    }

    @Override
    public void setChromeVisible(boolean z) {
        FrameLayout rodinaChrome = this.hostBinding.rodinaChrome;
        Intrinsics.checkNotNullExpressionValue(rodinaChrome, "rodinaChrome");
        rodinaChrome.setVisibility(z ? 0 : 8);
    }

    @Override
    public void setMainPageControlsVisible(boolean z) {
        FrameLayout rodinaMainPageControls = this.hostBinding.rodinaMainPageControls;
        Intrinsics.checkNotNullExpressionValue(rodinaMainPageControls, "rodinaMainPageControls");
        rodinaMainPageControls.setVisibility(z ? 0 : 8);
    }

    @Override
    public void bindCompletedLevel(int i) {
        this.hostBinding.rodinaCurrentPassLevelContainer.setVisibility(8);
    }

    @Override
    public String formatAzCoins(int i) {
        String format = this.currencyFormatter.format(Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Override
    public String formatExperience(int i, int i2) {
        return i + " / " + i2;
    }

    @Override
    public void applyTaskCategoryState(CategoryType selectedCategory, int i, int i2) {
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        for (Map.Entry<CategoryType, BattlePassTaskCategoryViews> entry : getTasksPage().getCategories().entrySet()) {
            CategoryType key = entry.getKey();
            BattlePassTaskCategoryViews value = entry.getValue();
            View container = value.getContainer();
            Intrinsics.checkNotNull(container, "null cannot be cast to non-null type ru.mrlargha.commonui.utils.ui.CustomCardView");
            CustomCardView customCardView = (CustomCardView) container;
            boolean z = true;
            boolean z2 = key == selectedCategory;
            if (z2 && key == CategoryType.PREMIUM) {
                CustomCardView.setBackground$default(customCardView, this.premiumCategorySelectedGradient, 0, null, 4, null);
                customCardView.setBorder(this.actionBorderColor);
            } else if (z2) {
                customCardView.setBackground(this.taskSelectedSurfaceColor);
                customCardView.setBorder(0);
            } else if (key == CategoryType.PREMIUM) {
                int i3 = this.actionEdgeColor;
                CustomCardView.setBackground$default(customCardView, new int[]{i3, this.actionHighlightColor, i3}, 0, null, 4, null);
                customCardView.setBorder(this.actionBorderColor);
            } else {
                customCardView.setBackground(this.taskUnselectedSurfaceColor);
                customCardView.setBorder(0);
            }
            value.getText().setTextColor((z2 || key == CategoryType.PREMIUM) ? false : false ? this.taskLightTextColor : this.taskTextColor);
        }
    }

    @Override
    public void applyNavigationState(View container, TextView text, ImageView icon, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        CustomCardView customCardView = container instanceof CustomCardView ? (CustomCardView) container : null;
        if (customCardView == null) {
            super.applyNavigationState(container, text, icon, z, i, i2, i3);
            return;
        }
        customCardView.setAlpha(1.0f);
        if (z) {
            int i4 = this.actionEdgeColor;
            CustomCardView.setBackground$default(customCardView, new int[]{i4, this.actionHighlightColor, i4}, 0, null, 4, null);
            customCardView.setBorder(this.actionBorderColor);
        } else {
            customCardView.setBackground(this.inactiveNavigationColor);
            customCardView.setBorder(0);
        }
        int i5 = z ? i : i2;
        text.setTextColor(i5);
        icon.setImageTintList(ColorStateList.valueOf(i5));
    }
}
