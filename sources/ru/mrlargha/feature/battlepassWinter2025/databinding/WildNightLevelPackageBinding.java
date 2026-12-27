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
public final class WildNightLevelPackageBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView wildNightLevelPackageBasePrice;
    public final CustomCardView wildNightLevelPackageBuy;
    public final TextView wildNightLevelPackageBuyText;
    public final TextView wildNightLevelPackageCount;
    public final TextView wildNightLevelPackageDescription;
    public final TextView wildNightLevelPackageDiscount;
    public final ImageView wildNightLevelPackageIcon;
    public final TextView wildNightLevelPackagePrice;
    public final CustomCardView wildNightLevelPackageRoot;

    private WildNightLevelPackageBinding(CustomCardView customCardView, TextView textView, CustomCardView customCardView2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ImageView imageView, TextView textView6, CustomCardView customCardView3) {
        this.rootView = customCardView;
        this.wildNightLevelPackageBasePrice = textView;
        this.wildNightLevelPackageBuy = customCardView2;
        this.wildNightLevelPackageBuyText = textView2;
        this.wildNightLevelPackageCount = textView3;
        this.wildNightLevelPackageDescription = textView4;
        this.wildNightLevelPackageDiscount = textView5;
        this.wildNightLevelPackageIcon = imageView;
        this.wildNightLevelPackagePrice = textView6;
        this.wildNightLevelPackageRoot = customCardView3;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightLevelPackageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightLevelPackageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_level_package, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightLevelPackageBinding bind(View view) {
        int i = R.id.wild_night_level_package_base_price;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.wild_night_level_package_buy;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.wild_night_level_package_buy_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.wild_night_level_package_count;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.wild_night_level_package_description;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.wild_night_level_package_discount;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.wild_night_level_package_icon;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.wild_night_level_package_price;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView6 != null) {
                                        CustomCardView customCardView2 = (CustomCardView) view;
                                        return new WildNightLevelPackageBinding(customCardView2, textView, customCardView, textView2, textView3, textView4, textView5, imageView, textView6, customCardView2);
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
