package com.arizonagames.feature.minigames.media.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.media.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class MediaScreenBinding implements ViewBinding {
    public final CustomCardView addPairsButton;
    public final TextView addPairsText;
    public final CustomCardView awayNotice;
    public final LinearLayout cardsGrid;
    public final CustomCardView closeButton;
    public final MediaDefeatPopupBinding defeatPopup;
    public final ImageView editionIcon;
    public final TextView editionName;
    public final LinearLayout editionsContainer;
    public final ImageView mediaBackground;
    public final FrameLayout mediaRoot;
    public final TextView mediaSubtitle;
    public final LinearLayout participantsContainer;
    public final TextView participantsTotal;
    public final MediaProgressBarBinding progressBar;
    public final TextView progressPairs;
    public final TextView progressPercent;
    private final FrameLayout rootView;
    public final MediaVictoryPopupBinding victoryPopup;

    private MediaScreenBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, LinearLayout linearLayout, CustomCardView customCardView3, MediaDefeatPopupBinding mediaDefeatPopupBinding, ImageView imageView, TextView textView2, LinearLayout linearLayout2, ImageView imageView2, FrameLayout frameLayout2, TextView textView3, LinearLayout linearLayout3, TextView textView4, MediaProgressBarBinding mediaProgressBarBinding, TextView textView5, TextView textView6, MediaVictoryPopupBinding mediaVictoryPopupBinding) {
        this.rootView = frameLayout;
        this.addPairsButton = customCardView;
        this.addPairsText = textView;
        this.awayNotice = customCardView2;
        this.cardsGrid = linearLayout;
        this.closeButton = customCardView3;
        this.defeatPopup = mediaDefeatPopupBinding;
        this.editionIcon = imageView;
        this.editionName = textView2;
        this.editionsContainer = linearLayout2;
        this.mediaBackground = imageView2;
        this.mediaRoot = frameLayout2;
        this.mediaSubtitle = textView3;
        this.participantsContainer = linearLayout3;
        this.participantsTotal = textView4;
        this.progressBar = mediaProgressBarBinding;
        this.progressPairs = textView5;
        this.progressPercent = textView6;
        this.victoryPopup = mediaVictoryPopupBinding;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MediaScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MediaScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.media_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MediaScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.addPairsButton;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.addPairsText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.awayNotice;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.cardsGrid;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.closeButton;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.defeatPopup))) != null) {
                            MediaDefeatPopupBinding bind = MediaDefeatPopupBinding.bind(findChildViewById);
                            i = R.id.editionIcon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.editionName;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.editionsContainer;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.mediaBackground;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            FrameLayout frameLayout = (FrameLayout) view;
                                            i = R.id.mediaSubtitle;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.participantsContainer;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.participantsTotal;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.progressBar))) != null) {
                                                        MediaProgressBarBinding bind2 = MediaProgressBarBinding.bind(findChildViewById2);
                                                        i = R.id.progressPairs;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            i = R.id.progressPercent;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView6 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.victoryPopup))) != null) {
                                                                return new MediaScreenBinding(frameLayout, customCardView, textView, customCardView2, linearLayout, customCardView3, bind, imageView, textView2, linearLayout2, imageView2, frameLayout, textView3, linearLayout3, textView4, bind2, textView5, textView6, MediaVictoryPopupBinding.bind(findChildViewById3));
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
