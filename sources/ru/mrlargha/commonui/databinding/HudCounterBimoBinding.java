package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.VerticalGradientTextView;
public final class HudCounterBimoBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final VerticalGradientTextView tvTimer;
    public final TextView tvValue;

    private HudCounterBimoBinding(FrameLayout rootView, VerticalGradientTextView tvTimer, TextView tvValue) {
        this.rootView = rootView;
        this.tvTimer = tvTimer;
        this.tvValue = tvValue;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterBimoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterBimoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_bimo, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterBimoBinding bind(View rootView) {
        int i = R.id.tv_timer;
        VerticalGradientTextView verticalGradientTextView = (VerticalGradientTextView) ViewBindings.findChildViewById(rootView, i);
        if (verticalGradientTextView != null) {
            i = R.id.tv_value;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new HudCounterBimoBinding((FrameLayout) rootView, verticalGradientTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
