package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailCardBinding implements ViewBinding {
    public final CustomCardView accent;
    public final CustomCardView card;
    public final CustomCardView cardCount;
    public final CustomCardView cardRare;
    public final CustomCardView cardTimer;
    public final CustomCardView dotNew;
    public final ImageView ivEnvelope;
    public final ImageView ivTimer;
    private final FrameLayout rootView;
    public final TextView tvCount;
    public final TextView tvKind;
    public final TextView tvSender;
    public final TextView tvTimer;

    private NewYearMailCardBinding(FrameLayout frameLayout, CustomCardView customCardView, CustomCardView customCardView2, CustomCardView customCardView3, CustomCardView customCardView4, CustomCardView customCardView5, CustomCardView customCardView6, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = frameLayout;
        this.accent = customCardView;
        this.card = customCardView2;
        this.cardCount = customCardView3;
        this.cardRare = customCardView4;
        this.cardTimer = customCardView5;
        this.dotNew = customCardView6;
        this.ivEnvelope = imageView;
        this.ivTimer = imageView2;
        this.tvCount = textView;
        this.tvKind = textView2;
        this.tvSender = textView3;
        this.tvTimer = textView4;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearMailCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailCardBinding bind(View view) {
        int i = R.id.accent;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.card;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView2 != null) {
                i = R.id.card_count;
                CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView3 != null) {
                    i = R.id.card_rare;
                    CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView4 != null) {
                        i = R.id.card_timer;
                        CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView5 != null) {
                            i = R.id.dot_new;
                            CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView6 != null) {
                                i = R.id.iv_envelope;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.iv_timer;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.tv_count;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.tv_kind;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_sender;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_timer;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        return new NewYearMailCardBinding((FrameLayout) view, customCardView, customCardView2, customCardView3, customCardView4, customCardView5, customCardView6, imageView, imageView2, textView, textView2, textView3, textView4);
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
