package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightPremiumRewardTileBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final ImageView wildNightPremiumRewardImage;
    public final View wildNightPremiumRewardRarity;

    private WildNightPremiumRewardTileBinding(CustomCardView customCardView, ImageView imageView, View view) {
        this.rootView = customCardView;
        this.wildNightPremiumRewardImage = imageView;
        this.wildNightPremiumRewardRarity = view;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WildNightPremiumRewardTileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightPremiumRewardTileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_premium_reward_tile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightPremiumRewardTileBinding bind(View view) {
        View findChildViewById;
        int i = R.id.wild_night_premium_reward_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_premium_reward_rarity))) != null) {
            return new WildNightPremiumRewardTileBinding((CustomCardView) view, imageView, findChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
