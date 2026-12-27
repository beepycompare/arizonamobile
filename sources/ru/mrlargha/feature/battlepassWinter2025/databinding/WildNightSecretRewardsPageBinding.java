package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightSecretRewardsPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ImageView wildNightSecretBack;
    public final FrameLayout wildNightSecretCanvas;
    public final WildNightSecretRewardSlotBinding wildNightSecretGold;
    public final WildNightSecretRewardSlotBinding wildNightSecretLegend;
    public final FrameLayout wildNightSecretRewardsRoot;
    public final WildNightSecretRewardSlotBinding wildNightSecretSilver;

    private WildNightSecretRewardsPageBinding(FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, WildNightSecretRewardSlotBinding wildNightSecretRewardSlotBinding, WildNightSecretRewardSlotBinding wildNightSecretRewardSlotBinding2, FrameLayout frameLayout3, WildNightSecretRewardSlotBinding wildNightSecretRewardSlotBinding3) {
        this.rootView = frameLayout;
        this.wildNightSecretBack = imageView;
        this.wildNightSecretCanvas = frameLayout2;
        this.wildNightSecretGold = wildNightSecretRewardSlotBinding;
        this.wildNightSecretLegend = wildNightSecretRewardSlotBinding2;
        this.wildNightSecretRewardsRoot = frameLayout3;
        this.wildNightSecretSilver = wildNightSecretRewardSlotBinding3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightSecretRewardsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightSecretRewardsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_secret_rewards_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightSecretRewardsPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.wild_night_secret_back;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.wild_night_secret_canvas;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_secret_gold))) != null) {
                WildNightSecretRewardSlotBinding bind = WildNightSecretRewardSlotBinding.bind(findChildViewById);
                i = R.id.wild_night_secret_legend;
                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById2 != null) {
                    WildNightSecretRewardSlotBinding bind2 = WildNightSecretRewardSlotBinding.bind(findChildViewById2);
                    FrameLayout frameLayout2 = (FrameLayout) view;
                    i = R.id.wild_night_secret_silver;
                    View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById3 != null) {
                        return new WildNightSecretRewardsPageBinding(frameLayout2, imageView, frameLayout, bind, bind2, frameLayout2, WildNightSecretRewardSlotBinding.bind(findChildViewById3));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
