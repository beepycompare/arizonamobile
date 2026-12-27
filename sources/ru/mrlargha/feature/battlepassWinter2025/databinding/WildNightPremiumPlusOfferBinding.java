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
public final class WildNightPremiumPlusOfferBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final LinearLayout wildNightPremiumOfferFeatures;
    public final LinearLayout wildNightPremiumOfferPrizes;
    public final CustomCardView wildNightPremiumOfferRoot;
    public final WildNightPremiumOptionBinding wildNightPremiumOption10;
    public final WildNightPremiumOptionBinding wildNightPremiumOption20;
    public final WildNightPremiumOptionBinding wildNightPremiumOption30;
    public final WildNightPremiumOptionBinding wildNightPremiumOption90;
    public final TextView wildNightPremiumOptionLockedHint;
    public final LinearLayout wildNightPremiumOptionStrip;
    public final TextView wildNightPremiumPaidPrice;
    public final TextView wildNightPremiumPersonalDiscount;
    public final TextView wildNightPremiumRemainingLevels;
    public final TextView wildNightPremiumRepeatDiscount;

    private WildNightPremiumPlusOfferBinding(CustomCardView customCardView, LinearLayout linearLayout, LinearLayout linearLayout2, CustomCardView customCardView2, WildNightPremiumOptionBinding wildNightPremiumOptionBinding, WildNightPremiumOptionBinding wildNightPremiumOptionBinding2, WildNightPremiumOptionBinding wildNightPremiumOptionBinding3, WildNightPremiumOptionBinding wildNightPremiumOptionBinding4, TextView textView, LinearLayout linearLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = customCardView;
        this.wildNightPremiumOfferFeatures = linearLayout;
        this.wildNightPremiumOfferPrizes = linearLayout2;
        this.wildNightPremiumOfferRoot = customCardView2;
        this.wildNightPremiumOption10 = wildNightPremiumOptionBinding;
        this.wildNightPremiumOption20 = wildNightPremiumOptionBinding2;
        this.wildNightPremiumOption30 = wildNightPremiumOptionBinding3;
        this.wildNightPremiumOption90 = wildNightPremiumOptionBinding4;
        this.wildNightPremiumOptionLockedHint = textView;
        this.wildNightPremiumOptionStrip = linearLayout3;
        this.wildNightPremiumPaidPrice = textView2;
        this.wildNightPremiumPersonalDiscount = textView3;
        this.wildNightPremiumRemainingLevels = textView4;
        this.wildNightPremiumRepeatDiscount = textView5;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumPlusOfferBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumPlusOfferBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_plus_offer, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumPlusOfferBinding bind(View view) {
        int i = R.id.wild_night_premium_offer_features;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.wild_night_premium_offer_prizes;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                CustomCardView customCardView = (CustomCardView) view;
                i = R.id.wild_night_premium_option_10;
                View findChildViewById = ViewBindings.findChildViewById(view, i);
                if (findChildViewById != null) {
                    WildNightPremiumOptionBinding bind = WildNightPremiumOptionBinding.bind(findChildViewById);
                    i = R.id.wild_night_premium_option_20;
                    View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById2 != null) {
                        WildNightPremiumOptionBinding bind2 = WildNightPremiumOptionBinding.bind(findChildViewById2);
                        i = R.id.wild_night_premium_option_30;
                        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById3 != null) {
                            WildNightPremiumOptionBinding bind3 = WildNightPremiumOptionBinding.bind(findChildViewById3);
                            i = R.id.wild_night_premium_option_90;
                            View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById4 != null) {
                                WildNightPremiumOptionBinding bind4 = WildNightPremiumOptionBinding.bind(findChildViewById4);
                                i = R.id.wild_night_premium_option_locked_hint;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.wild_night_premium_option_strip;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.wild_night_premium_paid_price;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.wild_night_premium_personal_discount;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.wild_night_premium_remaining_levels;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.wild_night_premium_repeat_discount;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        return new WildNightPremiumPlusOfferBinding(customCardView, linearLayout, linearLayout2, customCardView, bind, bind2, bind3, bind4, textView, linearLayout3, textView2, textView3, textView4, textView5);
                                                    }
                                                }
                                            }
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
