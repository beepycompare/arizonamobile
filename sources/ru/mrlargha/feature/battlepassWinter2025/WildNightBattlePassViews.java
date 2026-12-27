package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.metadata.internal.metadata.jvm.deserialization.JvmProtoBufUtil;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaBattlePassContract;
import ru.mrlargha.feature.battlepassWinter2025.data.ArizonaSuperReward;
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010>\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010?\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010@\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u000e\u0010A\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u0015\u0010B\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010D¢\u0006\u0002\u0010EJ\u001f\u0010F\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010G\u001a\u00020<¢\u0006\u0002\u0010HJ\u0015\u0010I\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010D¢\u0006\u0002\u0010EJ\u000e\u0010J\u001a\u00020:2\u0006\u0010\u0011\u001a\u000206J\u0016\u0010K\u001a\u00020:2\u0006\u0010L\u001a\u0002062\u0006\u0010M\u001a\u000206J\u0094\u0001\u0010N\u001a\u00020:2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0P2\u0006\u0010R\u001a\u00020<2\u0006\u0010M\u001a\u00020626\u0010S\u001a2\u0012\u0013\u0012\u001106¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(W\u0012\u0013\u0012\u00110<¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(X\u0012\u0004\u0012\u00020:0T26\u0010Y\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(Z\u0012\u0013\u0012\u00110[¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020:0TJ\u0010\u0010]\u001a\u00020[2\u0006\u0010^\u001a\u00020DH\u0002R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\bR\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010-\u001a\u0006\u0012\u0002\b\u00030.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006_"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "", "hostRoot", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "root", "getRoot", "()Landroid/view/View;", JvmProtoBufUtil.DEFAULT_MODULE_NAME, "Lru/mrlargha/feature/battlepassWinter2025/WildNightMainPageViews;", "getMain", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightMainPageViews;", "tasks", "Lru/mrlargha/feature/battlepassWinter2025/WildNightTasksPageViews;", "getTasks", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightTasksPageViews;", ArizonaBattlePassContract.PAGE_PREMIUM, "Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumPageViews;", "getPremium", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightPremiumPageViews;", "levels", "Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelsPageViews;", "getLevels", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightLevelsPageViews;", "modal", "Lru/mrlargha/feature/battlepassWinter2025/WildNightModalViews;", "getModal", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightModalViews;", ArizonaBattlePassContract.PAGE_RATING, "Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage;", "getRating", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightRatingPage;", "secretRewards", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage;", "getSecretRewards", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightSecretRewardsPage;", "passCoinsContainer", "getPassCoinsContainer", "passCoinsText", "Landroid/widget/TextView;", "getPassCoinsText", "()Landroid/widget/TextView;", "wildNightSuperRewardsAdapter", "Lru/mrlargha/feature/battlepassWinter2025/WildNightSuperRewardAdapter;", "superRewardsAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "getSuperRewardsAdapter", "()Landroidx/recyclerview/widget/RecyclerView$Adapter;", "modalImage", "Landroid/widget/ImageView;", "getModalImage", "()Landroid/widget/ImageView;", "modalImageFallback", "", "getModalImageFallback", "()I", "showMain", "", "visible", "", "showTasks", "showPremium", "showLevels", "showRating", "showModal", "renderPremiumTimer", "remainingSeconds", "", "(Ljava/lang/Long;)V", "renderCooldown", "enabled", "(Ljava/lang/Long;Z)V", "renderModalTimer", "bindPassStatus", "bindTotalLevel", "completedPasses", "totalLevel", "bindSuperRewards", "rewards", "", "Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaSuperReward;", "hasPremium", "onClick", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.LEVEL, "info", "onLabelClick", "anchor", "", "description", "formatDuration", "totalSeconds", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightBattlePassViews {
    private final WildNightLevelsPageViews levels;
    private final WildNightMainPageViews main;
    private final WildNightModalViews modal;
    private final int modalImageFallback;
    private final View passCoinsContainer;
    private final TextView passCoinsText;
    private final WildNightPremiumPageViews premium;
    private final WildNightRatingPage rating;
    private final View root;
    private final WildNightSecretRewardsPage secretRewards;
    private final WildNightTasksPageViews tasks;
    private final WildNightSuperRewardAdapter wildNightSuperRewardsAdapter;

    public WildNightBattlePassViews(View hostRoot) {
        Intrinsics.checkNotNullParameter(hostRoot, "hostRoot");
        this.root = hostRoot;
        View findViewById = hostRoot.findViewById(R.id.wild_night_main_page);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.main = new WildNightMainPageViews(findViewById);
        View findViewById2 = hostRoot.findViewById(R.id.wild_night_tasks_page);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.tasks = new WildNightTasksPageViews(findViewById2);
        View findViewById3 = hostRoot.findViewById(R.id.wild_night_premium_page);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.premium = new WildNightPremiumPageViews(findViewById3);
        View findViewById4 = hostRoot.findViewById(R.id.wild_night_levels_page);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.levels = new WildNightLevelsPageViews(findViewById4);
        View findViewById5 = hostRoot.findViewById(R.id.wild_night_modal);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.modal = new WildNightModalViews(findViewById5);
        View findViewById6 = hostRoot.findViewById(R.id.wild_night_rating_page);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.rating = new WildNightRatingPage(findViewById6);
        View findViewById7 = hostRoot.findViewById(R.id.wild_night_secret_rewards_page);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.secretRewards = new WildNightSecretRewardsPage(findViewById7);
        View findViewById8 = hostRoot.findViewById(R.id.wild_night_pass_coins_container);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.passCoinsContainer = findViewById8;
        View findViewById9 = hostRoot.findViewById(R.id.wild_night_pass_coins_text);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        this.passCoinsText = (TextView) findViewById9;
        this.wildNightSuperRewardsAdapter = new WildNightSuperRewardAdapter(CollectionsKt.emptyList(), false, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                ((Integer) obj).intValue();
                ((Boolean) obj2).booleanValue();
                unit = Unit.INSTANCE;
                return unit;
            }
        }, new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return WildNightBattlePassViews.wildNightSuperRewardsAdapter$lambda$1((View) obj, (String) obj2);
            }
        });
        this.modalImageFallback = ru.mrlargha.commonui.R.drawable.image_placeholder;
    }

    public final View getRoot() {
        return this.root;
    }

    public final WildNightMainPageViews getMain() {
        return this.main;
    }

    public final WildNightTasksPageViews getTasks() {
        return this.tasks;
    }

    public final WildNightPremiumPageViews getPremium() {
        return this.premium;
    }

    public final WildNightLevelsPageViews getLevels() {
        return this.levels;
    }

    public final WildNightModalViews getModal() {
        return this.modal;
    }

    public final WildNightRatingPage getRating() {
        return this.rating;
    }

    public final WildNightSecretRewardsPage getSecretRewards() {
        return this.secretRewards;
    }

    public final View getPassCoinsContainer() {
        return this.passCoinsContainer;
    }

    public final TextView getPassCoinsText() {
        return this.passCoinsText;
    }

    static final Unit wildNightSuperRewardsAdapter$lambda$1(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final RecyclerView.Adapter<?> getSuperRewardsAdapter() {
        return this.wildNightSuperRewardsAdapter;
    }

    public final ImageView getModalImage() {
        return this.modal.getImage();
    }

    public final int getModalImageFallback() {
        return this.modalImageFallback;
    }

    public final void showMain(boolean z) {
        this.main.getRoot().setVisibility(z ? 0 : 8);
    }

    public final void showTasks(boolean z) {
        this.tasks.getRoot().setVisibility(z ? 0 : 8);
    }

    public final void showPremium(boolean z) {
        this.premium.getRoot().setVisibility(z ? 0 : 8);
    }

    public final void showLevels(boolean z) {
        this.levels.getRoot().setVisibility(z ? 0 : 8);
    }

    public final void showRating(boolean z) {
        this.rating.setVisible(z);
    }

    public final void showModal(boolean z) {
        this.modal.getRoot().setVisibility(z ? 0 : 8);
    }

    public final void renderPremiumTimer(Long l) {
        this.premium.getPersonalDiscountText().setVisibility(l != null ? 0 : 8);
        if (l != null) {
            this.premium.getPersonalDiscountText().setText(this.root.getContext().getString(R.string.wild_night_personal_discount, formatDuration(l.longValue())));
        }
    }

    public static void renderCooldown$default(WildNightBattlePassViews wildNightBattlePassViews, Long l, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        wildNightBattlePassViews.renderCooldown(l, z);
    }

    public final void renderCooldown(Long l, boolean z) {
        this.levels.getCooldownText().setVisibility(l != null ? 0 : 8);
        this.levels.getCooldownText().setEnabled(z);
        if (l != null) {
            this.levels.getCooldownText().setText(this.root.getContext().getString(R.string.wild_night_cooldown, formatDuration(l.longValue())));
        }
    }

    public final void renderModalTimer(Long l) {
        this.modal.getDiscountTimer().setVisibility(l != null ? 0 : 8);
        if (l != null) {
            this.modal.getDiscountTimer().setText(this.root.getContext().getString(R.string.wild_night_modal_discount, formatDuration(l.longValue())));
        }
    }

    public final void bindPassStatus(int i) {
        int i2 = i >= 2 ? R.string.wild_night_badge_premium_plus : R.string.wild_night_badge_premium;
        this.main.getPassBadge().setVisibility(i > 0 ? 0 : 8);
        this.main.getPassBadgeText().setText(i2);
        this.levels.getPremiumAction().setVisibility(i > 0 ? 0 : 8);
        this.levels.getPremiumActionText().setText(i2);
    }

    public final void bindTotalLevel(int i, int i2) {
        boolean z = i > 0;
        this.main.getTotalLevelChip().setVisibility(z ? 0 : 8);
        this.main.getTotalLevelText().setText(String.valueOf(i2));
        this.main.getRemainingChip().setMinimumWidth(z ? 0 : this.main.getPremiumAction().getContainer().getLayoutParams().width);
    }

    public final void bindSuperRewards(List<ArizonaSuperReward> rewards, boolean z, int i, Function2<? super Integer, ? super Boolean, Unit> onClick, Function2<? super View, ? super String, Unit> onLabelClick) {
        Intrinsics.checkNotNullParameter(rewards, "rewards");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onLabelClick, "onLabelClick");
        this.wildNightSuperRewardsAdapter.setData(rewards, z, i, onClick, onLabelClick);
    }

    private final String formatDuration(long j) {
        long coerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        String format = String.format(Locale.ROOT, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(TimeUnit.SECONDS.toHours(coerceAtLeast)), Long.valueOf(TimeUnit.SECONDS.toMinutes(coerceAtLeast) % 60), Long.valueOf(coerceAtLeast % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
