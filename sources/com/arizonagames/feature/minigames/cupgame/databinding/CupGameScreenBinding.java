package com.arizonagames.feature.minigames.cupgame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.cupgame.R;
import com.arizonagames.feature.minigames.cupgame.ui.CupTableView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class CupGameScreenBinding implements ViewBinding {
    public final CustomCardView cupGameClose;
    public final CustomCardView cupGameFinishClose;
    public final TextView cupGameHint;
    public final ImageView cupGameHintIcon;
    public final CustomCardView cupGameLight1;
    public final CustomCardView cupGameLight2;
    public final CustomCardView cupGameLight3;
    public final FrameLayout cupGameRoot;
    public final TextView cupGameRoundValue;
    public final CupTableView cupGameTable;
    public final LinearLayout cupGameTimerBlock;
    public final TextView cupGameTimerLabel;
    public final TextView cupGameTimerValue;
    private final FrameLayout rootView;

    private CupGameScreenBinding(FrameLayout frameLayout, CustomCardView customCardView, CustomCardView customCardView2, TextView textView, ImageView imageView, CustomCardView customCardView3, CustomCardView customCardView4, CustomCardView customCardView5, FrameLayout frameLayout2, TextView textView2, CupTableView cupTableView, LinearLayout linearLayout, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.cupGameClose = customCardView;
        this.cupGameFinishClose = customCardView2;
        this.cupGameHint = textView;
        this.cupGameHintIcon = imageView;
        this.cupGameLight1 = customCardView3;
        this.cupGameLight2 = customCardView4;
        this.cupGameLight3 = customCardView5;
        this.cupGameRoot = frameLayout2;
        this.cupGameRoundValue = textView2;
        this.cupGameTable = cupTableView;
        this.cupGameTimerBlock = linearLayout;
        this.cupGameTimerLabel = textView3;
        this.cupGameTimerValue = textView4;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static CupGameScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CupGameScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.cup_game_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static CupGameScreenBinding bind(View view) {
        int i = R.id.cup_game_close;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.cup_game_finish_close;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView2 != null) {
                i = R.id.cup_game_hint;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.cup_game_hint_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.cup_game_light1;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null) {
                            i = R.id.cup_game_light2;
                            CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView4 != null) {
                                i = R.id.cup_game_light3;
                                CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView5 != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i = R.id.cup_game_round_value;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.cup_game_table;
                                        CupTableView cupTableView = (CupTableView) ViewBindings.findChildViewById(view, i);
                                        if (cupTableView != null) {
                                            i = R.id.cup_game_timer_block;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.cup_game_timer_label;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.cup_game_timer_value;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        return new CupGameScreenBinding(frameLayout, customCardView, customCardView2, textView, imageView, customCardView3, customCardView4, customCardView5, frameLayout, textView2, cupTableView, linearLayout, textView3, textView4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
