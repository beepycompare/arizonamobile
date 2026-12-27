package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkRatingItemBinding implements ViewBinding {
    public final ImageView ratingItemCrown;
    public final View ratingItemDivider;
    public final TextView ratingItemLevels;
    public final TextView ratingItemName;
    public final LinearLayout ratingItemNameContainer;
    public final TextView ratingItemPlace;
    public final CustomCardView ratingItemPlaceBadge;
    public final FrameLayout ratingItemPrize;
    public final ImageView ratingItemPrizeIcon;
    public final FrameLayout ratingItemRoot;
    public final TextView ratingItemServer;
    private final FrameLayout rootView;

    private WinterBattlepassPinkRatingItemBinding(FrameLayout frameLayout, ImageView imageView, View view, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, CustomCardView customCardView, FrameLayout frameLayout2, ImageView imageView2, FrameLayout frameLayout3, TextView textView4) {
        this.rootView = frameLayout;
        this.ratingItemCrown = imageView;
        this.ratingItemDivider = view;
        this.ratingItemLevels = textView;
        this.ratingItemName = textView2;
        this.ratingItemNameContainer = linearLayout;
        this.ratingItemPlace = textView3;
        this.ratingItemPlaceBadge = customCardView;
        this.ratingItemPrize = frameLayout2;
        this.ratingItemPrizeIcon = imageView2;
        this.ratingItemRoot = frameLayout3;
        this.ratingItemServer = textView4;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkRatingItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkRatingItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_rating_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkRatingItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.rating_item_crown;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.rating_item_divider))) != null) {
            i = R.id.rating_item_levels;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.rating_item_name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.rating_item_name_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.rating_item_place;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.rating_item_place_badge;
                            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView != null) {
                                i = R.id.rating_item_prize;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout != null) {
                                    i = R.id.rating_item_prize_icon;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        FrameLayout frameLayout2 = (FrameLayout) view;
                                        i = R.id.rating_item_server;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            return new WinterBattlepassPinkRatingItemBinding(frameLayout2, imageView, findChildViewById, textView, textView2, linearLayout, textView3, customCardView, frameLayout, imageView2, frameLayout2, textView4);
                                        }
                                    }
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
