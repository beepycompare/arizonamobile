package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsHeaderBinding implements ViewBinding {
    public final CustomCardView btnClose;
    public final CustomCardView btnStatistics;
    private final LinearLayout rootView;
    public final TextView tvTitle;

    private NewYearGiftsHeaderBinding(LinearLayout linearLayout, CustomCardView customCardView, CustomCardView customCardView2, TextView textView) {
        this.rootView = linearLayout;
        this.btnClose = customCardView;
        this.btnStatistics = customCardView2;
        this.tvTitle = textView;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsHeaderBinding bind(View view) {
        int i = R.id.btnClose;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.btn_statistics;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView2 != null) {
                i = R.id.tv_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new NewYearGiftsHeaderBinding((LinearLayout) view, customCardView, customCardView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
