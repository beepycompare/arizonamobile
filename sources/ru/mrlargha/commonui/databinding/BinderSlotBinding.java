package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class BinderSlotBinding implements ViewBinding {
    public final ImageButton binderPin;
    private final LinearLayout rootView;

    private BinderSlotBinding(LinearLayout rootView, ImageButton binderPin) {
        this.rootView = rootView;
        this.binderPin = binderPin;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BinderSlotBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BinderSlotBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.binder_slot, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BinderSlotBinding bind(View rootView) {
        int i = R.id.binder_pin;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
        if (imageButton != null) {
            return new BinderSlotBinding((LinearLayout) rootView, imageButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
