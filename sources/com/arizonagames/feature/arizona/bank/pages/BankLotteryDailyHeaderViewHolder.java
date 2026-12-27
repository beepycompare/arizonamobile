package com.arizonagames.feature.arizona.bank.pages;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.bank.R;
import com.arizonagames.feature.arizona.bank.pages.BankLotteryTaskRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryDailyHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "title", "Landroid/widget/TextView;", "bind", "", "row", "Lcom/arizonagames/feature/arizona/bank/pages/BankLotteryTaskRow$DailyHeader;", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class BankLotteryDailyHeaderViewHolder extends RecyclerView.ViewHolder {
    private final TextView title;

    public BankLotteryDailyHeaderViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.bank_lottery_daily_header);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.title = (TextView) findViewById;
    }

    public final void bind(BankLotteryTaskRow.DailyHeader row) {
        Intrinsics.checkNotNullParameter(row, "row");
        this.title.setText(this.itemView.getContext().getString(R.string.bank_lottery_daily_tasks_header, Integer.valueOf(row.getTicketsToday()), Integer.valueOf(row.getTicketsMax())));
    }
}
