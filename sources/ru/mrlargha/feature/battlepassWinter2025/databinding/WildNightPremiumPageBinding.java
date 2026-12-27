package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ImageView wildNightPremiumBackground;
    public final TextView wildNightPremiumHeader;
    public final WildNightPremiumPlusOfferBinding wildNightPremiumOfferPlus;
    public final WildNightPremiumOfferBinding wildNightPremiumOfferStandard;
    public final FrameLayout wildNightPremiumPageRoot;
    public final CustomCardView wildNightPremiumWarning;
    public final TextView wildNightPremiumWarningText;

    private WildNightPremiumPageBinding(FrameLayout frameLayout, ImageView imageView, TextView textView, WildNightPremiumPlusOfferBinding wildNightPremiumPlusOfferBinding, WildNightPremiumOfferBinding wildNightPremiumOfferBinding, FrameLayout frameLayout2, CustomCardView customCardView, TextView textView2) {
        this.rootView = frameLayout;
        this.wildNightPremiumBackground = imageView;
        this.wildNightPremiumHeader = textView;
        this.wildNightPremiumOfferPlus = wildNightPremiumPlusOfferBinding;
        this.wildNightPremiumOfferStandard = wildNightPremiumOfferBinding;
        this.wildNightPremiumPageRoot = frameLayout2;
        this.wildNightPremiumWarning = customCardView;
        this.wildNightPremiumWarningText = textView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.wild_night_premium_background;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.wild_night_premium_header;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_premium_offer_plus))) != null) {
                WildNightPremiumPlusOfferBinding bind = WildNightPremiumPlusOfferBinding.bind(findChildViewById);
                i = R.id.wild_night_premium_offer_standard;
                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById2 != null) {
                    WildNightPremiumOfferBinding bind2 = WildNightPremiumOfferBinding.bind(findChildViewById2);
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = R.id.wild_night_premium_warning;
                    CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView != null) {
                        i = R.id.wild_night_premium_warning_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new WildNightPremiumPageBinding(frameLayout, imageView, textView, bind, bind2, frameLayout, customCardView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
