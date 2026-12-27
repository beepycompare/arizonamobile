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
public final class NewYearGiftsPrizeItemBinding implements ViewBinding {
    public final CustomCardView card;
    public final ImageView ivPrize;
    public final CustomCardView rarityBar;
    private final CustomCardView rootView;
    public final TextView tvCount;
    public final TextView tvName;
    public final TextView tvRarity;

    private NewYearGiftsPrizeItemBinding(CustomCardView customCardView, CustomCardView customCardView2, ImageView imageView, CustomCardView customCardView3, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = customCardView;
        this.card = customCardView2;
        this.ivPrize = imageView;
        this.rarityBar = customCardView3;
        this.tvCount = textView;
        this.tvName = textView2;
        this.tvRarity = textView3;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsPrizeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsPrizeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_prize_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsPrizeItemBinding bind(View view) {
        CustomCardView customCardView = (CustomCardView) view;
        int i = R.id.iv_prize;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.rarity_bar;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView2 != null) {
                i = R.id.tv_count;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.tv_name;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_rarity;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new NewYearGiftsPrizeItemBinding(customCardView, customCardView, imageView, customCardView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
