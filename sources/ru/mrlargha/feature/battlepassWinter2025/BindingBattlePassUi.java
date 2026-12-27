package ru.mrlargha.feature.battlepassWinter2025;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.feature.battlepassWinter2025.data.CategoryType;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020!H\u0016J\u0010\u0010<\u001a\u0002092\u0006\u0010;\u001a\u00020!H\u0016J\u0010\u0010=\u001a\u0002092\u0006\u0010;\u001a\u00020!H\u0016J\u0010\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020@H\u0016J\u0018\u0010D\u001a\u00020B2\u0006\u0010E\u001a\u00020@2\u0006\u0010F\u001a\u00020@H\u0016J \u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020@2\u0006\u0010K\u001a\u00020@H\u0016J@\u0010L\u001a\u0002092\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020!2\u0006\u0010J\u001a\u00020@2\u0006\u0010K\u001a\u00020@2\u0006\u0010S\u001a\u00020@H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010 \u001a\u00020!X¤\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010%X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020!X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0016\u0010*\u001a\u0004\u0018\u00010+X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020!X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0016\u00100\u001a\u0004\u0018\u000101X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u00104\u001a\u0004\u0018\u000105X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006T"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BindingBattlePassUi;", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassUi;", "context", "Landroid/content/Context;", "host", "Landroid/view/View;", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "itemLayouts", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassItemLayouts;", "navigation", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;", "mainPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "tasksPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "<init>", "(Landroid/content/Context;Landroid/view/View;Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;Lru/mrlargha/feature/battlepassWinter2025/BattlePassItemLayouts;Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;)V", "getContext", "()Landroid/content/Context;", "getHost", "()Landroid/view/View;", "getBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "getItemLayouts", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassItemLayouts;", "getNavigation", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;", "getMainPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "getTasksPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "keepInactiveNavigationOpaque", "", "getKeepInactiveNavigationOpaque", "()Z", "wildNight", "Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "getWildNight", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "keepMainNavigationSelectedOnSecondaryPages", "getKeepMainNavigationSelectedOnSecondaryPages", "ratingPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "getRatingPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "superPrizesEnabled", "getSuperPrizesEnabled", "premiumPageBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "getPremiumPageBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "giftDialogBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "getGiftDialogBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "prepare", "", "setChromeVisible", "visible", "setMainPageControlsVisible", "setTasksPageVisible", "bindCompletedLevel", "completedLevel", "", "formatAzCoins", "", "amount", "formatExperience", UpdateServiceContract.BundleKey.CURRENT, "maximum", "applyTaskCategoryState", "selectedCategory", "Lru/mrlargha/feature/battlepassWinter2025/data/CategoryType;", "activeTextColor", "inactiveTextColor", "applyNavigationState", TtmlNode.RUBY_CONTAINER, "text", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", "selected", "selectedBackgroundColor", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class BindingBattlePassUi implements BattlePassUi {
    private final WinterBattlepassLayoutBinding binding;
    private final Context context;
    private final WinterBattlepassPinkGiftDialogBinding giftDialogBinding;
    private final View host;
    private final BattlePassItemLayouts itemLayouts;
    private final boolean keepMainNavigationSelectedOnSecondaryPages;
    private final BattlePassMainPageViews mainPage;
    private final BattlePassNavigationViews navigation;
    private final WinterBattlepassPinkPremiumLayoutBinding premiumPageBinding;
    private final BattlePassRatingPage ratingPage;
    private final boolean superPrizesEnabled;
    private final BattlePassTasksPageViews tasksPage;
    private final WildNightBattlePassViews wildNight;

    protected abstract boolean getKeepInactiveNavigationOpaque();

    @Override
    public void prepare() {
    }

    @Override
    public void setChromeVisible(boolean z) {
    }

    @Override
    public void setMainPageControlsVisible(boolean z) {
    }

    public BindingBattlePassUi(Context context, View host, WinterBattlepassLayoutBinding binding, BattlePassItemLayouts itemLayouts, BattlePassNavigationViews navigation, BattlePassMainPageViews mainPage, BattlePassTasksPageViews tasksPage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(itemLayouts, "itemLayouts");
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        Intrinsics.checkNotNullParameter(mainPage, "mainPage");
        Intrinsics.checkNotNullParameter(tasksPage, "tasksPage");
        this.context = context;
        this.host = host;
        this.binding = binding;
        this.itemLayouts = itemLayouts;
        this.navigation = navigation;
        this.mainPage = mainPage;
        this.tasksPage = tasksPage;
    }

    protected final Context getContext() {
        return this.context;
    }

    @Override
    public final View getHost() {
        return this.host;
    }

    @Override
    public final WinterBattlepassLayoutBinding getBinding() {
        return this.binding;
    }

    @Override
    public final BattlePassItemLayouts getItemLayouts() {
        return this.itemLayouts;
    }

    @Override
    public final BattlePassNavigationViews getNavigation() {
        return this.navigation;
    }

    @Override
    public final BattlePassMainPageViews getMainPage() {
        return this.mainPage;
    }

    @Override
    public final BattlePassTasksPageViews getTasksPage() {
        return this.tasksPage;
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

    @Override
    public WinterBattlepassPinkPremiumLayoutBinding mo12019getPremiumPageBinding() {
        return this.premiumPageBinding;
    }

    @Override
    public WinterBattlepassPinkGiftDialogBinding mo12018getGiftDialogBinding() {
        return this.giftDialogBinding;
    }

    @Override
    public void setTasksPageVisible(boolean z) {
        this.tasksPage.getRoot().setVisibility(z ? 0 : 8);
    }

    @Override
    public void bindCompletedLevel(int i) {
        LinearLayout bpLevel = this.binding.bpLevel;
        Intrinsics.checkNotNullExpressionValue(bpLevel, "bpLevel");
        bpLevel.setVisibility(i <= 100 ? 4 : 0);
        this.binding.tvBpLevel.setText(String.valueOf(i));
    }

    @Override
    public String formatAzCoins(int i) {
        return String.valueOf(i);
    }

    @Override
    public String formatExperience(int i, int i2) {
        return i + "/" + i2;
    }

    @Override
    public void applyTaskCategoryState(CategoryType selectedCategory, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        for (Map.Entry<CategoryType, BattlePassTaskCategoryViews> entry : this.tasksPage.getCategories().entrySet()) {
            CategoryType key = entry.getKey();
            BattlePassTaskCategoryViews value = entry.getValue();
            boolean z = key == selectedCategory;
            if (z) {
                i3 = R.drawable.background_az_battlepass_type_task_enabled;
            } else if (key == CategoryType.PREMIUM) {
                i3 = R.drawable.background_az_battlepass_type_task_premium;
            } else {
                i3 = R.drawable.background_az_battlepass_type_task_disabled;
            }
            value.getContainer().setBackgroundResource(i3);
            value.getText().setTextColor(z ? i : i2);
        }
    }

    @Override
    public void applyNavigationState(View container, TextView text, ImageView icon, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (!z) {
            i = i2;
        }
        container.setAlpha((getKeepInactiveNavigationOpaque() || z) ? 1.0f : 0.5f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.context.getResources().getDimension(ru.mrlargha.commonui.R.dimen._4sdp));
        if (!z) {
            i3 = 0;
        }
        gradientDrawable.setColor(i3);
        container.setBackground(gradientDrawable);
        text.setTextColor(i);
        icon.setImageTintList(ColorStateList.valueOf(i));
    }
}
