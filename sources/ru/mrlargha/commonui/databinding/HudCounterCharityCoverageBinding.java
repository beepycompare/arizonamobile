package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
public final class HudCounterCharityCoverageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView tvLabel;
    public final ArizonaGradientTextView tvTimer;
    public final ArizonaGradientTextView tvTitle;
    public final TextView tvValue;

    private HudCounterCharityCoverageBinding(FrameLayout rootView, TextView tvLabel, ArizonaGradientTextView tvTimer, ArizonaGradientTextView tvTitle, TextView tvValue) {
        this.rootView = rootView;
        this.tvLabel = tvLabel;
        this.tvTimer = tvTimer;
        this.tvTitle = tvTitle;
        this.tvValue = tvValue;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterCharityCoverageBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterCharityCoverageBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_charity_coverage, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterCharityCoverageBinding bind(View rootView) {
        int i = R.id.tv_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_timer;
            ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
            if (arizonaGradientTextView != null) {
                i = R.id.tv_title;
                ArizonaGradientTextView arizonaGradientTextView2 = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                if (arizonaGradientTextView2 != null) {
                    i = R.id.tv_value;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new HudCounterCharityCoverageBinding((FrameLayout) rootView, textView, arizonaGradientTextView, arizonaGradientTextView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
