package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterVictorBinding implements ViewBinding {
    public final HudCounterBossBarBinding bar;
    public final ImageView ivShield;
    private final FrameLayout rootView;
    public final TextView tvHealth;
    public final TextView tvPhase;

    private HudCounterVictorBinding(FrameLayout rootView, HudCounterBossBarBinding bar, ImageView ivShield, TextView tvHealth, TextView tvPhase) {
        this.rootView = rootView;
        this.bar = bar;
        this.ivShield = ivShield;
        this.tvHealth = tvHealth;
        this.tvPhase = tvPhase;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterVictorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterVictorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_victor, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterVictorBinding bind(View rootView) {
        int i = R.id.bar;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            HudCounterBossBarBinding bind = HudCounterBossBarBinding.bind(findChildViewById);
            i = R.id.iv_shield;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tv_health;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_phase;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new HudCounterVictorBinding((FrameLayout) rootView, bind, imageView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
