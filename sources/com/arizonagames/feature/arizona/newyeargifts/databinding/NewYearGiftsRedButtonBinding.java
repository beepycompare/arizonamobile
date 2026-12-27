package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsCandyButton;
import com.arizonagames.feature.arizona.newyeargifts.R;
public final class NewYearGiftsRedButtonBinding implements ViewBinding {
    private final NewYearGiftsCandyButton rootView;
    public final TextView tvText;

    private NewYearGiftsRedButtonBinding(NewYearGiftsCandyButton newYearGiftsCandyButton, TextView textView) {
        this.rootView = newYearGiftsCandyButton;
        this.tvText = textView;
    }

    @Override
    public NewYearGiftsCandyButton getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsRedButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsRedButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_red_button, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsRedButtonBinding bind(View view) {
        int i = R.id.tv_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new NewYearGiftsRedButtonBinding((NewYearGiftsCandyButton) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
