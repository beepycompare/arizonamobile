package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.UpdateServiceContract;
import kotlin.Metadata;
import ru.mrlargha.feature.battlepassWinter2025.data.CategoryType;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassLayoutBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkGiftDialogBinding;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassPinkPremiumLayoutBinding;
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u00100\u001a\u000201H&J\u0010\u00102\u001a\u0002012\u0006\u00103\u001a\u00020#H&J\u0010\u00104\u001a\u0002012\u0006\u00103\u001a\u00020#H&J\u0010\u00105\u001a\u0002012\u0006\u00103\u001a\u00020#H&J\u0010\u00106\u001a\u0002012\u0006\u00107\u001a\u000208H&J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000208H&J\u0018\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u0002082\u0006\u0010>\u001a\u000208H&J \u0010?\u001a\u0002012\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u000208H&J@\u0010D\u001a\u0002012\u0006\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020#2\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u0002082\u0006\u0010K\u001a\u000208H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u0004\u0018\u00010'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u0004\u0018\u00010+X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0012\u0010.\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%¨\u0006LÀ\u0006\u0003"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/BattlePassUi;", "", "host", "Landroid/view/View;", "getHost", "()Landroid/view/View;", "binding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "getBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassLayoutBinding;", "wildNight", "Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "getWildNight", "()Lru/mrlargha/feature/battlepassWinter2025/WildNightBattlePassViews;", "itemLayouts", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassItemLayouts;", "getItemLayouts", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassItemLayouts;", "navigation", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;", "getNavigation", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassNavigationViews;", "mainPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "getMainPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassMainPageViews;", "tasksPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "getTasksPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "ratingPage", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "getRatingPage", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassRatingPage;", "superPrizesEnabled", "", "getSuperPrizesEnabled", "()Z", "premiumPageBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "getPremiumPageBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkPremiumLayoutBinding;", "giftDialogBinding", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "getGiftDialogBinding", "()Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassPinkGiftDialogBinding;", "keepMainNavigationSelectedOnSecondaryPages", "getKeepMainNavigationSelectedOnSecondaryPages", "prepare", "", "setChromeVisible", "visible", "setMainPageControlsVisible", "setTasksPageVisible", "bindCompletedLevel", "completedLevel", "", "formatAzCoins", "", "amount", "formatExperience", UpdateServiceContract.BundleKey.CURRENT, "maximum", "applyTaskCategoryState", "selectedCategory", "Lru/mrlargha/feature/battlepassWinter2025/data/CategoryType;", "activeTextColor", "inactiveTextColor", "applyNavigationState", TtmlNode.RUBY_CONTAINER, "text", "Landroid/widget/TextView;", "icon", "Landroid/widget/ImageView;", "selected", "selectedBackgroundColor", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface BattlePassUi {
    void applyNavigationState(View view, TextView textView, ImageView imageView, boolean z, int i, int i2, int i3);

    void applyTaskCategoryState(CategoryType categoryType, int i, int i2);

    void bindCompletedLevel(int i);

    String formatAzCoins(int i);

    String formatExperience(int i, int i2);

    WinterBattlepassLayoutBinding getBinding();

    WinterBattlepassPinkGiftDialogBinding mo12037getGiftDialogBinding();

    View getHost();

    BattlePassItemLayouts getItemLayouts();

    boolean getKeepMainNavigationSelectedOnSecondaryPages();

    BattlePassMainPageViews getMainPage();

    BattlePassNavigationViews getNavigation();

    WinterBattlepassPinkPremiumLayoutBinding mo12038getPremiumPageBinding();

    BattlePassRatingPage getRatingPage();

    boolean getSuperPrizesEnabled();

    BattlePassTasksPageViews getTasksPage();

    WildNightBattlePassViews getWildNight();

    void prepare();

    void setChromeVisible(boolean z);

    void setMainPageControlsVisible(boolean z);

    void setTasksPageVisible(boolean z);
}
