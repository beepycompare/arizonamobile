package com.arizonagames.feature.arizona.bank.pages;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.GapComposerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.bank.BankLotteryDailyTaskInfo;
import com.arizonagames.feature.arizona.bank.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryDailyTaskViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "card", "Lru/mrlargha/commonui/utils/ui/CustomCardView;", "title", "Landroid/widget/TextView;", "progress", "doneIcon", "Landroid/widget/ImageView;", "bind", "", "task", "Lcom/arizonagames/feature/arizona/bank/BankLotteryDailyTaskInfo;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class BankLotteryDailyTaskViewHolder extends RecyclerView.ViewHolder {
    private final CustomCardView card;
    private final ImageView doneIcon;
    private final TextView progress;
    private final TextView title;

    public BankLotteryDailyTaskViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.bank_lottery_daily_task_card);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        CustomCardView customCardView = (CustomCardView) findViewById;
        this.card = customCardView;
        View findViewById2 = itemView.findViewById(R.id.bank_lottery_daily_task_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.title = (TextView) findViewById2;
        View findViewById3 = itemView.findViewById(R.id.bank_lottery_daily_task_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.progress = (TextView) findViewById3;
        View findViewById4 = itemView.findViewById(R.id.bank_lottery_daily_task_done_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.doneIcon = (ImageView) findViewById4;
        CustomCardView.setBackground$default(customCardView, Color.argb(179, 143, 0, 255), Color.argb(115, 156, (int) GapComposerKt.nodeKey, 255), 45, null, 8, null);
    }

    public final void bind(BankLotteryDailyTaskInfo task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.title.setText(task.getTitle());
        boolean completed = task.getCompleted();
        ImageView imageView = this.doneIcon;
        if (completed) {
            imageView.setVisibility(0);
            this.doneIcon.setColorFilter(Color.parseColor("#B6FF00"));
            this.progress.setText(R.string.bank_lottery_task_done);
            this.progress.setTextColor(Color.parseColor("#B6FF00"));
            return;
        }
        imageView.setVisibility(8);
        this.progress.setText(this.itemView.getContext().getString(R.string.bank_lottery_daily_task_progress, Integer.valueOf(task.getProgress()), Integer.valueOf(task.getGoal())));
        this.progress.setTextColor(-1);
    }
}
