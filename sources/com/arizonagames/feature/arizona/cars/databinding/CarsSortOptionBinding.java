package com.arizonagames.feature.arizona.cars.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.cars.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class CarsSortOptionBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final CustomCardView sortOptionCard;
    public final ImageView sortOptionCheck;
    public final ImageView sortOptionIcon;
    public final TextView sortOptionTitle;

    private CarsSortOptionBinding(CustomCardView customCardView, CustomCardView customCardView2, ImageView imageView, ImageView imageView2, TextView textView) {
        this.rootView = customCardView;
        this.sortOptionCard = customCardView2;
        this.sortOptionCheck = imageView;
        this.sortOptionIcon = imageView2;
        this.sortOptionTitle = textView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static CarsSortOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CarsSortOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.cars_sort_option, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static CarsSortOptionBinding bind(View view) {
        CustomCardView customCardView = (CustomCardView) view;
        int i = R.id.sort_option_check;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.sort_option_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.sort_option_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    return new CarsSortOptionBinding(customCardView, customCardView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
