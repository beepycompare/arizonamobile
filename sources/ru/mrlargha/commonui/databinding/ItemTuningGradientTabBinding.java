package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class ItemTuningGradientTabBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView tvName;
    public final View viewUnderline;

    private ItemTuningGradientTabBinding(FrameLayout rootView, TextView tvName, View viewUnderline) {
        this.rootView = rootView;
        this.tvName = tvName;
        this.viewUnderline = viewUnderline;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemTuningGradientTabBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTuningGradientTabBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_tuning_gradient_tab, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTuningGradientTabBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.tvName;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.viewUnderline))) != null) {
            return new ItemTuningGradientTabBinding((FrameLayout) rootView, textView, findChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
