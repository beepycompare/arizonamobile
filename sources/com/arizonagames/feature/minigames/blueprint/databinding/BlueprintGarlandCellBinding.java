package com.arizonagames.feature.minigames.blueprint.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import com.arizonagames.feature.minigames.blueprint.R;
public final class BlueprintGarlandCellBinding implements ViewBinding {
    private final FrameLayout rootView;

    private BlueprintGarlandCellBinding(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BlueprintGarlandCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BlueprintGarlandCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.blueprint_garland_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BlueprintGarlandCellBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new BlueprintGarlandCellBinding((FrameLayout) view);
    }
}
