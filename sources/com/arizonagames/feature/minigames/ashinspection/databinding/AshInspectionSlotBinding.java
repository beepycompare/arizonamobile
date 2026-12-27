package com.arizonagames.feature.minigames.ashinspection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.ashinspection.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class AshInspectionSlotBinding implements ViewBinding {
    public final ImageView ashSlotIcon;
    private final CustomCardView rootView;

    private AshInspectionSlotBinding(CustomCardView customCardView, ImageView imageView) {
        this.rootView = customCardView;
        this.ashSlotIcon = imageView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static AshInspectionSlotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AshInspectionSlotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ash_inspection_slot, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AshInspectionSlotBinding bind(View view) {
        int i = R.id.ash_slot_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            return new AshInspectionSlotBinding((CustomCardView) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
