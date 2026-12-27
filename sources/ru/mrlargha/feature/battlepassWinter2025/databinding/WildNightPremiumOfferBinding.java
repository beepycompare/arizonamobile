package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumOfferBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final LinearLayout wildNightPremiumOfferFeatures;
    public final LinearLayout wildNightPremiumOfferPrizes;
    public final CustomCardView wildNightPremiumOfferRoot;

    private WildNightPremiumOfferBinding(CustomCardView customCardView, LinearLayout linearLayout, LinearLayout linearLayout2, CustomCardView customCardView2) {
        this.rootView = customCardView;
        this.wildNightPremiumOfferFeatures = linearLayout;
        this.wildNightPremiumOfferPrizes = linearLayout2;
        this.wildNightPremiumOfferRoot = customCardView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumOfferBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_offer, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumOfferBinding bind(View view) {
        int i = R.id.wild_night_premium_offer_features;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.wild_night_premium_offer_prizes;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                CustomCardView customCardView = (CustomCardView) view;
                return new WildNightPremiumOfferBinding(customCardView, linearLayout, linearLayout2, customCardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
