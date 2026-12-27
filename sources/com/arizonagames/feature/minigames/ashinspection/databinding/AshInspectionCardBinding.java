package com.arizonagames.feature.minigames.ashinspection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.ashinspection.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class AshInspectionCardBinding implements ViewBinding {
    public final ImageView ashCardIcon;
    public final TextView ashCardLabel;
    public final CustomCardView ashCardRoot;
    private final CustomCardView rootView;

    private AshInspectionCardBinding(CustomCardView customCardView, ImageView imageView, TextView textView, CustomCardView customCardView2) {
        this.rootView = customCardView;
        this.ashCardIcon = imageView;
        this.ashCardLabel = textView;
        this.ashCardRoot = customCardView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static AshInspectionCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AshInspectionCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ash_inspection_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AshInspectionCardBinding bind(View view) {
        int i = R.id.ash_card_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.ash_card_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                CustomCardView customCardView = (CustomCardView) view;
                return new AshInspectionCardBinding(customCardView, imageView, textView, customCardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
