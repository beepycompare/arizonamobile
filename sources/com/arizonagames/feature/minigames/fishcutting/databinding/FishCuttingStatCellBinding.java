package com.arizonagames.feature.minigames.fishcutting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.fishcutting.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class FishCuttingStatCellBinding implements ViewBinding {
    public final TextView fishCuttingStatLabel;
    public final TextView fishCuttingStatValue;
    private final CustomCardView rootView;

    private FishCuttingStatCellBinding(CustomCardView customCardView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.fishCuttingStatLabel = textView;
        this.fishCuttingStatValue = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static FishCuttingStatCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FishCuttingStatCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fish_cutting_stat_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FishCuttingStatCellBinding bind(View view) {
        int i = R.id.fish_cutting_stat_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.fish_cutting_stat_value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new FishCuttingStatCellBinding((CustomCardView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
