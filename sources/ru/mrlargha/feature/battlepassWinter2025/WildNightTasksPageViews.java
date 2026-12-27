package ru.mrlargha.feature.battlepassWinter2025;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.data.CategoryType;
import ru.mrlargha.feature.battlepassWinter2025.databinding.WinterBattlepassTasksLayoutBinding;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/WildNightTasksPageViews;", "", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getRoot", "()Landroid/view/View;", "legacy", "Lru/mrlargha/feature/battlepassWinter2025/databinding/WinterBattlepassTasksLayoutBinding;", "coordinator", "Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "getCoordinator", "()Lru/mrlargha/feature/battlepassWinter2025/BattlePassTasksPageViews;", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WildNightTasksPageViews {
    private final BattlePassTasksPageViews coordinator;
    private final WinterBattlepassTasksLayoutBinding legacy;
    private final View root;

    public WildNightTasksPageViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
        WinterBattlepassTasksLayoutBinding bind = WinterBattlepassTasksLayoutBinding.bind(root.findViewById(R.id.wild_night_tasks_legacy));
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.legacy = bind;
        CategoryType categoryType = CategoryType.DAILY;
        RelativeLayout buttonDailyTasks = bind.buttonDailyTasks;
        Intrinsics.checkNotNullExpressionValue(buttonDailyTasks, "buttonDailyTasks");
        TextView buttonDailyTasksText = bind.buttonDailyTasksText;
        Intrinsics.checkNotNullExpressionValue(buttonDailyTasksText, "buttonDailyTasksText");
        CategoryType categoryType2 = CategoryType.SHOP;
        RelativeLayout buttonShopTasks = bind.buttonShopTasks;
        Intrinsics.checkNotNullExpressionValue(buttonShopTasks, "buttonShopTasks");
        TextView buttonShopTasksText = bind.buttonShopTasksText;
        Intrinsics.checkNotNullExpressionValue(buttonShopTasksText, "buttonShopTasksText");
        CategoryType categoryType3 = CategoryType.LONG;
        RelativeLayout buttonLongTasks = bind.buttonLongTasks;
        Intrinsics.checkNotNullExpressionValue(buttonLongTasks, "buttonLongTasks");
        TextView buttonLongTasksText = bind.buttonLongTasksText;
        Intrinsics.checkNotNullExpressionValue(buttonLongTasksText, "buttonLongTasksText");
        CategoryType categoryType4 = CategoryType.PREMIUM;
        RelativeLayout buttonPremiumTasks = bind.buttonPremiumTasks;
        Intrinsics.checkNotNullExpressionValue(buttonPremiumTasks, "buttonPremiumTasks");
        TextView buttonPremiumTasksText = bind.buttonPremiumTasksText;
        Intrinsics.checkNotNullExpressionValue(buttonPremiumTasksText, "buttonPremiumTasksText");
        Map mapOf = MapsKt.mapOf(TuplesKt.to(categoryType, new BattlePassTaskCategoryViews(buttonDailyTasks, buttonDailyTasksText)), TuplesKt.to(categoryType2, new BattlePassTaskCategoryViews(buttonShopTasks, buttonShopTasksText)), TuplesKt.to(categoryType3, new BattlePassTaskCategoryViews(buttonLongTasks, buttonLongTasksText)), TuplesKt.to(categoryType4, new BattlePassTaskCategoryViews(buttonPremiumTasks, buttonPremiumTasksText)));
        RecyclerView commonTaskRecycleView = bind.commonTaskRecycleView;
        Intrinsics.checkNotNullExpressionValue(commonTaskRecycleView, "commonTaskRecycleView");
        LinearLayout taskContainerListIsEmpty = bind.taskContainerListIsEmpty;
        Intrinsics.checkNotNullExpressionValue(taskContainerListIsEmpty, "taskContainerListIsEmpty");
        ProgressBar tasksLoading = bind.tasksLoading;
        Intrinsics.checkNotNullExpressionValue(tasksLoading, "tasksLoading");
        RelativeLayout currTaskInfoContainer = bind.currTaskInfoContainer;
        Intrinsics.checkNotNullExpressionValue(currTaskInfoContainer, "currTaskInfoContainer");
        RelativeLayout relativeLayout = currTaskInfoContainer;
        TextView tasksTimeText = bind.tasksTimeText;
        Intrinsics.checkNotNullExpressionValue(tasksTimeText, "tasksTimeText");
        TextView remainingTimeText = bind.remainingTimeText;
        Intrinsics.checkNotNullExpressionValue(remainingTimeText, "remainingTimeText");
        TextView levelPassText = bind.levelPassText;
        Intrinsics.checkNotNullExpressionValue(levelPassText, "levelPassText");
        TextView mainExperienceText = bind.mainExperienceText;
        Intrinsics.checkNotNullExpressionValue(mainExperienceText, "mainExperienceText");
        LinearProgressIndicator progressExperience = bind.progressExperience;
        Intrinsics.checkNotNullExpressionValue(progressExperience, "progressExperience");
        ImageView buyLevelsBtnSd = bind.buyLevelsBtnSd;
        Intrinsics.checkNotNullExpressionValue(buyLevelsBtnSd, "buyLevelsBtnSd");
        ImageView imageView = buyLevelsBtnSd;
        TextView taskInfoTitle = bind.taskInfoTitle;
        Intrinsics.checkNotNullExpressionValue(taskInfoTitle, "taskInfoTitle");
        TextView taskInfoDesc = bind.taskInfoDesc;
        Intrinsics.checkNotNullExpressionValue(taskInfoDesc, "taskInfoDesc");
        TextView itemCount = bind.itemCount;
        Intrinsics.checkNotNullExpressionValue(itemCount, "itemCount");
        TextView progressInPercentText = bind.progressInPercentText;
        Intrinsics.checkNotNullExpressionValue(progressInPercentText, "progressInPercentText");
        LinearLayout progressDoneContainer = bind.progressDoneContainer;
        Intrinsics.checkNotNullExpressionValue(progressDoneContainer, "progressDoneContainer");
        LinearLayout linearLayout = progressDoneContainer;
        ProgressBar taskInfoProgressBar = bind.taskInfoProgressBar;
        Intrinsics.checkNotNullExpressionValue(taskInfoProgressBar, "taskInfoProgressBar");
        RecyclerView taskItemsRewardsList = bind.taskItemsRewardsList;
        Intrinsics.checkNotNullExpressionValue(taskItemsRewardsList, "taskItemsRewardsList");
        RelativeLayout buttonTaskInfoGetReward = bind.buttonTaskInfoGetReward;
        Intrinsics.checkNotNullExpressionValue(buttonTaskInfoGetReward, "buttonTaskInfoGetReward");
        RelativeLayout relativeLayout2 = buttonTaskInfoGetReward;
        TextView buttonTaskInfoText = bind.buttonTaskInfoText;
        Intrinsics.checkNotNullExpressionValue(buttonTaskInfoText, "buttonTaskInfoText");
        CustomCardView taskInfoPremiumLockContainer = bind.taskInfoPremiumLockContainer;
        Intrinsics.checkNotNullExpressionValue(taskInfoPremiumLockContainer, "taskInfoPremiumLockContainer");
        TextView btnBuyPremiumLock = bind.btnBuyPremiumLock;
        Intrinsics.checkNotNullExpressionValue(btnBuyPremiumLock, "btnBuyPremiumLock");
        this.coordinator = new BattlePassTasksPageViews(root, mapOf, commonTaskRecycleView, taskContainerListIsEmpty, tasksLoading, relativeLayout, tasksTimeText, remainingTimeText, levelPassText, mainExperienceText, progressExperience, imageView, taskInfoTitle, taskInfoDesc, itemCount, progressInPercentText, linearLayout, taskInfoProgressBar, taskItemsRewardsList, relativeLayout2, buttonTaskInfoText, taskInfoPremiumLockContainer, btnBuyPremiumLock);
    }

    public final View getRoot() {
        return this.root;
    }

    public final BattlePassTasksPageViews getCoordinator() {
        return this.coordinator;
    }
}
