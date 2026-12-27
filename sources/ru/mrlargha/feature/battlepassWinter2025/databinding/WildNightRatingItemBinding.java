package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightRatingItemBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView wildNightRatingItemAwarded;
    public final TextView wildNightRatingItemLevels;
    public final ImageView wildNightRatingItemMedal;
    public final TextView wildNightRatingItemName;
    public final TextView wildNightRatingItemPlace;
    public final ImageView wildNightRatingItemPrize;
    public final CustomCardView wildNightRatingItemRoot;
    public final TextView wildNightRatingItemServer;

    private WildNightRatingItemBinding(CustomCardView customCardView, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, ImageView imageView2, CustomCardView customCardView2, TextView textView5) {
        this.rootView = customCardView;
        this.wildNightRatingItemAwarded = textView;
        this.wildNightRatingItemLevels = textView2;
        this.wildNightRatingItemMedal = imageView;
        this.wildNightRatingItemName = textView3;
        this.wildNightRatingItemPlace = textView4;
        this.wildNightRatingItemPrize = imageView2;
        this.wildNightRatingItemRoot = customCardView2;
        this.wildNightRatingItemServer = textView5;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightRatingItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightRatingItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_rating_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightRatingItemBinding bind(View view) {
        int i = R.id.wild_night_rating_item_awarded;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.wild_night_rating_item_levels;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.wild_night_rating_item_medal;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.wild_night_rating_item_name;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.wild_night_rating_item_place;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.wild_night_rating_item_prize;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                CustomCardView customCardView = (CustomCardView) view;
                                i = R.id.wild_night_rating_item_server;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView5 != null) {
                                    return new WildNightRatingItemBinding(customCardView, textView, textView2, imageView, textView3, textView4, imageView2, customCardView, textView5);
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
