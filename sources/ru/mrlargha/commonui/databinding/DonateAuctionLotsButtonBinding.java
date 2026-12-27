package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionLotsButtonBinding implements ViewBinding {
    public final CustomCardView lotsAlert;
    public final CustomCardView lotsButtonBody;
    public final TextView lotsCount;
    private final FrameLayout rootView;

    private DonateAuctionLotsButtonBinding(FrameLayout rootView, CustomCardView lotsAlert, CustomCardView lotsButtonBody, TextView lotsCount) {
        this.rootView = rootView;
        this.lotsAlert = lotsAlert;
        this.lotsButtonBody = lotsButtonBody;
        this.lotsCount = lotsCount;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLotsButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLotsButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_lots_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLotsButtonBinding bind(View rootView) {
        int i = R.id.lots_alert;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.lots_button_body;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
            if (customCardView2 != null) {
                i = R.id.lots_count;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new DonateAuctionLotsButtonBinding((FrameLayout) rootView, customCardView, customCardView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
