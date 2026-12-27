package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import ru.mrlargha.commonui.R;
public final class HudCounterEpidemicZoneTaskBinding implements ViewBinding {
    public final ImageView ivIcon;
    public final CircularProgressIndicator progress;
    private final LinearLayout rootView;
    public final TextView tvLabel;
    public final TextView tvValue;

    private HudCounterEpidemicZoneTaskBinding(LinearLayout rootView, ImageView ivIcon, CircularProgressIndicator progress, TextView tvLabel, TextView tvValue) {
        this.rootView = rootView;
        this.ivIcon = ivIcon;
        this.progress = progress;
        this.tvLabel = tvLabel;
        this.tvValue = tvValue;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterEpidemicZoneTaskBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterEpidemicZoneTaskBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_epidemic_zone_task, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterEpidemicZoneTaskBinding bind(View rootView) {
        int i = R.id.iv_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.progress;
            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(rootView, i);
            if (circularProgressIndicator != null) {
                i = R.id.tv_label;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_value;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new HudCounterEpidemicZoneTaskBinding((LinearLayout) rootView, imageView, circularProgressIndicator, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
