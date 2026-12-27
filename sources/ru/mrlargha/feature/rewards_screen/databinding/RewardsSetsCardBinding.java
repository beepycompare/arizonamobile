package ru.mrlargha.feature.rewards_screen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.R;
public final class RewardsSetsCardBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final CustomCardView setBadge;
    public final TextView setBadgeText;
    public final CustomCardView setBuyButton;
    public final TextView setBuyText;
    public final CustomCardView setCard;
    public final LinearLayout setContent;
    public final CustomCardView setDiscount;
    public final TextView setDiscountText;
    public final ImageView setImage;
    public final FrameLayout setImageContainer;
    public final TextView setOldPrice;
    public final TextView setPrice;
    public final LinearLayout setRows;

    private RewardsSetsCardBinding(CustomCardView customCardView, CustomCardView customCardView2, TextView textView, CustomCardView customCardView3, TextView textView2, CustomCardView customCardView4, LinearLayout linearLayout, CustomCardView customCardView5, TextView textView3, ImageView imageView, FrameLayout frameLayout, TextView textView4, TextView textView5, LinearLayout linearLayout2) {
        this.rootView = customCardView;
        this.setBadge = customCardView2;
        this.setBadgeText = textView;
        this.setBuyButton = customCardView3;
        this.setBuyText = textView2;
        this.setCard = customCardView4;
        this.setContent = linearLayout;
        this.setDiscount = customCardView5;
        this.setDiscountText = textView3;
        this.setImage = imageView;
        this.setImageContainer = frameLayout;
        this.setOldPrice = textView4;
        this.setPrice = textView5;
        this.setRows = linearLayout2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static RewardsSetsCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RewardsSetsCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.rewards_sets_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RewardsSetsCardBinding bind(View view) {
        int i = R.id.set_badge;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.set_badge_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.set_buy_button;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.set_buy_text;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        CustomCardView customCardView3 = (CustomCardView) view;
                        i = R.id.set_content;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.set_discount;
                            CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView4 != null) {
                                i = R.id.set_discount_text;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.set_image;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.set_image_container;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            i = R.id.set_old_price;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.set_price;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.set_rows;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout2 != null) {
                                                        return new RewardsSetsCardBinding(customCardView3, customCardView, textView, customCardView2, textView2, customCardView3, linearLayout, customCardView4, textView3, imageView, frameLayout, textView4, textView5, linearLayout2);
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
