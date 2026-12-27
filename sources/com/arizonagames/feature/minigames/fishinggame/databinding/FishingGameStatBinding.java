package com.arizonagames.feature.minigames.fishinggame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.fishinggame.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class FishingGameStatBinding implements ViewBinding {
    public final TextView fishingStatLabel;
    public final TextView fishingStatValue;
    private final CustomCardView rootView;

    private FishingGameStatBinding(CustomCardView customCardView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.fishingStatLabel = textView;
        this.fishingStatValue = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static FishingGameStatBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FishingGameStatBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fishing_game_stat, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FishingGameStatBinding bind(View view) {
        int i = R.id.fishing_stat_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.fishing_stat_value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new FishingGameStatBinding((CustomCardView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
