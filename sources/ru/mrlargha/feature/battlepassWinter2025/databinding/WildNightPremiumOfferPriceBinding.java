package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumOfferPriceBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView wildNightPremiumOfferBasePrice;
    public final TextView wildNightPremiumOfferPrice;
    public final FrameLayout wildNightPremiumOfferPriceBox;

    private WildNightPremiumOfferPriceBinding(FrameLayout frameLayout, TextView textView, TextView textView2, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.wildNightPremiumOfferBasePrice = textView;
        this.wildNightPremiumOfferPrice = textView2;
        this.wildNightPremiumOfferPriceBox = frameLayout2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumOfferPriceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumOfferPriceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_offer_price, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumOfferPriceBinding bind(View view) {
        int i = R.id.wild_night_premium_offer_base_price;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.wild_night_premium_offer_price;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new WildNightPremiumOfferPriceBinding(frameLayout, textView, textView2, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
