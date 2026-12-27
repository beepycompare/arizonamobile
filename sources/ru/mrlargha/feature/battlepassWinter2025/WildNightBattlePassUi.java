package ru.mrlargha.feature.battlepassWinter2025;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 @2\u00020\u0001:\u0001@B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000eB\u0019\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000fJ\b\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0011H\u0016J\u0010\u0010.\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0011H\u0016J\u0010\u0010/\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0011H\u0016J\u0010\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020(H\u0016J\u0018\u00102\u001a\u0002032\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0016J@\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020&2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020(H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\u001f\u001a\u0004\u0018\u00010 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassUi;", "Lru/mrlargha/feature/battlepassWinter2025/BindingBattlePassUi;", "context", "Landroid/content/Context;", "hostBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WildNightBattlepassHostBinding;", "wildNightViews", "Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "legacyBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "<init>", "(Landroid/content/Context;Lru/mrlargha/feature/battlepassWinter2025/databinding/WildNightBattlepassHostBinding;Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;)V", "inflater", "Landroid/view/LayoutInflater;", "(Landroid/view/LayoutInflater;Landroid/content/Context;)V", "(Landroid/content/Context;Lru/mrlargha/feature/battlepassWinter2025/databinding/WildNightBattlepassHostBinding;)V", "keepInactiveNavigationOpaque", "", "getKeepInactiveNavigationOpaque", "()Z", "wildNight", "getWildNight", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "keepMainNavigationSelectedOnSecondaryPages", "getKeepMainNavigationSelectedOnSecondaryPages", "ratingPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "getRatingPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "superPrizesEnabled", "getSuperPrizesEnabled", "premiumPageBinding", "", "getPremiumPageBinding", "()Ljava/lang/Void;", "giftDialogBinding", "getGiftDialogBinding", "chrome", "Landroid/view/View;", "textColor", "", "navInactiveColor", "prepare", "", "setChromeVisible", "visible", "setMainPageControlsVisible", "setTasksPageVisible", "bindCompletedLevel", "completedLevel", "formatExperience", "", UpdateServiceContract.BundleKey.CURRENT, "maximum", "applyNavigationState", TtmlNode.RUBY_CONTAINER, "text", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", "selected", "activeTextColor", "inactiveTextColor", "selectedBackgroundColor", "Companion", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightBattlePassUi extends BindingBattlePassUi {
    private static final Companion Companion = new Companion(null);
    private final View chrome;
    private final Void giftDialogBinding;
    private final WildNightBattlepassHostBinding hostBinding;
    private final boolean keepInactiveNavigationOpaque;
    private final boolean keepMainNavigationSelectedOnSecondaryPages;
    private final int navInactiveColor;
    private final Void premiumPageBinding;
    private final BattlePassRatingPage ratingPage;
    private final boolean superPrizesEnabled;
    private final int textColor;
    private final WildNightBattlePassViews wildNight;
    private final WildNightBattlePassViews wildNightViews;

    @Override
    public void bindCompletedLevel(int i) {
    }

    @Override
    public WinterBattlepassPinkGiftDialogBinding mo12037getGiftDialogBinding() {
        return (WinterBattlepassPinkGiftDialogBinding) getGiftDialogBinding();
    }

    @Override
    public WinterBattlepassPinkPremiumLayoutBinding mo12038getPremiumPageBinding() {
        return (WinterBattlepassPinkPremiumLayoutBinding) getPremiumPageBinding();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private WildNightBattlePassUi(android.content.Context r11, ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding r12, ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViews r13, ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding r14) {
        /*
            r10 = this;
            android.widget.FrameLayout r0 = r12.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r4 = r0
            android.view.View r4 = (android.view.View) r4
            ru.mrlargha.feature.battlepassWinter2025.BattlePassItemLayouts r6 = new ru.mrlargha.feature.battlepassWinter2025.BattlePassItemLayouts
            int r0 = ru.mrlargha.feature.battlepassWinter2025.R.layout.wild_night_level_item
            int r2 = ru.mrlargha.feature.battlepassWinter2025.R.layout.winter_battlepass_common_task_item
            int r3 = ru.mrlargha.feature.battlepassWinter2025.R.layout.winter_battlepass_task_reward_item
            r6.<init>(r0, r2, r3)
            ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassUi$Companion r0 = ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassUi.Companion
            android.widget.FrameLayout r2 = r12.getRoot()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            android.view.View r2 = (android.view.View) r2
            ru.mrlargha.feature.battlepassWinter2025.BattlePassNavigationViews r7 = r0.navigationViews(r2)
            ru.mrlargha.feature.battlepassWinter2025.WildNightMainPageViews r0 = r13.getMain()
            ru.mrlargha.feature.battlepassWinter2025.BattlePassMainPageViews r8 = r0.getCoordinator()
            ru.mrlargha.feature.battlepassWinter2025.WildNightTasksPageViews r0 = r13.getTasks()
            ru.mrlargha.feature.battlepassWinter2025.BattlePassTasksPageViews r9 = r0.getCoordinator()
            r2 = r10
            r3 = r11
            r5 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r2.hostBinding = r12
            r2.wildNightViews = r13
            r10 = 1
            r2.keepInactiveNavigationOpaque = r10
            r2.wildNight = r13
            r2.keepMainNavigationSelectedOnSecondaryPages = r10
            android.widget.FrameLayout r10 = r12.getRoot()
            int r11 = ru.mrlargha.feature.battlepassWinter2025.R.id.wild_night_chrome
            android.view.View r10 = r10.findViewById(r11)
            java.lang.String r11 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            r2.chrome = r10
            int r10 = ru.mrlargha.feature.battlepassWinter2025.R.color.wild_night_text
            int r10 = androidx.core.content.ContextCompat.getColor(r3, r10)
            r2.textColor = r10
            int r10 = ru.mrlargha.feature.battlepassWinter2025.R.color.wild_night_nav_inactive
            int r10 = androidx.core.content.ContextCompat.getColor(r3, r10)
            r2.navInactiveColor = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassUi.<init>(android.content.Context, ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding, ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViews, ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WildNightBattlePassUi(android.view.LayoutInflater r2, android.content.Context r3) {
        /*
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding r2 = ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding.inflate(r2)
            java.lang.String r0 = "inflate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassUi.<init>(android.view.LayoutInflater, android.content.Context):void");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private WildNightBattlePassUi(android.content.Context r4, ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding r5) {
        /*
            r3 = this;
            ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViews r0 = new ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassViews
            android.widget.FrameLayout r1 = r5.getRoot()
            java.lang.String r2 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.View r1 = (android.view.View) r1
            r0.<init>(r1)
            android.widget.FrameLayout r1 = r5.getRoot()
            int r2 = ru.mrlargha.feature.battlepassWinter2025.R.id.legacy
            android.view.View r1 = r1.findViewById(r2)
            ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding r1 = ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding.bind(r1)
            java.lang.String r2 = "bind(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3.<init>(r4, r5, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.feature.battlepassWinter2025.WildNightBattlePassUi.<init>(android.content.Context, ru.mrlargha.feature.battlepassWinter2025.databinding.WildNightBattlepassHostBinding):void");
    }

    @Override
    protected boolean getKeepInactiveNavigationOpaque() {
        return this.keepInactiveNavigationOpaque;
    }

    @Override
    public WildNightBattlePassViews getWildNight() {
        return this.wildNight;
    }

    @Override
    public boolean getKeepMainNavigationSelectedOnSecondaryPages() {
        return this.keepMainNavigationSelectedOnSecondaryPages;
    }

    @Override
    public BattlePassRatingPage getRatingPage() {
        return this.ratingPage;
    }

    @Override
    public boolean getSuperPrizesEnabled() {
        return this.superPrizesEnabled;
    }

    public Void getPremiumPageBinding() {
        return this.premiumPageBinding;
    }

    public Void getGiftDialogBinding() {
        return this.giftDialogBinding;
    }

    @Override
    public void prepare() {
        WinterBattlepassLayoutBinding binding = getBinding();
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
        LinearLayout root2 = binding.battlepassLevelSetsPage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        root2.setVisibility(8);
        FrameLayout root3 = binding.battlepassLevelSetsPageMaximum.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        root3.setVisibility(8);
        ConstraintLayout battlePassMainPageContainer = binding.battlePassMainPageContainer;
        Intrinsics.checkNotNullExpressionValue(battlePassMainPageContainer, "battlePassMainPageContainer");
        battlePassMainPageContainer.setVisibility(8);
        ImageView logo = binding.logo;
        Intrinsics.checkNotNullExpressionValue(logo, "logo");
        logo.setVisibility(8);
        this.wildNightViews.showMain(false);
        this.wildNightViews.showTasks(false);
        this.wildNightViews.showPremium(false);
        this.wildNightViews.showLevels(false);
        this.wildNightViews.showRating(false);
        this.wildNightViews.showModal(false);
        this.chrome.setVisibility(8);
    }

    @Override
    public void setChromeVisible(boolean z) {
        this.chrome.setVisibility(z ? 0 : 8);
    }

    @Override
    public void setMainPageControlsVisible(boolean z) {
        this.wildNightViews.showMain(z);
    }

    @Override
    public void setTasksPageVisible(boolean z) {
        this.wildNightViews.showTasks(z);
    }

    @Override
    public String formatExperience(int i, int i2) {
        return i + " / " + i2;
    }

    @Override
    public void applyNavigationState(View container, TextView text, ImageView icon, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        container.setAlpha(1.0f);
        container.setBackground(null);
        int i4 = z ? this.textColor : this.navInactiveColor;
        text.setTextColor(i4);
        icon.setImageTintList(ColorStateList.valueOf(i4));
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassUi$Companion;", "", "<init>", "()V", "navigationViews", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;", "root", "Landroid/view/View;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BattlePassNavigationViews navigationViews(View root) {
            Intrinsics.checkNotNullParameter(root, "root");
            View findViewById = root.findViewById(R.id.wild_night_back_button);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            View findViewById2 = root.findViewById(R.id.wild_night_main_nav_button);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            View findViewById3 = root.findViewById(R.id.wild_night_main_nav_text);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            View findViewById4 = root.findViewById(R.id.wild_night_main_nav_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            BattlePassNavigationItemViews battlePassNavigationItemViews = new BattlePassNavigationItemViews(findViewById2, (TextView) findViewById3, (ImageView) findViewById4);
            View findViewById5 = root.findViewById(R.id.wild_night_tasks_nav_button);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            View findViewById6 = root.findViewById(R.id.wild_night_tasks_nav_text);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            View findViewById7 = root.findViewById(R.id.wild_night_tasks_nav_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            BattlePassNavigationItemViews battlePassNavigationItemViews2 = new BattlePassNavigationItemViews(findViewById5, (TextView) findViewById6, (ImageView) findViewById7);
            View findViewById8 = root.findViewById(R.id.wild_night_cases_nav_button);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            View findViewById9 = root.findViewById(R.id.wild_night_cases_nav_text);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
            View findViewById10 = root.findViewById(R.id.wild_night_cases_nav_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
            BattlePassNavigationItemViews battlePassNavigationItemViews3 = new BattlePassNavigationItemViews(findViewById8, (TextView) findViewById9, (ImageView) findViewById10);
            View findViewById11 = root.findViewById(R.id.wild_night_currency_container);
            Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
            View findViewById12 = root.findViewById(R.id.wild_night_currency_text);
            Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
            View findViewById13 = root.findViewById(R.id.wild_night_currency_add_button);
            View findViewById14 = root.findViewById(R.id.wild_night_rating_nav_button);
            Intrinsics.checkNotNullExpressionValue(findViewById14, "findViewById(...)");
            View findViewById15 = root.findViewById(R.id.wild_night_rating_nav_text);
            Intrinsics.checkNotNullExpressionValue(findViewById15, "findViewById(...)");
            View findViewById16 = root.findViewById(R.id.wild_night_rating_nav_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById16, "findViewById(...)");
            return new BattlePassNavigationViews(findViewById, battlePassNavigationItemViews, battlePassNavigationItemViews2, battlePassNavigationItemViews3, findViewById11, (TextView) findViewById12, findViewById13, new BattlePassNavigationItemViews(findViewById14, (TextView) findViewById15, (ImageView) findViewById16));
        }
    }
}
