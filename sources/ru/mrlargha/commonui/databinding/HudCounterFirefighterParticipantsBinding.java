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
public final class HudCounterFirefighterParticipantsBinding implements ViewBinding {
    public final LinearLayout firefighterColumn;
    public final LinearLayout firefighterCountRow;
    public final CustomCardView firefighterTimerPlate;
    private final FrameLayout rootView;
    public final ArizonaGradientTextView tvFirst;
    public final TextView tvLabel;
    public final TextView tvSecond;
    public final ArizonaGradientTextView tvTitle;

    private HudCounterFirefighterParticipantsBinding(FrameLayout rootView, LinearLayout firefighterColumn, LinearLayout firefighterCountRow, CustomCardView firefighterTimerPlate, ArizonaGradientTextView tvFirst, TextView tvLabel, TextView tvSecond, ArizonaGradientTextView tvTitle) {
        this.rootView = rootView;
        this.firefighterColumn = firefighterColumn;
        this.firefighterCountRow = firefighterCountRow;
        this.firefighterTimerPlate = firefighterTimerPlate;
        this.tvFirst = tvFirst;
        this.tvLabel = tvLabel;
        this.tvSecond = tvSecond;
        this.tvTitle = tvTitle;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterFirefighterParticipantsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterFirefighterParticipantsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_firefighter_participants, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterFirefighterParticipantsBinding bind(View rootView) {
        int i = R.id.firefighter_column;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.firefighter_count_row;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.firefighter_timer_plate;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                if (customCardView != null) {
                    i = R.id.tv_first;
                    ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                    if (arizonaGradientTextView != null) {
                        i = R.id.tv_label;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_second;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_title;
                                ArizonaGradientTextView arizonaGradientTextView2 = (ArizonaGradientTextView) ViewBindings.findChildViewById(rootView, i);
                                if (arizonaGradientTextView2 != null) {
                                    return new HudCounterFirefighterParticipantsBinding((FrameLayout) rootView, linearLayout, linearLayout2, customCardView, arizonaGradientTextView, textView, textView2, arizonaGradientTextView2);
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
