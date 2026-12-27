package com.arizonagames.feature.arizona.bank.pages;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.bank.BankLotteryDailyTaskInfo;
import com.arizonagames.feature.arizona.bank.BankLotteryDailyTasksInfo;
import com.arizonagames.feature.arizona.bank.BankLotteryTaskInfo;
import com.arizonagames.feature.arizona.bank.R;
import com.arizonagames.feature.arizona.bank.pages.BankLotteryTaskRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u001e\u0010\u001b\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\rJ\b\u0010\u001f\u001a\u00020\u0006H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTasksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onTaskClick", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "regularTasks", "", "Lcom/arizonagames/feature/arizona/bank/BankLotteryTaskInfo;", "dailyTasks", "Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTasksInfo;", "rows", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow;", "actionsEnabled", "", "getItemViewType", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "submitList", "tasks", "submitDailyTasks", "info", "rebuildRows", "Companion", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class BankLotteryTasksAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int VIEW_TYPE_DAILY = 2;
    @Deprecated
    public static final int VIEW_TYPE_DAILY_HEADER = 1;
    @Deprecated
    public static final int VIEW_TYPE_REGULAR = 0;
    private boolean actionsEnabled;
    private BankLotteryDailyTasksInfo dailyTasks;
    private final Function1<Integer, Unit> onTaskClick;
    private List<BankLotteryTaskInfo> regularTasks;
    private List<? extends BankLotteryTaskRow> rows;

    public BankLotteryTasksAdapter(Function1<? super Integer, Unit> onTaskClick) {
        Intrinsics.checkNotNullParameter(onTaskClick, "onTaskClick");
        this.onTaskClick = onTaskClick;
        this.regularTasks = CollectionsKt.emptyList();
        this.rows = CollectionsKt.emptyList();
    }

    @Override
    public int getItemViewType(int i) {
        BankLotteryTaskRow bankLotteryTaskRow = this.rows.get(i);
        if (bankLotteryTaskRow instanceof BankLotteryTaskRow.Regular) {
            return 0;
        }
        if (bankLotteryTaskRow instanceof BankLotteryTaskRow.DailyHeader) {
            return 1;
        }
        if (bankLotteryTaskRow instanceof BankLotteryTaskRow.Daily) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (i == 1) {
            View inflate = from.inflate(R.layout.bank_lottery_daily_header_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new BankLotteryDailyHeaderViewHolder(inflate);
        } else if (i == 2) {
            View inflate2 = from.inflate(R.layout.bank_lottery_daily_task_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new BankLotteryDailyTaskViewHolder(inflate2);
        } else {
            View inflate3 = from.inflate(R.layout.bank_lottery_task_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new BankLotteryTaskViewHolder(inflate3);
        }
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BankLotteryTaskRow bankLotteryTaskRow = this.rows.get(i);
        if (bankLotteryTaskRow instanceof BankLotteryTaskRow.Regular) {
            ((BankLotteryTaskViewHolder) holder).bind(((BankLotteryTaskRow.Regular) bankLotteryTaskRow).getTask(), this.actionsEnabled, this.onTaskClick);
        } else if (bankLotteryTaskRow instanceof BankLotteryTaskRow.DailyHeader) {
            ((BankLotteryDailyHeaderViewHolder) holder).bind((BankLotteryTaskRow.DailyHeader) bankLotteryTaskRow);
        } else if (!(bankLotteryTaskRow instanceof BankLotteryTaskRow.Daily)) {
            throw new NoWhenBranchMatchedException();
        } else {
            ((BankLotteryDailyTaskViewHolder) holder).bind(((BankLotteryTaskRow.Daily) bankLotteryTaskRow).getTask());
        }
    }

    @Override
    public int getItemCount() {
        return this.rows.size();
    }

    public static void submitList$default(BankLotteryTasksAdapter bankLotteryTasksAdapter, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        bankLotteryTasksAdapter.submitList(list, z);
    }

    public final void submitList(List<BankLotteryTaskInfo> tasks, boolean z) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (Intrinsics.areEqual(this.regularTasks, tasks) && this.actionsEnabled == z) {
            return;
        }
        this.regularTasks = tasks;
        this.actionsEnabled = z;
        rebuildRows();
    }

    public final void submitDailyTasks(BankLotteryDailyTasksInfo bankLotteryDailyTasksInfo) {
        if (bankLotteryDailyTasksInfo == null || bankLotteryDailyTasksInfo.getTasks().isEmpty()) {
            bankLotteryDailyTasksInfo = null;
        }
        if (Intrinsics.areEqual(this.dailyTasks, bankLotteryDailyTasksInfo)) {
            return;
        }
        this.dailyTasks = bankLotteryDailyTasksInfo;
        rebuildRows();
    }

    private final void rebuildRows() {
        List createListBuilder = CollectionsKt.createListBuilder();
        for (BankLotteryTaskInfo bankLotteryTaskInfo : this.regularTasks) {
            createListBuilder.add(new BankLotteryTaskRow.Regular(bankLotteryTaskInfo));
        }
        BankLotteryDailyTasksInfo bankLotteryDailyTasksInfo = this.dailyTasks;
        if (bankLotteryDailyTasksInfo != null) {
            createListBuilder.add(new BankLotteryTaskRow.DailyHeader(bankLotteryDailyTasksInfo.getTicketsToday(), bankLotteryDailyTasksInfo.getTicketsMax()));
            for (BankLotteryDailyTaskInfo bankLotteryDailyTaskInfo : bankLotteryDailyTasksInfo.getTasks()) {
                createListBuilder.add(new BankLotteryTaskRow.Daily(bankLotteryDailyTaskInfo));
            }
        }
        this.rows = CollectionsKt.build(createListBuilder);
        notifyDataSetChanged();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTasksAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE_REGULAR", "", "VIEW_TYPE_DAILY_HEADER", "VIEW_TYPE_DAILY", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
