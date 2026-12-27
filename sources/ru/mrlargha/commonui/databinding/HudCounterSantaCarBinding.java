package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class HudCounterSantaCarBinding implements ViewBinding {
    public final CustomCardView barFill;
    private final FrameLayout rootView;
    public final TextView tvPercent;
    public final TextView tvTimer;

    private HudCounterSantaCarBinding(FrameLayout rootView, CustomCardView barFill, TextView tvPercent, TextView tvTimer) {
        this.rootView = rootView;
        this.barFill = barFill;
        this.tvPercent = tvPercent;
        this.tvTimer = tvTimer;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterSantaCarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterSantaCarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_santa_car, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterSantaCarBinding bind(View rootView) {
        int i = R.id.bar_fill;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.tv_percent;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_timer;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new HudCounterSantaCarBinding((FrameLayout) rootView, customCardView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
