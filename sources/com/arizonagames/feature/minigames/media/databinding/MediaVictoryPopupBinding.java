package com.arizonagames.feature.minigames.media.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.media.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class MediaVictoryPopupBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView victoryClose;
    public final TextView victoryFoundPairs;
    public final TextView victoryFoundPairsCount;
    public final LinearLayout victoryPlaces;
    public final TextView victoryRewardEdition;
    public final TextView victoryRewardRating;
    public final TextView victoryRewardYou;

    private MediaVictoryPopupBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = frameLayout;
        this.victoryClose = customCardView;
        this.victoryFoundPairs = textView;
        this.victoryFoundPairsCount = textView2;
        this.victoryPlaces = linearLayout;
        this.victoryRewardEdition = textView3;
        this.victoryRewardRating = textView4;
        this.victoryRewardYou = textView5;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MediaVictoryPopupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MediaVictoryPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.media_victory_popup, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MediaVictoryPopupBinding bind(View view) {
        int i = R.id.victoryClose;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.victoryFoundPairs;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.victoryFoundPairsCount;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.victoryPlaces;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.victoryRewardEdition;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.victoryRewardRating;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.victoryRewardYou;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView5 != null) {
                                    return new MediaVictoryPopupBinding((FrameLayout) view, customCardView, textView, textView2, linearLayout, textView3, textView4, textView5);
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
