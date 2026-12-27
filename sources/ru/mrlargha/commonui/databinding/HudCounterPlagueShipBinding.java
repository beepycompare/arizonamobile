package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
public final class HudCounterPlagueShipBinding implements ViewBinding {
    public final LinearLayout containersGroup;
    public final HudCounterPlagueShipCrewItemBinding crewCaptain;
    public final HudCounterPlagueShipCrewItemBinding crewCook;
    public final HudCounterPlagueShipCrewItemBinding crewFisherman;
    public final HudCounterPlagueShipCrewItemBinding crewSailor;
    public final CustomCardView infectionFill;
    private final FrameLayout rootView;
    public final LinearLayout statsRow;
    public final TextView tvContainers;
    public final ArizonaGradientTextView tvInfection;
    public final TextView tvNpc;
    public final TextView tvPlayers;
    public final ArizonaGradientTextView tvTitle;

    private HudCounterPlagueShipBinding(FrameLayout rootView, LinearLayout containersGroup, HudCounterPlagueShipCrewItemBinding crewCaptain, HudCounterPlagueShipCrewItemBinding crewCook, HudCounterPlagueShipCrewItemBinding crewFisherman, HudCounterPlagueShipCrewItemBinding crewSailor, CustomCardView infectionFill, LinearLayout statsRow, TextView tvContainers, ArizonaGradientTextView tvInfection, TextView tvNpc, TextView tvPlayers, ArizonaGradientTextView tvTitle) {
        this.rootView = rootView;
        this.containersGroup = containersGroup;
        this.crewCaptain = crewCaptain;
        this.crewCook = crewCook;
        this.crewFisherman = crewFisherman;
        this.crewSailor = crewSailor;
        this.infectionFill = infectionFill;
        this.statsRow = statsRow;
        this.tvContainers = tvContainers;
        this.tvInfection = tvInfection;
        this.tvNpc = tvNpc;
        this.tvPlayers = tvPlayers;
        this.tvTitle = tvTitle;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterPlagueShipBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterPlagueShipBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_plague_ship, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterPlagueShipBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.containers_group;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.crew_captain))) != null) {
            HudCounterPlagueShipCrewItemBinding bind = HudCounterPlagueShipCrewItemBinding.bind(findChildViewById);
            i = R.id.crew_cook;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById2 != null) {
                HudCounterPlagueShipCrewItemBinding bind2 = HudCounterPlagueShipCrewItemBinding.bind(findChildViewById2);
                i = R.id.crew_fisherman;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (findChildViewById3 != null) {
                    HudCounterPlagueShipCrewItemBinding bind3 = HudCounterPlagueShipCrewItemBinding.bind(findChildViewById3);
                    i = R.id.crew_sailor;
                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                    if (findChildViewById4 != null) {
                        HudCounterPlagueShipCrewItemBinding bind4 = HudCounterPlagueShipCrewItemBinding.bind(findChildViewById4);
                        i = R.id.infection_fill;
                        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView != null) {
                            i = R.id.stats_row;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.tv_containers;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_infection;
                                    ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                                    if (arizonaGradientTextView != null) {
                                        i = R.id.tv_npc;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.tv_players;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.tv_title;
                                                ArizonaGradientTextView arizonaGradientTextView2 = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                                                if (arizonaGradientTextView2 != null) {
                                                    return new HudCounterPlagueShipBinding((FrameLayout) rootView, linearLayout, bind, bind2, bind3, bind4, customCardView, linearLayout2, textView, arizonaGradientTextView, textView2, textView3, arizonaGradientTextView2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
