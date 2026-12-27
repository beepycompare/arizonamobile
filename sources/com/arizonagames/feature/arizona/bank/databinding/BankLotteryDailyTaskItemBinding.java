package com.arizonagames.feature.arizona.bank.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.bank.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class BankLotteryDailyTaskItemBinding implements ViewBinding {
    public final CustomCardView bankLotteryDailyTaskCard;
    public final ImageView bankLotteryDailyTaskDoneIcon;
    public final TextView bankLotteryDailyTaskProgress;
    public final TextView bankLotteryDailyTaskTitle;
    private final CustomCardView rootView;

    private BankLotteryDailyTaskItemBinding(CustomCardView customCardView, CustomCardView customCardView2, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.bankLotteryDailyTaskCard = customCardView2;
        this.bankLotteryDailyTaskDoneIcon = imageView;
        this.bankLotteryDailyTaskProgress = textView;
        this.bankLotteryDailyTaskTitle = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static BankLotteryDailyTaskItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BankLotteryDailyTaskItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.bank_lottery_daily_task_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BankLotteryDailyTaskItemBinding bind(View view) {
        CustomCardView customCardView = (CustomCardView) view;
        int i = R.id.bank_lottery_daily_task_done_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.bank_lottery_daily_task_progress;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.bank_lottery_daily_task_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new BankLotteryDailyTaskItemBinding(customCardView, customCardView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
