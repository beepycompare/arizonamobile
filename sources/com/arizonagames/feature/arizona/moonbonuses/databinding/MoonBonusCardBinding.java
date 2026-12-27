package com.arizonagames.feature.arizona.moonbonuses.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.moonbonuses.MoonBonusBadgeView;
import com.arizonagames.feature.arizona.moonbonuses.MoonBonusTextView;
import com.arizonagames.feature.arizona.moonbonuses.R;
public final class MoonBonusCardBinding implements ViewBinding {
    public final MoonBonusBadgeView moonBonusBadge;
    public final ImageView moonBonusIcon;
    public final LinearLayout moonBonusState;
    public final ImageView moonBonusStateIcon;
    public final MoonBonusTextView moonBonusStateText;
    public final MoonBonusTextView moonBonusTitle;
    private final LinearLayout rootView;

    private MoonBonusCardBinding(LinearLayout linearLayout, MoonBonusBadgeView moonBonusBadgeView, ImageView imageView, LinearLayout linearLayout2, ImageView imageView2, MoonBonusTextView moonBonusTextView, MoonBonusTextView moonBonusTextView2) {
        this.rootView = linearLayout;
        this.moonBonusBadge = moonBonusBadgeView;
        this.moonBonusIcon = imageView;
        this.moonBonusState = linearLayout2;
        this.moonBonusStateIcon = imageView2;
        this.moonBonusStateText = moonBonusTextView;
        this.moonBonusTitle = moonBonusTextView2;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static MoonBonusCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MoonBonusCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.moon_bonus_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MoonBonusCardBinding bind(View view) {
        int i = R.id.moon_bonus_badge;
        MoonBonusBadgeView moonBonusBadgeView = (MoonBonusBadgeView) ViewBindings.findChildViewById(view, i);
        if (moonBonusBadgeView != null) {
            i = R.id.moon_bonus_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.moon_bonus_state;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.moon_bonus_state_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.moon_bonus_state_text;
                        MoonBonusTextView moonBonusTextView = (MoonBonusTextView) ViewBindings.findChildViewById(view, i);
                        if (moonBonusTextView != null) {
                            i = R.id.moon_bonus_title;
                            MoonBonusTextView moonBonusTextView2 = (MoonBonusTextView) ViewBindings.findChildViewById(view, i);
                            if (moonBonusTextView2 != null) {
                                return new MoonBonusCardBinding((LinearLayout) view, moonBonusBadgeView, imageView, linearLayout, imageView2, moonBonusTextView, moonBonusTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
