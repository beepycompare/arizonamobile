package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterTeamScoreBinding implements ViewBinding {
    public final HudCounterTeamScoreSideBinding blueTeam;
    public final HudCounterTeamScoreSideBinding redTeam;
    private final FrameLayout rootView;
    public final TextView tvRound;
    public final TextView tvTime;

    private HudCounterTeamScoreBinding(FrameLayout rootView, HudCounterTeamScoreSideBinding blueTeam, HudCounterTeamScoreSideBinding redTeam, TextView tvRound, TextView tvTime) {
        this.rootView = rootView;
        this.blueTeam = blueTeam;
        this.redTeam = redTeam;
        this.tvRound = tvRound;
        this.tvTime = tvTime;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterTeamScoreBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterTeamScoreBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_team_score, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterTeamScoreBinding bind(View rootView) {
        int i = R.id.blue_team;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            HudCounterTeamScoreSideBinding bind = HudCounterTeamScoreSideBinding.bind(findChildViewById);
            i = R.id.red_team;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById2 != null) {
                HudCounterTeamScoreSideBinding bind2 = HudCounterTeamScoreSideBinding.bind(findChildViewById2);
                i = R.id.tv_round;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_time;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new HudCounterTeamScoreBinding((FrameLayout) rootView, bind, bind2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
