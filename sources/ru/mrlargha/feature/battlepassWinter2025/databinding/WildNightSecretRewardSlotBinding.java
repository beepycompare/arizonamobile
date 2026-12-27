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
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightSecretRewardSlotBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView wildNightSecretAction;
    public final TextView wildNightSecretActionText;
    public final ImageView wildNightSecretChest;
    public final CustomCardView wildNightSecretInfo;
    public final TextView wildNightSecretInfoText;
    public final ArizonaGradientTextView wildNightSecretName;

    private WildNightSecretRewardSlotBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, ImageView imageView, CustomCardView customCardView2, TextView textView2, ArizonaGradientTextView arizonaGradientTextView) {
        this.rootView = frameLayout;
        this.wildNightSecretAction = customCardView;
        this.wildNightSecretActionText = textView;
        this.wildNightSecretChest = imageView;
        this.wildNightSecretInfo = customCardView2;
        this.wildNightSecretInfoText = textView2;
        this.wildNightSecretName = arizonaGradientTextView;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightSecretRewardSlotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightSecretRewardSlotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_secret_reward_slot, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightSecretRewardSlotBinding bind(View view) {
        int i = R.id.wild_night_secret_action;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.wild_night_secret_action_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wild_night_secret_chest;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.wild_night_secret_info;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView2 != null) {
                        i = R.id.wild_night_secret_info_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.wild_night_secret_name;
                            ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(view, i);
                            if (arizonaGradientTextView != null) {
                                return new WildNightSecretRewardSlotBinding((FrameLayout) view, customCardView, textView, imageView, customCardView2, textView2, arizonaGradientTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
