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
public final class HudCounterGhostRiftBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView tvGhosts;
    public final TextView tvRifts;
    public final ArizonaGradientTextView tvTime;
    public final ArizonaGradientTextView tvTitle;

    private HudCounterGhostRiftBinding(FrameLayout rootView, TextView tvGhosts, TextView tvRifts, ArizonaGradientTextView tvTime, ArizonaGradientTextView tvTitle) {
        this.rootView = rootView;
        this.tvGhosts = tvGhosts;
        this.tvRifts = tvRifts;
        this.tvTime = tvTime;
        this.tvTitle = tvTitle;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterGhostRiftBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterGhostRiftBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_ghost_rift, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterGhostRiftBinding bind(View rootView) {
        int i = R.id.tv_ghosts;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_rifts;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_time;
                ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                if (arizonaGradientTextView != null) {
                    i = R.id.tv_title;
                    ArizonaGradientTextView arizonaGradientTextView2 = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                    if (arizonaGradientTextView2 != null) {
                        return new HudCounterGhostRiftBinding((FrameLayout) rootView, textView, textView2, arizonaGradientTextView, arizonaGradientTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
