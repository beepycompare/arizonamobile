package ru.mrlargha.feature.rewards_screen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.R;
public final class RewardsLayoutItemBinding implements ViewBinding {
    public final ConstraintLayout rewardsLayout;
    private final ConstraintLayout rootView;
    public final CustomCardView shortPrize;
    public final TextView shortPrizeDescription;
    public final ImageView shortPrizeIc;
    public final CustomCardView shortPrizeIcContainer;
    public final LinearLayout shortPrizeTimeContainer;
    public final TextView shortPrizeTimeDescription;
    public final TextView shortPrizeTitle;

    private RewardsLayoutItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CustomCardView customCardView, TextView textView, ImageView imageView, CustomCardView customCardView2, LinearLayout linearLayout, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.rewardsLayout = constraintLayout2;
        this.shortPrize = customCardView;
        this.shortPrizeDescription = textView;
        this.shortPrizeIc = imageView;
        this.shortPrizeIcContainer = customCardView2;
        this.shortPrizeTimeContainer = linearLayout;
        this.shortPrizeTimeDescription = textView2;
        this.shortPrizeTitle = textView3;
    }

    @Override
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static RewardsLayoutItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RewardsLayoutItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.rewards_layout_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RewardsLayoutItemBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.short_prize;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.short_prize_description;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.short_prize_ic;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.short_prize_ic_container;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView2 != null) {
                        i = R.id.short_prize_time_container;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.short_prize_time_description;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.short_prize_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new RewardsLayoutItemBinding(constraintLayout, constraintLayout, customCardView, textView, imageView, customCardView2, linearLayout, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
