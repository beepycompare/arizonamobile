package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionChipBinding implements ViewBinding {
    public final CustomCardView chipDot;
    public final ImageView chipIcon;
    public final TextView chipText;
    private final CustomCardView rootView;

    private DonateAuctionChipBinding(CustomCardView rootView, CustomCardView chipDot, ImageView chipIcon, TextView chipText) {
        this.rootView = rootView;
        this.chipDot = chipDot;
        this.chipIcon = chipIcon;
        this.chipText = chipText;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionChipBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionChipBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_chip, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionChipBinding bind(View rootView) {
        int i = R.id.chip_dot;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.chip_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.chip_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new DonateAuctionChipBinding((CustomCardView) rootView, customCardView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
