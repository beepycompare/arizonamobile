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
public final class RewardsSetsPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView setsBackButton;
    public final ImageView setsCloseButton;
    public final LinearLayout setsContainer;
    public final FrameLayout setsPage;
    public final TextView setsSubtitle;
    public final TextView setsTitle;

    private RewardsSetsPageBinding(FrameLayout frameLayout, CustomCardView customCardView, ImageView imageView, LinearLayout linearLayout, FrameLayout frameLayout2, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.setsBackButton = customCardView;
        this.setsCloseButton = imageView;
        this.setsContainer = linearLayout;
        this.setsPage = frameLayout2;
        this.setsSubtitle = textView;
        this.setsTitle = textView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static RewardsSetsPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RewardsSetsPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.rewards_sets_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RewardsSetsPageBinding bind(View view) {
        int i = R.id.sets_back_button;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.sets_close_button;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.sets_container;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = R.id.sets_subtitle;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.sets_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new RewardsSetsPageBinding(frameLayout, customCardView, imageView, linearLayout, frameLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
