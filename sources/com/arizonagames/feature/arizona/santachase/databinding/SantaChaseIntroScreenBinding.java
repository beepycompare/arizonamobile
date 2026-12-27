package com.arizonagames.feature.arizona.santachase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.santachase.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class SantaChaseIntroScreenBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ImageView santaChaseIntroBackground;
    public final CustomCardView santaChaseIntroBottomShade;
    public final CustomCardView santaChaseIntroLine;
    public final ImageView santaChaseIntroLogo;
    public final LinearLayout santaChaseIntroMoonBlock;
    public final LinearLayout santaChaseIntroRoleBlock;
    public final FrameLayout santaChaseIntroRoot;
    public final TextView santaChaseIntroText;
    public final TextView santaChaseIntroTitle;
    public final CustomCardView santaChaseIntroTopShade;

    private SantaChaseIntroScreenBinding(FrameLayout frameLayout, ImageView imageView, CustomCardView customCardView, CustomCardView customCardView2, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout2, TextView textView, TextView textView2, CustomCardView customCardView3) {
        this.rootView = frameLayout;
        this.santaChaseIntroBackground = imageView;
        this.santaChaseIntroBottomShade = customCardView;
        this.santaChaseIntroLine = customCardView2;
        this.santaChaseIntroLogo = imageView2;
        this.santaChaseIntroMoonBlock = linearLayout;
        this.santaChaseIntroRoleBlock = linearLayout2;
        this.santaChaseIntroRoot = frameLayout2;
        this.santaChaseIntroText = textView;
        this.santaChaseIntroTitle = textView2;
        this.santaChaseIntroTopShade = customCardView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static SantaChaseIntroScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SantaChaseIntroScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.santa_chase_intro_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static SantaChaseIntroScreenBinding bind(View view) {
        int i = R.id.santa_chase_intro_background;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.santa_chase_intro_bottom_shade;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.santa_chase_intro_line;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.santa_chase_intro_logo;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.santa_chase_intro_moon_block;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.santa_chase_intro_role_block;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                i = R.id.santa_chase_intro_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.santa_chase_intro_title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.santa_chase_intro_top_shade;
                                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                        if (customCardView3 != null) {
                                            return new SantaChaseIntroScreenBinding(frameLayout, imageView, customCardView, customCardView2, imageView2, linearLayout, linearLayout2, frameLayout, textView, textView2, customCardView3);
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
