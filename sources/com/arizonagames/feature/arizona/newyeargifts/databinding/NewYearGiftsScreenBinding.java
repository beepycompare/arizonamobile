package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
public final class NewYearGiftsScreenBinding implements ViewBinding {
    public final View backgroundDim;
    public final NewYearGiftsRedButtonBinding btnRetry;
    public final NewYearGiftsHeaderBinding header;
    public final ImageView ivBackground;
    public final LinearLayout loadingOverlay;
    public final NewYearGiftsMainPageBinding mainPage;
    public final FrameLayout newYearGiftsScreen;
    public final NewYearGiftsOpenPageBinding openPage;
    public final NewYearGiftsResetConfirmBinding resetConfirm;
    private final FrameLayout rootView;
    public final NewYearGiftsStatsDialogBinding statsDialog;
    public final TextView tvLoading;

    private NewYearGiftsScreenBinding(FrameLayout frameLayout, View view, NewYearGiftsRedButtonBinding newYearGiftsRedButtonBinding, NewYearGiftsHeaderBinding newYearGiftsHeaderBinding, ImageView imageView, LinearLayout linearLayout, NewYearGiftsMainPageBinding newYearGiftsMainPageBinding, FrameLayout frameLayout2, NewYearGiftsOpenPageBinding newYearGiftsOpenPageBinding, NewYearGiftsResetConfirmBinding newYearGiftsResetConfirmBinding, NewYearGiftsStatsDialogBinding newYearGiftsStatsDialogBinding, TextView textView) {
        this.rootView = frameLayout;
        this.backgroundDim = view;
        this.btnRetry = newYearGiftsRedButtonBinding;
        this.header = newYearGiftsHeaderBinding;
        this.ivBackground = imageView;
        this.loadingOverlay = linearLayout;
        this.mainPage = newYearGiftsMainPageBinding;
        this.newYearGiftsScreen = frameLayout2;
        this.openPage = newYearGiftsOpenPageBinding;
        this.resetConfirm = newYearGiftsResetConfirmBinding;
        this.statsDialog = newYearGiftsStatsDialogBinding;
        this.tvLoading = textView;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.background_dim;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.btn_retry))) != null) {
            NewYearGiftsRedButtonBinding bind = NewYearGiftsRedButtonBinding.bind(findChildViewById);
            i = R.id.header;
            View findChildViewById4 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById4 != null) {
                NewYearGiftsHeaderBinding bind2 = NewYearGiftsHeaderBinding.bind(findChildViewById4);
                i = R.id.iv_background;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.loading_overlay;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.main_page))) != null) {
                        NewYearGiftsMainPageBinding bind3 = NewYearGiftsMainPageBinding.bind(findChildViewById2);
                        FrameLayout frameLayout = (FrameLayout) view;
                        i = R.id.open_page;
                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById5 != null) {
                            NewYearGiftsOpenPageBinding bind4 = NewYearGiftsOpenPageBinding.bind(findChildViewById5);
                            i = R.id.reset_confirm;
                            View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById6 != null) {
                                NewYearGiftsResetConfirmBinding bind5 = NewYearGiftsResetConfirmBinding.bind(findChildViewById6);
                                i = R.id.stats_dialog;
                                View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById7 != null) {
                                    NewYearGiftsStatsDialogBinding bind6 = NewYearGiftsStatsDialogBinding.bind(findChildViewById7);
                                    i = R.id.tv_loading;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        return new NewYearGiftsScreenBinding(frameLayout, findChildViewById3, bind, bind2, imageView, linearLayout, bind3, frameLayout, bind4, bind5, bind6, textView);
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
