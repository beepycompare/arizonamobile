package com.arizonagames.feature.minigames.ashinspection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.ashinspection.R;
public final class AshInspectionEntryBinding implements ViewBinding {
    public final ImageView ashEntryIcon;
    public final TextView ashEntryLabel;
    private final LinearLayout rootView;

    private AshInspectionEntryBinding(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.rootView = linearLayout;
        this.ashEntryIcon = imageView;
        this.ashEntryLabel = textView;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static AshInspectionEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AshInspectionEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ash_inspection_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AshInspectionEntryBinding bind(View view) {
        int i = R.id.ash_entry_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.ash_entry_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new AshInspectionEntryBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
