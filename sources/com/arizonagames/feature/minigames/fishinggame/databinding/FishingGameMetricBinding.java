package com.arizonagames.feature.minigames.fishinggame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.fishinggame.R;
public final class FishingGameMetricBinding implements ViewBinding {
    public final TextView fishingMetricLabel;
    public final TextView fishingMetricValue;
    private final LinearLayout rootView;

    private FishingGameMetricBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.fishingMetricLabel = textView;
        this.fishingMetricValue = textView2;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FishingGameMetricBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FishingGameMetricBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fishing_game_metric, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FishingGameMetricBinding bind(View view) {
        int i = R.id.fishing_metric_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.fishing_metric_value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new FishingGameMetricBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
