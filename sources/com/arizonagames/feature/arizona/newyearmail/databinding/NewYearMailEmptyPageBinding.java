package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailEmptyPageBinding implements ViewBinding {
    public final CustomCardView btnRemind;
    public final CustomCardView cardLast;
    public final LinearLayout countdown;
    public final ImageView ivMoon;
    public final ImageView ivRemind;
    public final ImageView ivStamp;
    private final FrameLayout rootView;
    public final NewYearMailTimerTileBinding tileHours;
    public final NewYearMailTimerTileBinding tileMinutes;
    public final NewYearMailTimerTileBinding tileSeconds;
    public final TextView tvCaption;
    public final TextView tvLast;
    public final TextView tvRemind;
    public final TextView tvText;
    public final TextView tvTitle;

    private NewYearMailEmptyPageBinding(FrameLayout frameLayout, CustomCardView customCardView, CustomCardView customCardView2, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, NewYearMailTimerTileBinding newYearMailTimerTileBinding, NewYearMailTimerTileBinding newYearMailTimerTileBinding2, NewYearMailTimerTileBinding newYearMailTimerTileBinding3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = frameLayout;
        this.btnRemind = customCardView;
        this.cardLast = customCardView2;
        this.countdown = linearLayout;
        this.ivMoon = imageView;
        this.ivRemind = imageView2;
        this.ivStamp = imageView3;
        this.tileHours = newYearMailTimerTileBinding;
        this.tileMinutes = newYearMailTimerTileBinding2;
        this.tileSeconds = newYearMailTimerTileBinding3;
        this.tvCaption = textView;
        this.tvLast = textView2;
        this.tvRemind = textView3;
        this.tvText = textView4;
        this.tvTitle = textView5;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearMailEmptyPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailEmptyPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_empty_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailEmptyPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.btn_remind;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.card_last;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView2 != null) {
                i = R.id.countdown;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.iv_moon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.iv_remind;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView2 != null) {
                            i = R.id.iv_stamp;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tile_hours))) != null) {
                                NewYearMailTimerTileBinding bind = NewYearMailTimerTileBinding.bind(findChildViewById);
                                i = R.id.tile_minutes;
                                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById2 != null) {
                                    NewYearMailTimerTileBinding bind2 = NewYearMailTimerTileBinding.bind(findChildViewById2);
                                    i = R.id.tile_seconds;
                                    View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                                    if (findChildViewById3 != null) {
                                        NewYearMailTimerTileBinding bind3 = NewYearMailTimerTileBinding.bind(findChildViewById3);
                                        i = R.id.tv_caption;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.tv_last;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_remind;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_text;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_title;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            return new NewYearMailEmptyPageBinding((FrameLayout) view, customCardView, customCardView2, linearLayout, imageView, imageView2, imageView3, bind, bind2, bind3, textView, textView2, textView3, textView4, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
