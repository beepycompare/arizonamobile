package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
public final class NewYearGiftsMoneyRowBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tvAz;
    public final TextView tvDollars;
    public final TextView tvNg;

    private NewYearGiftsMoneyRowBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.tvAz = textView;
        this.tvDollars = textView2;
        this.tvNg = textView3;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsMoneyRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsMoneyRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_money_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsMoneyRowBinding bind(View view) {
        int i = R.id.tv_az;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.tv_dollars;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.tv_ng;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    return new NewYearGiftsMoneyRowBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
