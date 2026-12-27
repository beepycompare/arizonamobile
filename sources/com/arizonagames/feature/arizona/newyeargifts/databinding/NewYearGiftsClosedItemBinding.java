package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsClosedItemBinding implements ViewBinding {
    public final CustomCardView card;
    public final CustomCardView rarityBar;
    private final CustomCardView rootView;
    public final TextView tvQuestion;

    private NewYearGiftsClosedItemBinding(CustomCardView customCardView, CustomCardView customCardView2, CustomCardView customCardView3, TextView textView) {
        this.rootView = customCardView;
        this.card = customCardView2;
        this.rarityBar = customCardView3;
        this.tvQuestion = textView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsClosedItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsClosedItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_closed_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsClosedItemBinding bind(View view) {
        CustomCardView customCardView = (CustomCardView) view;
        int i = R.id.rarity_bar;
        CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView2 != null) {
            i = R.id.tv_question;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new NewYearGiftsClosedItemBinding(customCardView, customCardView, customCardView2, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
