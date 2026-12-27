package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.VerticalGradientTextView;
public final class HudCounterLuminaBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final VerticalGradientTextView tvTimer;

    private HudCounterLuminaBinding(FrameLayout rootView, VerticalGradientTextView tvTimer) {
        this.rootView = rootView;
        this.tvTimer = tvTimer;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterLuminaBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterLuminaBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_lumina, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterLuminaBinding bind(View rootView) {
        int i = R.id.tv_timer;
        VerticalGradientTextView verticalGradientTextView = (VerticalGradientTextView) ViewBindings.findChildViewById(rootView, i);
        if (verticalGradientTextView != null) {
            return new HudCounterLuminaBinding((FrameLayout) rootView, verticalGradientTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
