package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailTimerTileBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView tvUnit;
    public final TextView tvValue;

    private NewYearMailTimerTileBinding(CustomCardView customCardView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.tvUnit = textView;
        this.tvValue = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearMailTimerTileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailTimerTileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_timer_tile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailTimerTileBinding bind(View view) {
        int i = R.id.tv_unit;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.tv_value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new NewYearMailTimerTileBinding((CustomCardView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
