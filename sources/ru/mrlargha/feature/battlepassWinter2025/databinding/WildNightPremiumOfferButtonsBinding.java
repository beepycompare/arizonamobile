package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumOfferButtonsBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final CustomCardView wildNightPremiumOfferBuy;
    public final TextView wildNightPremiumOfferBuyText;
    public final CustomCardView wildNightPremiumOfferGift;
    public final ImageView wildNightPremiumOfferOwnedIcon;

    private WildNightPremiumOfferButtonsBinding(LinearLayout linearLayout, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, ImageView imageView) {
        this.rootView = linearLayout;
        this.wildNightPremiumOfferBuy = customCardView;
        this.wildNightPremiumOfferBuyText = textView;
        this.wildNightPremiumOfferGift = customCardView2;
        this.wildNightPremiumOfferOwnedIcon = imageView;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumOfferButtonsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumOfferButtonsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_offer_buttons, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumOfferButtonsBinding bind(View view) {
        int i = R.id.wild_night_premium_offer_buy;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.wild_night_premium_offer_buy_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wild_night_premium_offer_gift;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.wild_night_premium_offer_owned_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        return new WildNightPremiumOfferButtonsBinding((LinearLayout) view, customCardView, textView, customCardView2, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
