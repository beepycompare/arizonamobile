package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000fR\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightMainPageViews;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "levelItems", "Landroidx/recyclerview/widget/RecyclerView;", "getLevelItems", "()Landroidx/recyclerview/widget/RecyclerView;", "levelText", "Landroid/widget/TextView;", "getLevelText", "()Landroid/widget/TextView;", "passBadge", "getPassBadge", "passBadgeText", "getPassBadgeText", "premiumLabel", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "getPremiumLabel", "()Lru/mrlargha/commonui/utils/ui/CustomCardView;", "totalLevelChip", "getTotalLevelChip", "remainingChip", "getRemainingChip", "totalLevelText", "getTotalLevelText", "remainingTimeText", "getRemainingTimeText", "secretRewardsButton", "getSecretRewardsButton", "experienceText", "getExperienceText", "experienceProgress", "Landroid/widget/ProgressBar;", "getExperienceProgress", "()Landroid/widget/ProgressBar;", "premiumAction", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassPremiumActionViews;", "getPremiumAction", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassPremiumActionViews;", "buyLevelsButton", "getBuyLevelsButton", "coordinator", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "getCoordinator", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightMainPageViews {
    private final View buyLevelsButton;
    private final BattlePassMainPageViews coordinator;
    private final ProgressBar experienceProgress;
    private final TextView experienceText;
    private final RecyclerView levelItems;
    private final TextView levelText;
    private final View passBadge;
    private final TextView passBadgeText;
    private final BattlePassPremiumActionViews premiumAction;
    private final CustomCardView premiumLabel;
    private final View remainingChip;
    private final TextView remainingTimeText;
    private final View root;
    private final View secretRewardsButton;
    private final View totalLevelChip;
    private final TextView totalLevelText;

    public WildNightMainPageViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        View findViewById = root.findViewById(R.id.wild_night_main_level_items);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.levelItems = (RecyclerView) findViewById;
        View findViewById2 = root.findViewById(R.id.wild_night_main_level);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        TextView textView = (TextView) findViewById2;
        this.levelText = textView;
        View findViewById3 = root.findViewById(R.id.wild_night_main_pass_badge);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.passBadge = findViewById3;
        View findViewById4 = root.findViewById(R.id.wild_night_main_pass_badge_text);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.passBadgeText = (TextView) findViewById4;
        View findViewById5 = root.findViewById(R.id.wild_night_main_premium_label);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        CustomCardView customCardView = (CustomCardView) findViewById5;
        this.premiumLabel = customCardView;
        View findViewById6 = root.findViewById(R.id.wild_night_main_total_level_chip);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.totalLevelChip = findViewById6;
        View findViewById7 = root.findViewById(R.id.wild_night_main_remaining_chip);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.remainingChip = findViewById7;
        View findViewById8 = root.findViewById(R.id.wild_night_main_total_level);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.totalLevelText = (TextView) findViewById8;
        View findViewById9 = root.findViewById(R.id.wild_night_main_remaining_time);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        TextView textView2 = (TextView) findViewById9;
        this.remainingTimeText = textView2;
        View findViewById10 = root.findViewById(R.id.wild_night_main_secret_rewards);
        Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
        this.secretRewardsButton = findViewById10;
        View findViewById11 = root.findViewById(R.id.wild_night_main_experience_text);
        Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
        TextView textView3 = (TextView) findViewById11;
        this.experienceText = textView3;
        View findViewById12 = root.findViewById(R.id.wild_night_main_experience_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) findViewById12;
        this.experienceProgress = progressBar;
        View findViewById13 = root.findViewById(R.id.wild_night_main_premium_action);
        Intrinsics.checkNotNullExpressionValue(findViewById13, "findViewById(...)");
        View findViewById14 = root.findViewById(R.id.wild_night_main_premium_action_text);
        Intrinsics.checkNotNullExpressionValue(findViewById14, "findViewById(...)");
        BattlePassPremiumActionViews battlePassPremiumActionViews = new BattlePassPremiumActionViews(findViewById13, (TextView) findViewById14);
        this.premiumAction = battlePassPremiumActionViews;
        View findViewById15 = root.findViewById(R.id.wild_night_main_buy_levels_button);
        Intrinsics.checkNotNullExpressionValue(findViewById15, "findViewById(...)");
        this.buyLevelsButton = findViewById15;
        BattlePassTextureKt.setStretchedTexture(customCardView, R.drawable.wild_night_track_label_premium);
        this.coordinator = new BattlePassMainPageViews(battlePassPremiumActionViews, textView2, textView, textView3, progressBar, findViewById15);
    }

    public final View getRoot() {
        return this.root;
    }

    public final RecyclerView getLevelItems() {
        return this.levelItems;
    }

    public final TextView getLevelText() {
        return this.levelText;
    }

    public final View getPassBadge() {
        return this.passBadge;
    }

    public final TextView getPassBadgeText() {
        return this.passBadgeText;
    }

    public final CustomCardView getPremiumLabel() {
        return this.premiumLabel;
    }

    public final View getTotalLevelChip() {
        return this.totalLevelChip;
    }

    public final View getRemainingChip() {
        return this.remainingChip;
    }

    public final TextView getTotalLevelText() {
        return this.totalLevelText;
    }

    public final TextView getRemainingTimeText() {
        return this.remainingTimeText;
    }

    public final View getSecretRewardsButton() {
        return this.secretRewardsButton;
    }

    public final TextView getExperienceText() {
        return this.experienceText;
    }

    public final ProgressBar getExperienceProgress() {
        return this.experienceProgress;
    }

    public final BattlePassPremiumActionViews getPremiumAction() {
        return this.premiumAction;
    }

    public final View getBuyLevelsButton() {
        return this.buyLevelsButton;
    }

    public final BattlePassMainPageViews getCoordinator() {
        return this.coordinator;
    }
}
