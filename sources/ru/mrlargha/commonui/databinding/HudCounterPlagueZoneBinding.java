package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
public final class HudCounterPlagueZoneBinding implements ViewBinding {
    public final LinearLayout contentColumn;
    public final LinearLayout gravesRow;
    public final CustomCardView infoPill;
    public final ImageView ivBackground;
    private final FrameLayout rootView;
    public final LinearLayout statsRow;
    public final TextView tvGraves;
    public final TextView tvNpc;
    public final TextView tvPlayers;
    public final ArizonaGradientTextView tvTime;
    public final ArizonaGradientTextView tvTitle;
    public final TextView tvZoneValue;

    private HudCounterPlagueZoneBinding(FrameLayout rootView, LinearLayout contentColumn, LinearLayout gravesRow, CustomCardView infoPill, ImageView ivBackground, LinearLayout statsRow, TextView tvGraves, TextView tvNpc, TextView tvPlayers, ArizonaGradientTextView tvTime, ArizonaGradientTextView tvTitle, TextView tvZoneValue) {
        this.rootView = rootView;
        this.contentColumn = contentColumn;
        this.gravesRow = gravesRow;
        this.infoPill = infoPill;
        this.ivBackground = ivBackground;
        this.statsRow = statsRow;
        this.tvGraves = tvGraves;
        this.tvNpc = tvNpc;
        this.tvPlayers = tvPlayers;
        this.tvTime = tvTime;
        this.tvTitle = tvTitle;
        this.tvZoneValue = tvZoneValue;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterPlagueZoneBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterPlagueZoneBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_plague_zone, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterPlagueZoneBinding bind(View rootView) {
        int i = R.id.content_column;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.graves_row;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.info_pill;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                if (customCardView != null) {
                    i = R.id.iv_background;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.stats_row;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout3 != null) {
                            i = R.id.tv_graves;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_npc;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_players;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_time;
                                        ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                                        if (arizonaGradientTextView != null) {
                                            i = R.id.tv_title;
                                            ArizonaGradientTextView arizonaGradientTextView2 = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                                            if (arizonaGradientTextView2 != null) {
                                                i = R.id.tv_zone_value;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    return new HudCounterPlagueZoneBinding((FrameLayout) rootView, linearLayout, linearLayout2, customCardView, imageView, linearLayout3, textView, textView2, textView3, arizonaGradientTextView, arizonaGradientTextView2, textView4);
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
