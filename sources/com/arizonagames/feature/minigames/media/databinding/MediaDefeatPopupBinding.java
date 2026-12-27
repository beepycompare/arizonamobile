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
public final class MediaDefeatPopupBinding implements ViewBinding {
    public final CustomCardView defeatClose;
    public final ImageView defeatEditionIcon;
    public final TextView defeatText;
    private final FrameLayout rootView;

    private MediaDefeatPopupBinding(FrameLayout frameLayout, CustomCardView customCardView, ImageView imageView, TextView textView) {
        this.rootView = frameLayout;
        this.defeatClose = customCardView;
        this.defeatEditionIcon = imageView;
        this.defeatText = textView;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MediaDefeatPopupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MediaDefeatPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.media_defeat_popup, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MediaDefeatPopupBinding bind(View view) {
        int i = R.id.defeatClose;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.defeatEditionIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.defeatText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new MediaDefeatPopupBinding((FrameLayout) view, customCardView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
