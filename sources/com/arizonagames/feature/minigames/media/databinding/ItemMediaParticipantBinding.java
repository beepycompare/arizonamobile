package com.arizonagames.feature.minigames.media.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.media.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class ItemMediaParticipantBinding implements ViewBinding {
    public final ImageView participantCrown;
    public final CustomCardView participantHighlight;
    public final TextView participantId;
    public final CustomCardView participantMarker;
    public final TextView participantName;
    public final TextView participantScore;
    private final FrameLayout rootView;

    private ItemMediaParticipantBinding(FrameLayout frameLayout, ImageView imageView, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, TextView textView2, TextView textView3) {
        this.rootView = frameLayout;
        this.participantCrown = imageView;
        this.participantHighlight = customCardView;
        this.participantId = textView;
        this.participantMarker = customCardView2;
        this.participantName = textView2;
        this.participantScore = textView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemMediaParticipantBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemMediaParticipantBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_media_participant, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemMediaParticipantBinding bind(View view) {
        int i = R.id.participantCrown;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.participantHighlight;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.participantId;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.participantMarker;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView2 != null) {
                        i = R.id.participantName;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.participantScore;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new ItemMediaParticipantBinding((FrameLayout) view, imageView, customCardView, textView, customCardView2, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
