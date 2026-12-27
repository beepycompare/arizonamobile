package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
public final class NewYearGiftsOpenPageBinding implements ViewBinding {
    public final NewYearGiftsRedButtonBinding btnAction;
    public final ImageView ivGift;
    public final LinearLayout prizesContainer;
    private final LinearLayout rootView;
    public final TextView tvHint;
    public final TextView tvSubtitle;
    public final TextView tvTitle;

    private NewYearGiftsOpenPageBinding(LinearLayout linearLayout, NewYearGiftsRedButtonBinding newYearGiftsRedButtonBinding, ImageView imageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.btnAction = newYearGiftsRedButtonBinding;
        this.ivGift = imageView;
        this.prizesContainer = linearLayout2;
        this.tvHint = textView;
        this.tvSubtitle = textView2;
        this.tvTitle = textView3;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsOpenPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsOpenPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_open_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsOpenPageBinding bind(View view) {
        int i = R.id.btn_action;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            NewYearGiftsRedButtonBinding bind = NewYearGiftsRedButtonBinding.bind(findChildViewById);
            i = R.id.iv_gift;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.prizes_container;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.tv_hint;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.tv_subtitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new NewYearGiftsOpenPageBinding((LinearLayout) view, bind, imageView, linearLayout, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
