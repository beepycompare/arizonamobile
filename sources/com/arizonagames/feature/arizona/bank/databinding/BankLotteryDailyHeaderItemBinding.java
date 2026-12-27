package com.arizonagames.feature.arizona.bank.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.arizonagames.feature.arizona.bank.R;
public final class BankLotteryDailyHeaderItemBinding implements ViewBinding {
    public final TextView bankLotteryDailyHeader;
    private final TextView rootView;

    private BankLotteryDailyHeaderItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.bankLotteryDailyHeader = textView2;
    }

    @Override
    public TextView getRoot() {
        return this.rootView;
    }

    public static BankLotteryDailyHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BankLotteryDailyHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.bank_lottery_daily_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BankLotteryDailyHeaderItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new BankLotteryDailyHeaderItemBinding(textView, textView);
    }
}
