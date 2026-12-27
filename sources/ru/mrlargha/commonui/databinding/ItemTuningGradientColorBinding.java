package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class ItemTuningGradientColorBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final View viewColor;

    private ItemTuningGradientColorBinding(FrameLayout rootView, View viewColor) {
        this.rootView = rootView;
        this.viewColor = viewColor;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemTuningGradientColorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTuningGradientColorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_tuning_gradient_color, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTuningGradientColorBinding bind(View rootView) {
        int i = R.id.viewColor;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            return new ItemTuningGradientColorBinding((FrameLayout) rootView, findChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
