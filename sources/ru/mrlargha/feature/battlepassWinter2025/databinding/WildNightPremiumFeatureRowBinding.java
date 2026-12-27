package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumFeatureRowBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final ImageView wildNightPremiumFeatureCheck;
    public final TextView wildNightPremiumFeatureText;

    private WildNightPremiumFeatureRowBinding(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.wildNightPremiumFeatureCheck = imageView;
        this.wildNightPremiumFeatureText = textView;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumFeatureRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumFeatureRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_feature_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumFeatureRowBinding bind(View view) {
        int i = R.id.wild_night_premium_feature_check;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.wild_night_premium_feature_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new WildNightPremiumFeatureRowBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
