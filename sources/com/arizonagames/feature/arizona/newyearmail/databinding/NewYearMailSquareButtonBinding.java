package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailSquareButtonBinding implements ViewBinding {
    public final ImageView ivIcon;
    private final CustomCardView rootView;

    private NewYearMailSquareButtonBinding(CustomCardView customCardView, ImageView imageView) {
        this.rootView = customCardView;
        this.ivIcon = imageView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearMailSquareButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailSquareButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_square_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailSquareButtonBinding bind(View view) {
        int i = R.id.iv_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            return new NewYearMailSquareButtonBinding((CustomCardView) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
