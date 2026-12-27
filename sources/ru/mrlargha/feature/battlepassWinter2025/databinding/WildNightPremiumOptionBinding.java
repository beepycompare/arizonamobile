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
public final class WildNightPremiumOptionBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView wildNightPremiumOptionBasePrice;
    public final TextView wildNightPremiumOptionDiscount;
    public final TextView wildNightPremiumOptionLevels;
    public final ImageView wildNightPremiumOptionLock;
    public final TextView wildNightPremiumOptionPrice;
    public final CustomCardView wildNightPremiumOptionRoot;

    private WildNightPremiumOptionBinding(CustomCardView customCardView, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, CustomCardView customCardView2) {
        this.rootView = customCardView;
        this.wildNightPremiumOptionBasePrice = textView;
        this.wildNightPremiumOptionDiscount = textView2;
        this.wildNightPremiumOptionLevels = textView3;
        this.wildNightPremiumOptionLock = imageView;
        this.wildNightPremiumOptionPrice = textView4;
        this.wildNightPremiumOptionRoot = customCardView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_option, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumOptionBinding bind(View view) {
        int i = R.id.wild_night_premium_option_base_price;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.wild_night_premium_option_discount;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.wild_night_premium_option_levels;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.wild_night_premium_option_lock;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.wild_night_premium_option_price;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            CustomCardView customCardView = (CustomCardView) view;
                            return new WildNightPremiumOptionBinding(customCardView, textView, textView2, textView3, imageView, textView4, customCardView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
