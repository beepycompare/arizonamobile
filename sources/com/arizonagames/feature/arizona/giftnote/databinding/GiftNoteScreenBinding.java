package com.arizonagames.feature.arizona.giftnote.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.giftnote.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class GiftNoteScreenBinding implements ViewBinding {
    public final ImageView giftNoteClose;
    public final LinearLayout giftNoteContent;
    public final CustomCardView giftNoteHint;
    public final FrameLayout giftNotePaper;
    public final FrameLayout giftNoteRoot;
    public final TextView giftNoteSignature;
    public final TextView giftNoteText;
    private final FrameLayout rootView;

    private GiftNoteScreenBinding(FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, CustomCardView customCardView, FrameLayout frameLayout2, FrameLayout frameLayout3, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.giftNoteClose = imageView;
        this.giftNoteContent = linearLayout;
        this.giftNoteHint = customCardView;
        this.giftNotePaper = frameLayout2;
        this.giftNoteRoot = frameLayout3;
        this.giftNoteSignature = textView;
        this.giftNoteText = textView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static GiftNoteScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GiftNoteScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.gift_note_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GiftNoteScreenBinding bind(View view) {
        int i = R.id.giftNoteClose;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.giftNoteContent;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.giftNoteHint;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView != null) {
                    i = R.id.giftNotePaper;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        FrameLayout frameLayout2 = (FrameLayout) view;
                        i = R.id.giftNoteSignature;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.giftNoteText;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new GiftNoteScreenBinding(frameLayout2, imageView, linearLayout, customCardView, frameLayout, frameLayout2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
