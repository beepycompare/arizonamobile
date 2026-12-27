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
public final class ItemMediaCardBinding implements ViewBinding {
    public final CustomCardView cardBadge;
    public final TextView cardBadgeText;
    public final ImageView cardEmblem;
    public final CustomCardView cardFocus;
    public final CustomCardView cardMatchedLine;
    public final ImageView cardPaper;
    private final FrameLayout rootView;

    private ItemMediaCardBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, ImageView imageView, CustomCardView customCardView2, CustomCardView customCardView3, ImageView imageView2) {
        this.rootView = frameLayout;
        this.cardBadge = customCardView;
        this.cardBadgeText = textView;
        this.cardEmblem = imageView;
        this.cardFocus = customCardView2;
        this.cardMatchedLine = customCardView3;
        this.cardPaper = imageView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemMediaCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemMediaCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_media_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemMediaCardBinding bind(View view) {
        int i = R.id.cardBadge;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.cardBadgeText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.cardEmblem;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.cardFocus;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView2 != null) {
                        i = R.id.cardMatchedLine;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null) {
                            i = R.id.cardPaper;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                return new ItemMediaCardBinding((FrameLayout) view, customCardView, textView, imageView, customCardView2, customCardView3, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
