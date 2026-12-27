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
public final class HudCounterTeamScoreSideBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ArizonaGradientTextView tvScore;
    public final TextView tvTeam;

    private HudCounterTeamScoreSideBinding(FrameLayout rootView, ArizonaGradientTextView tvScore, TextView tvTeam) {
        this.rootView = rootView;
        this.tvScore = tvScore;
        this.tvTeam = tvTeam;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterTeamScoreSideBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterTeamScoreSideBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_team_score_side, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterTeamScoreSideBinding bind(View rootView) {
        int i = R.id.tv_score;
        ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
        if (arizonaGradientTextView != null) {
            i = R.id.tv_team;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new HudCounterTeamScoreSideBinding((FrameLayout) rootView, arizonaGradientTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
