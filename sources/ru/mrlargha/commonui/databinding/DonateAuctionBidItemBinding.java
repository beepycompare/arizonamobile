package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionBidItemBinding implements ViewBinding {
    public final TextView bidAmount;
    public final ImageView bidCurrency;
    public final TextView bidName;
    public final TextView bidPlace;
    public final CustomCardView bidRowCard;
    public final TextView bidTime;
    private final FrameLayout rootView;

    private DonateAuctionBidItemBinding(FrameLayout rootView, TextView bidAmount, ImageView bidCurrency, TextView bidName, TextView bidPlace, CustomCardView bidRowCard, TextView bidTime) {
        this.rootView = rootView;
        this.bidAmount = bidAmount;
        this.bidCurrency = bidCurrency;
        this.bidName = bidName;
        this.bidPlace = bidPlace;
        this.bidRowCard = bidRowCard;
        this.bidTime = bidTime;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionBidItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionBidItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_bid_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionBidItemBinding bind(View rootView) {
        int i = R.id.bid_amount;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.bid_currency;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.bid_name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.bid_place;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.bid_row_card;
                        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView != null) {
                            i = R.id.bid_time;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new DonateAuctionBidItemBinding((FrameLayout) rootView, textView, imageView, textView2, textView3, customCardView, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
