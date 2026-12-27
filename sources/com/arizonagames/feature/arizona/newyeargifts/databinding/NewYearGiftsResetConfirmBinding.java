package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsResetConfirmBinding implements ViewBinding {
    public final CustomCardView btnCancel;
    public final NewYearGiftsRedButtonBinding btnConfirm;
    public final View overlay;
    private final FrameLayout rootView;

    private NewYearGiftsResetConfirmBinding(FrameLayout frameLayout, CustomCardView customCardView, NewYearGiftsRedButtonBinding newYearGiftsRedButtonBinding, View view) {
        this.rootView = frameLayout;
        this.btnCancel = customCardView;
        this.btnConfirm = newYearGiftsRedButtonBinding;
        this.overlay = view;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsResetConfirmBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsResetConfirmBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_reset_confirm, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsResetConfirmBinding bind(View view) {
        View findChildViewById;
        int i = R.id.btn_cancel;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.btn_confirm))) != null) {
            NewYearGiftsRedButtonBinding bind = NewYearGiftsRedButtonBinding.bind(findChildViewById);
            int i2 = R.id.overlay;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i2);
            if (findChildViewById2 != null) {
                return new NewYearGiftsResetConfirmBinding((FrameLayout) view, customCardView, bind, findChildViewById2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
