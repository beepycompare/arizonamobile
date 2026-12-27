package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterKrampBinding implements ViewBinding {
    public final HudCounterBossBarBinding bar;
    private final FrameLayout rootView;
    public final TextView tvHealth;
    public final TextView tvPhase;
    public final TextView tvReportTimer;

    private HudCounterKrampBinding(FrameLayout rootView, HudCounterBossBarBinding bar, TextView tvHealth, TextView tvPhase, TextView tvReportTimer) {
        this.rootView = rootView;
        this.bar = bar;
        this.tvHealth = tvHealth;
        this.tvPhase = tvPhase;
        this.tvReportTimer = tvReportTimer;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterKrampBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterKrampBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_kramp, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterKrampBinding bind(View rootView) {
        int i = R.id.bar;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            HudCounterBossBarBinding bind = HudCounterBossBarBinding.bind(findChildViewById);
            i = R.id.tv_health;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_phase;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_report_timer;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new HudCounterKrampBinding((FrameLayout) rootView, bind, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
