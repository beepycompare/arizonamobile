package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumOfferHeaderBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView wildNightPremiumOfferDiscount;
    public final CustomCardView wildNightPremiumOfferDiscountChip;
    public final TextView wildNightPremiumOfferTitle;

    private WildNightPremiumOfferHeaderBinding(LinearLayout linearLayout, TextView textView, CustomCardView customCardView, TextView textView2) {
        this.rootView = linearLayout;
        this.wildNightPremiumOfferDiscount = textView;
        this.wildNightPremiumOfferDiscountChip = customCardView;
        this.wildNightPremiumOfferTitle = textView2;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumOfferHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumOfferHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_offer_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumOfferHeaderBinding bind(View view) {
        int i = R.id.wild_night_premium_offer_discount;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.wild_night_premium_offer_discount_chip;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.wild_night_premium_offer_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new WildNightPremiumOfferHeaderBinding((LinearLayout) view, textView, customCardView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
