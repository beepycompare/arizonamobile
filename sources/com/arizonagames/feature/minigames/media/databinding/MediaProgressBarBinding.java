package com.arizonagames.feature.minigames.media.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.media.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class MediaProgressBarBinding implements ViewBinding {
    public final CustomCardView progressFill;
    private final CustomCardView rootView;

    private MediaProgressBarBinding(CustomCardView customCardView, CustomCardView customCardView2) {
        this.rootView = customCardView;
        this.progressFill = customCardView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static MediaProgressBarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MediaProgressBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.media_progress_bar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MediaProgressBarBinding bind(View view) {
        int i = R.id.progressFill;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            return new MediaProgressBarBinding((CustomCardView) view, customCardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
