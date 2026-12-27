package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightModalBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView wildNightModalAccept;
    public final TextView wildNightModalAcceptText;
    public final CustomCardView wildNightModalClose;
    public final TextView wildNightModalCloseText;
    public final TextView wildNightModalDiscountTimer;
    public final ImageView wildNightModalImage;
    public final TextView wildNightModalInfo;
    public final FrameLayout wildNightModalRoot;
    public final TextView wildNightModalTitle;

    private WildNightModalBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, FrameLayout frameLayout2, TextView textView5) {
        this.rootView = frameLayout;
        this.wildNightModalAccept = customCardView;
        this.wildNightModalAcceptText = textView;
        this.wildNightModalClose = customCardView2;
        this.wildNightModalCloseText = textView2;
        this.wildNightModalDiscountTimer = textView3;
        this.wildNightModalImage = imageView;
        this.wildNightModalInfo = textView4;
        this.wildNightModalRoot = frameLayout2;
        this.wildNightModalTitle = textView5;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightModalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightModalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_modal, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightModalBinding bind(View view) {
        int i = R.id.wild_night_modal_accept;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.wild_night_modal_accept_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wild_night_modal_close;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.wild_night_modal_close_text;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.wild_night_modal_discount_timer;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.wild_night_modal_image;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.wild_night_modal_info;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i = R.id.wild_night_modal_title;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        return new WildNightModalBinding(frameLayout, customCardView, textView, customCardView2, textView2, textView3, imageView, textView4, frameLayout, textView5);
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
