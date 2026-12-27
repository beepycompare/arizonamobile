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
public final class WildNightLevelsPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final WildNightLevelPackageBinding wildNightLevelPackage10;
    public final WildNightLevelPackageBinding wildNightLevelPackage20;
    public final WildNightLevelPackageBinding wildNightLevelPackage30;
    public final WildNightLevelPackageBinding wildNightLevelPackage90;
    public final TextView wildNightLevelsCooldown;
    public final ImageView wildNightLevelsLogo;
    public final FrameLayout wildNightLevelsPageRoot;
    public final CustomCardView wildNightLevelsPremiumAction;
    public final TextView wildNightLevelsPremiumActionText;
    public final TextView wildNightLevelsTitle;

    private WildNightLevelsPageBinding(FrameLayout frameLayout, WildNightLevelPackageBinding wildNightLevelPackageBinding, WildNightLevelPackageBinding wildNightLevelPackageBinding2, WildNightLevelPackageBinding wildNightLevelPackageBinding3, WildNightLevelPackageBinding wildNightLevelPackageBinding4, TextView textView, ImageView imageView, FrameLayout frameLayout2, CustomCardView customCardView, TextView textView2, TextView textView3) {
        this.rootView = frameLayout;
        this.wildNightLevelPackage10 = wildNightLevelPackageBinding;
        this.wildNightLevelPackage20 = wildNightLevelPackageBinding2;
        this.wildNightLevelPackage30 = wildNightLevelPackageBinding3;
        this.wildNightLevelPackage90 = wildNightLevelPackageBinding4;
        this.wildNightLevelsCooldown = textView;
        this.wildNightLevelsLogo = imageView;
        this.wildNightLevelsPageRoot = frameLayout2;
        this.wildNightLevelsPremiumAction = customCardView;
        this.wildNightLevelsPremiumActionText = textView2;
        this.wildNightLevelsTitle = textView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightLevelsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightLevelsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_levels_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightLevelsPageBinding bind(View view) {
        int i = R.id.wild_night_level_package_10;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            WildNightLevelPackageBinding bind = WildNightLevelPackageBinding.bind(findChildViewById);
            i = R.id.wild_night_level_package_20;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                WildNightLevelPackageBinding bind2 = WildNightLevelPackageBinding.bind(findChildViewById2);
                i = R.id.wild_night_level_package_30;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    WildNightLevelPackageBinding bind3 = WildNightLevelPackageBinding.bind(findChildViewById3);
                    i = R.id.wild_night_level_package_90;
                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById4 != null) {
                        WildNightLevelPackageBinding bind4 = WildNightLevelPackageBinding.bind(findChildViewById4);
                        i = R.id.wild_night_levels_cooldown;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.wild_night_levels_logo;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                i = R.id.wild_night_levels_premium_action;
                                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView != null) {
                                    i = R.id.wild_night_levels_premium_action_text;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.wild_night_levels_title;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            return new WildNightLevelsPageBinding(frameLayout, bind, bind2, bind3, bind4, textView, imageView, frameLayout, customCardView, textView2, textView3);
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
