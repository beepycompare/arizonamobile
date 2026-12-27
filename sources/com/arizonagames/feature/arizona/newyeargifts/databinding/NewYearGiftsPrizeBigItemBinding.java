package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsPrizeBigItemBinding implements ViewBinding {
    public final CustomCardView card;
    public final ImageView ivPrize;
    private final CustomCardView rootView;
    public final TextView tvName;
    public final TextView tvRarity;

    private NewYearGiftsPrizeBigItemBinding(CustomCardView customCardView, CustomCardView customCardView2, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.card = customCardView2;
        this.ivPrize = imageView;
        this.tvName = textView;
        this.tvRarity = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsPrizeBigItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsPrizeBigItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_prize_big_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsPrizeBigItemBinding bind(View view) {
        CustomCardView customCardView = (CustomCardView) view;
        int i = R.id.iv_prize;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.tv_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tv_rarity;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new NewYearGiftsPrizeBigItemBinding(customCardView, customCardView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
