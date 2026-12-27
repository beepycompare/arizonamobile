package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterBossBarBinding implements ViewBinding {
    public final FrameLayout fillClip;
    public final ImageView ivFill;
    private final FrameLayout rootView;
    public final View threshold1;
    public final View threshold2;

    private HudCounterBossBarBinding(FrameLayout rootView, FrameLayout fillClip, ImageView ivFill, View threshold1, View threshold2) {
        this.rootView = rootView;
        this.fillClip = fillClip;
        this.ivFill = ivFill;
        this.threshold1 = threshold1;
        this.threshold2 = threshold2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterBossBarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterBossBarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_boss_bar, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterBossBarBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.fill_clip;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.iv_fill;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.threshold_1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.threshold_2))) != null) {
                return new HudCounterBossBarBinding((FrameLayout) rootView, frameLayout, imageView, findChildViewById, findChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
