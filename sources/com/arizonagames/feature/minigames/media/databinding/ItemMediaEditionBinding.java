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
public final class ItemMediaEditionBinding implements ViewBinding {
    public final CustomCardView editionDanger;
    public final ImageView editionIcon;
    public final TextView editionName;
    public final MediaProgressBarBinding editionProgress;
    public final TextView editionStatus;
    private final FrameLayout rootView;

    private ItemMediaEditionBinding(FrameLayout frameLayout, CustomCardView customCardView, ImageView imageView, TextView textView, MediaProgressBarBinding mediaProgressBarBinding, TextView textView2) {
        this.rootView = frameLayout;
        this.editionDanger = customCardView;
        this.editionIcon = imageView;
        this.editionName = textView;
        this.editionProgress = mediaProgressBarBinding;
        this.editionStatus = textView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemMediaEditionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemMediaEditionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_media_edition, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemMediaEditionBinding bind(View view) {
        View findChildViewById;
        int i = R.id.editionDanger;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.editionIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.editionName;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.editionProgress))) != null) {
                    MediaProgressBarBinding bind = MediaProgressBarBinding.bind(findChildViewById);
                    i = R.id.editionStatus;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new ItemMediaEditionBinding((FrameLayout) view, customCardView, imageView, textView, bind, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
