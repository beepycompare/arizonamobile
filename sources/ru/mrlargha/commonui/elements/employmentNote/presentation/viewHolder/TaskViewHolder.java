package ru.mrlargha.commonui.elements.employmentNote.presentation.viewHolder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import com.google.android.material.textview.MaterialTextView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.miami.game.core.connection.resolver.FirebaseConfigHelper;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.ItemTasksBinding;
import ru.mrlargha.commonui.elements.employmentNote.domain.FractionTasks;
import ru.mrlargha.commonui.elements.employmentNote.domain.RewardType;
import ru.mrlargha.commonui.elements.employmentNote.domain.TaskIndicator;
import ru.mrlargha.commonui.elements.employmentNote.domain.TaskInfo;
import ru.mrlargha.commonui.elements.employmentNote.presentation.EmploymentTaskScreen;
import ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskRewardAdapter;
import ru.mrlargha.commonui.elements.employmentNote.presentation.viewHolder.TaskViewHolder;
import ru.mrlargha.commonui.utils.PicassoLoadSafeKt;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.Winter2025BattlePassScreen;
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001;BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001a\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0017\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0007H\u0002J \u0010'\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J \u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007H\u0002J \u0010.\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007H\u0002J\u0018\u00100\u001a\u00020\b2\u0006\u00101\u001a\u0002022\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u00103\u001a\u00020\bH\u0002J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0019H\u0002J\u001b\u00107\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010\u0007H\u0003b\u0002\b9¢\u0006\u0002\u0010\"J\u0016\u00108\u001a\u00020\u00072\f\b\u0001\u0010:\u001a\u00020\u0007:\u0002\b9H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/presentation/viewHolder/TaskViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/ItemTasksBinding;", "onItemClicked", "Lkotlin/Function2;", "Lru/mrlargha/commonui/elements/employmentNote/domain/TaskInfo;", "", "", "onShowClueClicked", "Lkotlin/Function1;", "Lru/mrlargha/commonui/elements/employmentNote/domain/FractionTasks;", "context", "Landroid/content/Context;", "<init>", "(Lru/mrlargha/commonui/databinding/ItemTasksBinding;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "timerRunnable", "Ljava/lang/Runnable;", "bind", FishingGameProtocol.CATCH_TYPE_ITEM, "position", "selectedItemPosition", "isVisible", "", "receivedAtMs", "", "recycle", "applyRowStyle", RemoteConfigConstants.ResponseFieldKey.STATE, "Lru/mrlargha/commonui/elements/employmentNote/presentation/viewHolder/TaskViewHolder$RowState;", "bindIcon", "taskItem", "defaultIconRes", "type", "(Ljava/lang/Integer;)I", "applyConfigIconStyle", "isInfo", "setLegacyIcon", "drawable", "bindIndicator", "isInfoRow", "stepText", "", "step", "steps", SantaChaseIntroScreen.ANNOTATION_ACCENT, "bindSteps", "currentColor", "startTimer", "indicator", "Lru/mrlargha/commonui/elements/employmentNote/domain/TaskIndicator;", "stopTimer", "formatTimer", "", "seconds", "indicatorColorRes", "color", "Landroidx/annotation/ColorRes;", "res", "RowState", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TaskViewHolder extends RecyclerView.ViewHolder {
    private final ItemTasksBinding binding;
    private final Context context;
    private final Function2<TaskInfo, Integer, Unit> onItemClicked;
    private final Function1<FractionTasks, Unit> onShowClueClicked;
    private Runnable timerRunnable;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RowState.values().length];
            try {
                iArr[RowState.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RowState.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RowState.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TaskViewHolder(ItemTasksBinding binding, Function2<? super TaskInfo, ? super Integer, Unit> onItemClicked, Function1<? super FractionTasks, Unit> onShowClueClicked, Context context) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onShowClueClicked, "onShowClueClicked");
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = binding;
        this.onItemClicked = onItemClicked;
        this.onShowClueClicked = onShowClueClicked;
        this.context = context;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/presentation/viewHolder/TaskViewHolder$RowState;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "COMPLETED", "INFO", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class RowState {
        private static final EnumEntries $ENTRIES;
        private static final RowState[] $VALUES;
        public static final RowState DEFAULT = new RowState("DEFAULT", 0);
        public static final RowState COMPLETED = new RowState("COMPLETED", 1);
        public static final RowState INFO = new RowState("INFO", 2);

        private static final RowState[] $values() {
            return new RowState[]{DEFAULT, COMPLETED, INFO};
        }

        public static EnumEntries<RowState> getEntries() {
            return $ENTRIES;
        }

        public static RowState valueOf(String str) {
            return (RowState) Enum.valueOf(RowState.class, str);
        }

        public static RowState[] values() {
            return (RowState[]) $VALUES.clone();
        }

        static {
            RowState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RowState(String str, int i) {
        }
    }

    public final void bind(final TaskInfo item, final int i, int i2, boolean z, long j) {
        RowState rowState;
        Object obj;
        Intrinsics.checkNotNullParameter(item, "item");
        ItemTasksBinding itemTasksBinding = this.binding;
        stopTimer();
        TaskRewardAdapter taskRewardAdapter = new TaskRewardAdapter();
        itemTasksBinding.rvTaskRewards.setAdapter(taskRewardAdapter);
        Integer info = item.getInfo();
        boolean z2 = true;
        final boolean z3 = info != null && info.intValue() == 1;
        if (z3) {
            rowState = RowState.INFO;
        } else {
            rowState = item.getCompleted() == 1 ? RowState.COMPLETED : RowState.DEFAULT;
        }
        applyRowStyle(rowState);
        Iterator<T> it = EmploymentTaskScreen.Companion.getFractionTasks().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((FractionTasks) obj).getId() == item.getId()) {
                break;
            }
        }
        final FractionTasks fractionTasks = (FractionTasks) obj;
        bindIcon(fractionTasks, rowState);
        Button btnShowClue = itemTasksBinding.btnShowClue;
        Intrinsics.checkNotNullExpressionValue(btnShowClue, "btnShowClue");
        btnShowClue.setVisibility(fractionTasks != null && rowState == RowState.DEFAULT ? 0 : 8);
        itemTasksBinding.btnShowClue.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TaskViewHolder.bind$lambda$0$1(FractionTasks.this, this, view);
            }
        });
        String description = fractionTasks != null ? fractionTasks.getDescription() : null;
        if (description == null) {
            description = "";
        }
        List<RewardType> redwards = fractionTasks != null ? fractionTasks.getRedwards() : null;
        if (redwards == null) {
            redwards = CollectionsKt.emptyList();
        }
        MaterialTextView materialTextView = itemTasksBinding.tvTaskInfo;
        String title = fractionTasks != null ? fractionTasks.getTitle() : null;
        materialTextView.setText(title != null ? title : "");
        String str = description;
        itemTasksBinding.tvTaskDescription.setText(str);
        MaterialTextView tvTaskDescription = itemTasksBinding.tvTaskDescription;
        Intrinsics.checkNotNullExpressionValue(tvTaskDescription, "tvTaskDescription");
        tvTaskDescription.setVisibility(!StringsKt.isBlank(str) ? 0 : 8);
        CustomCardView cardTaskHint = itemTasksBinding.cardTaskHint;
        Intrinsics.checkNotNullExpressionValue(cardTaskHint, "cardTaskHint");
        CustomCardView customCardView = cardTaskHint;
        String hint = fractionTasks != null ? fractionTasks.getHint() : null;
        customCardView.setVisibility(!(hint == null || StringsKt.isBlank(hint)) ? 0 : 8);
        itemTasksBinding.tvTaskHint.setText(fractionTasks != null ? fractionTasks.getHint() : null);
        taskRewardAdapter.submitList(redwards);
        MaterialTextView tvTaskReward = itemTasksBinding.tvTaskReward;
        Intrinsics.checkNotNullExpressionValue(tvTaskReward, "tvTaskReward");
        List<RewardType> list = redwards;
        tvTaskReward.setVisibility(!list.isEmpty() ? 0 : 8);
        RecyclerView rvTaskRewards = itemTasksBinding.rvTaskRewards;
        Intrinsics.checkNotNullExpressionValue(rvTaskRewards, "rvTaskRewards");
        rvTaskRewards.setVisibility(!list.isEmpty() ? 0 : 8);
        bindIndicator(item, z3, j);
        itemTasksBinding.ivTaskShow.setVisibility(z3 ? 4 : 0);
        itemTasksBinding.linearItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TaskViewHolder.bind$lambda$0$2(z3, this, item, i, view);
            }
        });
        if (z3 || i != i2 || z) {
            z2 = false;
        }
        LinearLayout expandedLayout = itemTasksBinding.expandedLayout;
        Intrinsics.checkNotNullExpressionValue(expandedLayout, "expandedLayout");
        expandedLayout.setVisibility(z2 ? 0 : 8);
        itemTasksBinding.ivTaskShow.setImageResource(z2 ? R.drawable.ic_task_close_arrow : R.drawable.ic_task_open_arrow);
    }

    public static final void bind$lambda$0$1(FractionTasks fractionTasks, TaskViewHolder taskViewHolder, View view) {
        if (fractionTasks != null) {
            taskViewHolder.onShowClueClicked.invoke(fractionTasks);
        }
    }

    public static final void bind$lambda$0$2(boolean z, TaskViewHolder taskViewHolder, TaskInfo taskInfo, int i, View view) {
        if (z) {
            return;
        }
        taskViewHolder.onItemClicked.invoke(taskInfo, Integer.valueOf(i));
    }

    public final void recycle() {
        stopTimer();
    }

    private final void applyRowStyle(RowState rowState) {
        Triple triple;
        ItemTasksBinding itemTasksBinding = this.binding;
        itemTasksBinding.bg.setBackground(null);
        int i = WhenMappings.$EnumSwitchMapping$0[rowState.ordinal()];
        if (i == 1) {
            triple = new Triple(Integer.valueOf(R.color.employment_task_green_row_center), Integer.valueOf(R.color.employment_task_row_bg), Integer.valueOf(R.color.employment_task_green_bg));
        } else if (i == 2) {
            triple = new Triple(Integer.valueOf(R.color.employment_task_blue_row_center), Integer.valueOf(R.color.employment_task_row_bg), Integer.valueOf(R.color.employment_task_blue_border));
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        } else {
            triple = new Triple(Integer.valueOf(R.color.employment_task_row_bg_center), Integer.valueOf(R.color.employment_task_row_bg), Integer.valueOf(R.color.employment_task_row_border));
        }
        int intValue = ((Number) triple.component1()).intValue();
        int intValue2 = ((Number) triple.component2()).intValue();
        int intValue3 = ((Number) triple.component3()).intValue();
        CustomCardView parentLayout = itemTasksBinding.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        CustomCardView.setBackground$default(parentLayout, color(intValue), color(intValue2), null, CustomCardView.GradientType.RADIAL, 4, null);
        itemTasksBinding.parentLayout.setBorder(color(intValue3));
    }

    private final void bindIcon(FractionTasks fractionTasks, final RowState rowState) {
        ItemTasksBinding itemTasksBinding = this.binding;
        if (rowState == RowState.COMPLETED) {
            setLegacyIcon(R.drawable.ic_task_done);
            return;
        }
        String icon = fractionTasks != null ? fractionTasks.getIcon() : null;
        String str = icon;
        if (str != null && !StringsKt.isBlank(str)) {
            setLegacyIcon(defaultIconRes(Integer.valueOf(fractionTasks.getType())));
            Picasso picasso = Picasso.get();
            Intrinsics.checkNotNullExpressionValue(picasso, "get(...)");
            PicassoLoadSafeKt.loadSafe(picasso, FirebaseConfigHelper.getProjectResourceUrl$default(FirebaseConfigHelper.INSTANCE, false, 1, null) + icon).noPlaceholder().into(itemTasksBinding.ivItemIcon, new Callback() {
                @Override
                public void onError(Exception exc) {
                }

                @Override
                public void onSuccess() {
                    TaskViewHolder.this.applyConfigIconStyle(rowState == TaskViewHolder.RowState.INFO);
                }
            });
            return;
        }
        Integer valueOf = fractionTasks != null ? Integer.valueOf(fractionTasks.getType()) : null;
        if (valueOf != null && valueOf.intValue() == 4) {
            itemTasksBinding.bg.setBackgroundResource(R.drawable.employement_task_bg_daily);
        } else if (valueOf != null && valueOf.intValue() == 5) {
            itemTasksBinding.bg.setBackgroundResource(R.drawable.employement_task_bg_global);
        }
        setLegacyIcon(defaultIconRes(fractionTasks != null ? Integer.valueOf(fractionTasks.getType()) : null));
    }

    private final int defaultIconRes(Integer num) {
        return (num != null && num.intValue() == 4) ? R.drawable.ic_daily_task : (num != null && num.intValue() == 5) ? R.drawable.ic_global_task : (num != null && num.intValue() == 6) ? R.drawable.ic_vicecity_task : R.drawable.ic_task_info;
    }

    public final void applyConfigIconStyle(boolean z) {
        ItemTasksBinding itemTasksBinding = this.binding;
        itemTasksBinding.cardItemIcon.setBackground(color(z ? R.color.employment_task_blue_bg : R.color.employment_task_icon_box));
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen._10sdp);
        itemTasksBinding.ivItemIcon.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        ImageViewCompat.setImageTintList(itemTasksBinding.ivItemIcon, ColorStateList.valueOf(color(z ? R.color.employment_task_blue : R.color.employment_task_white_50)));
    }

    private final void setLegacyIcon(int i) {
        ItemTasksBinding itemTasksBinding = this.binding;
        Picasso.get().cancelRequest(itemTasksBinding.ivItemIcon);
        itemTasksBinding.cardItemIcon.setBackground(color(17170445));
        itemTasksBinding.ivItemIcon.setPadding(0, 0, 0, 0);
        ImageViewCompat.setImageTintList(itemTasksBinding.ivItemIcon, null);
        itemTasksBinding.ivItemIcon.setImageResource(i);
    }

    private final void bindIndicator(TaskInfo taskInfo, boolean z, long j) {
        String string;
        ItemTasksBinding itemTasksBinding = this.binding;
        TaskIndicator indicator = taskInfo.getIndicator();
        boolean z2 = indicator == null && !z;
        LinearLayout layoutCounter = itemTasksBinding.layoutCounter;
        Intrinsics.checkNotNullExpressionValue(layoutCounter, "layoutCounter");
        layoutCounter.setVisibility(z2 ? 0 : 8);
        if (z2) {
            itemTasksBinding.tvTasksDone.setText(String.valueOf(taskInfo.getProgress()));
            itemTasksBinding.tvTasksRemain.setText("/ " + taskInfo.getMax());
            itemTasksBinding.progressBar.setMax(taskInfo.getMax());
            itemTasksBinding.progressBar.setProgress(taskInfo.getProgress());
        }
        LinearLayout layoutIndicator = itemTasksBinding.layoutIndicator;
        Intrinsics.checkNotNullExpressionValue(layoutIndicator, "layoutIndicator");
        layoutIndicator.setVisibility(indicator != null ? 0 : 8);
        if (indicator != null) {
            MaterialTextView tvIndicatorLabel = itemTasksBinding.tvIndicatorLabel;
            Intrinsics.checkNotNullExpressionValue(tvIndicatorLabel, "tvIndicatorLabel");
            MaterialTextView materialTextView = tvIndicatorLabel;
            String label = indicator.getLabel();
            materialTextView.setVisibility(!(label == null || StringsKt.isBlank(label)) ? 0 : 8);
            itemTasksBinding.tvIndicatorLabel.setText(indicator.getLabel());
            LinearLayout layoutIndicatorSteps = itemTasksBinding.layoutIndicatorSteps;
            Intrinsics.checkNotNullExpressionValue(layoutIndicatorSteps, "layoutIndicatorSteps");
            layoutIndicatorSteps.setVisibility(8);
            CustomCardView viewIndicatorDot = itemTasksBinding.viewIndicatorDot;
            Intrinsics.checkNotNullExpressionValue(viewIndicatorDot, "viewIndicatorDot");
            viewIndicatorDot.setVisibility(8);
            AppCompatImageView ivIndicatorClock = itemTasksBinding.ivIndicatorClock;
            Intrinsics.checkNotNullExpressionValue(ivIndicatorClock, "ivIndicatorClock");
            ivIndicatorClock.setVisibility(8);
            CustomCardView cardIndicatorPlace = itemTasksBinding.cardIndicatorPlace;
            Intrinsics.checkNotNullExpressionValue(cardIndicatorPlace, "cardIndicatorPlace");
            cardIndicatorPlace.setVisibility(8);
            MaterialTextView tvIndicatorSubValue = itemTasksBinding.tvIndicatorSubValue;
            Intrinsics.checkNotNullExpressionValue(tvIndicatorSubValue, "tvIndicatorSubValue");
            tvIndicatorSubValue.setVisibility(8);
            itemTasksBinding.tvIndicatorValue.setText((CharSequence) null);
            itemTasksBinding.tvIndicatorSubValue.setText((CharSequence) null);
            itemTasksBinding.tvIndicatorPlace.setText((CharSequence) null);
            itemTasksBinding.layoutIndicatorSteps.removeAllViews();
            Integer color = indicator.getColor();
            boolean z3 = color != null && color.intValue() == 2;
            int color2 = color(indicatorColorRes(indicator.getColor()));
            itemTasksBinding.tvIndicatorValue.setTextColor(color2);
            itemTasksBinding.viewIndicatorDot.setBackground(color2);
            int type = indicator.getType();
            if (type == 2) {
                Integer step = indicator.getStep();
                int intValue = step != null ? step.intValue() : 0;
                Integer steps = indicator.getSteps();
                int intValue2 = steps != null ? steps.intValue() : 0;
                bindSteps(intValue, intValue2, color2);
                itemTasksBinding.tvIndicatorValue.setTextColor(color(R.color.white));
                MaterialTextView materialTextView2 = itemTasksBinding.tvIndicatorValue;
                String text = indicator.getText();
                materialTextView2.setText(text != null ? text : stepText(intValue, intValue2, color2));
            } else if (type == 3) {
                AppCompatImageView ivIndicatorClock2 = itemTasksBinding.ivIndicatorClock;
                Intrinsics.checkNotNullExpressionValue(ivIndicatorClock2, "ivIndicatorClock");
                ivIndicatorClock2.setVisibility(z3 ? 0 : 8);
                CustomCardView viewIndicatorDot2 = itemTasksBinding.viewIndicatorDot;
                Intrinsics.checkNotNullExpressionValue(viewIndicatorDot2, "viewIndicatorDot");
                viewIndicatorDot2.setVisibility(z3 ? 8 : 0);
                if (z3) {
                    itemTasksBinding.tvIndicatorValue.setTextColor(color(R.color.white));
                }
                startTimer(indicator, j);
            } else if (type == 4) {
                Integer place = indicator.getPlace();
                CustomCardView cardIndicatorPlace2 = itemTasksBinding.cardIndicatorPlace;
                Intrinsics.checkNotNullExpressionValue(cardIndicatorPlace2, "cardIndicatorPlace");
                cardIndicatorPlace2.setVisibility(place != null ? 0 : 8);
                itemTasksBinding.tvIndicatorPlace.setText(place != null ? String.valueOf(place.intValue()) : null);
                itemTasksBinding.tvIndicatorValue.setTextColor(color(R.color.white));
                MaterialTextView materialTextView3 = itemTasksBinding.tvIndicatorValue;
                String text2 = indicator.getText();
                if (text2 != null) {
                    string = text2;
                } else {
                    string = place != null ? this.context.getString(R.string.employment_task_place, Integer.valueOf(place.intValue())) : null;
                }
                materialTextView3.setText(string);
                MaterialTextView tvIndicatorSubValue2 = itemTasksBinding.tvIndicatorSubValue;
                Intrinsics.checkNotNullExpressionValue(tvIndicatorSubValue2, "tvIndicatorSubValue");
                tvIndicatorSubValue2.setVisibility(indicator.getPoints() != null ? 0 : 8);
                MaterialTextView materialTextView4 = itemTasksBinding.tvIndicatorSubValue;
                Integer points = indicator.getPoints();
                materialTextView4.setText(points != null ? this.context.getString(R.string.employment_task_points, Integer.valueOf(points.intValue())) : null);
            } else {
                CustomCardView viewIndicatorDot3 = itemTasksBinding.viewIndicatorDot;
                Intrinsics.checkNotNullExpressionValue(viewIndicatorDot3, "viewIndicatorDot");
                viewIndicatorDot3.setVisibility(0);
                itemTasksBinding.tvIndicatorValue.setText(indicator.getText());
            }
        }
    }

    private final CharSequence stepText(int i, int i2, int i3) {
        String string = this.context.getString(R.string.employment_task_step, Integer.valueOf(i), Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String valueOf = String.valueOf(i);
        String str = string;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, valueOf, 0, false, 6, (Object) null);
        if (indexOf$default < 0) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i3), indexOf$default, valueOf.length() + indexOf$default, 33);
        return spannableString;
    }

    private final void bindSteps(int i, int i2, int i3) {
        int color;
        ItemTasksBinding itemTasksBinding = this.binding;
        itemTasksBinding.layoutIndicatorSteps.removeAllViews();
        if (i2 > 0) {
            LinearLayout layoutIndicatorSteps = itemTasksBinding.layoutIndicatorSteps;
            Intrinsics.checkNotNullExpressionValue(layoutIndicatorSteps, "layoutIndicatorSteps");
            layoutIndicatorSteps.setVisibility(0);
            LayoutInflater from = LayoutInflater.from(this.context);
            int i4 = 0;
            while (i4 < i2) {
                View inflate = from.inflate(R.layout.item_task_indicator_segment, (ViewGroup) itemTasksBinding.layoutIndicatorSteps, false);
                Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type ru.mrlargha.commonui.utils.ui.CustomCardView");
                CustomCardView customCardView = (CustomCardView) inflate;
                int i5 = i - 1;
                if (i4 < i5) {
                    color = color(R.color.employment_task_green);
                } else {
                    color = i4 == i5 ? i3 : color(R.color.employment_task_white_12);
                }
                customCardView.setBackground(color);
                itemTasksBinding.layoutIndicatorSteps.addView(customCardView);
                i4++;
            }
        }
    }

    private final void startTimer(TaskIndicator taskIndicator, final long j) {
        String str;
        String text = taskIndicator.getText();
        String str2 = null;
        final String str3 = (text == null || StringsKt.isBlank(text)) ? null : text;
        final Long seconds = taskIndicator.getSeconds();
        if (seconds == null || seconds.longValue() <= 0) {
            MaterialTextView materialTextView = this.binding.tvIndicatorValue;
            if (str3 != null) {
                str = str3;
            } else {
                if (seconds != null) {
                    seconds.longValue();
                    str2 = formatTimer(0L);
                }
                str = str2;
            }
            materialTextView.setText(str);
            return;
        }
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Runnable runnable2;
                ItemTasksBinding itemTasksBinding;
                String formatTimer;
                ItemTasksBinding itemTasksBinding2;
                runnable2 = TaskViewHolder.this.timerRunnable;
                if (runnable2 != this) {
                    return;
                }
                long coerceAtLeast = RangesKt.coerceAtLeast(seconds.longValue() - ((SystemClock.elapsedRealtime() - j) / 1000), 0L);
                itemTasksBinding = TaskViewHolder.this.binding;
                MaterialTextView materialTextView2 = itemTasksBinding.tvIndicatorValue;
                int i = (coerceAtLeast > 0L ? 1 : (coerceAtLeast == 0L ? 0 : -1));
                if (i != 0 || (formatTimer = str3) == null) {
                    formatTimer = TaskViewHolder.this.formatTimer(coerceAtLeast);
                }
                materialTextView2.setText(formatTimer);
                if (i > 0) {
                    itemTasksBinding2 = TaskViewHolder.this.binding;
                    itemTasksBinding2.getRoot().postDelayed(this, 1000L);
                }
            }
        };
        this.timerRunnable = runnable;
        runnable.run();
    }

    private final void stopTimer() {
        Runnable runnable = this.timerRunnable;
        if (runnable != null) {
            this.binding.getRoot().removeCallbacks(runnable);
        }
        this.timerRunnable = null;
    }

    public final String formatTimer(long j) {
        long j2 = j / Winter2025BattlePassScreen.SECONDS_IN_DAY;
        long j3 = (j % Winter2025BattlePassScreen.SECONDS_IN_DAY) / 3600;
        long j4 = (j % 3600) / 60;
        long j5 = j % 60;
        if (j2 > 0) {
            String string = this.context.getString(R.string.employment_task_timer_days, Integer.valueOf((int) j2), Integer.valueOf((int) j3));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } else if (j3 > 0) {
            String format = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5)}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        } else {
            String format2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            return format2;
        }
    }

    private final int indicatorColorRes(Integer num) {
        return (num != null && num.intValue() == 1) ? R.color.employment_task_yellow : (num != null && num.intValue() == 2) ? R.color.employment_task_white_50 : R.color.employment_task_green;
    }

    private final int color(int i) {
        return this.context.getColor(i);
    }
}
