package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class DonateAuctionAmountRowBinding implements ViewBinding {
    public final ImageView amountRowCurrency;
    public final TextView amountRowLabel;
    public final TextView amountRowValue;
    private final LinearLayout rootView;

    private DonateAuctionAmountRowBinding(LinearLayout rootView, ImageView amountRowCurrency, TextView amountRowLabel, TextView amountRowValue) {
        this.rootView = rootView;
        this.amountRowCurrency = amountRowCurrency;
        this.amountRowLabel = amountRowLabel;
        this.amountRowValue = amountRowValue;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionAmountRowBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionAmountRowBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_amount_row, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionAmountRowBinding bind(View rootView) {
        int i = R.id.amount_row_currency;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.amount_row_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.amount_row_value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new DonateAuctionAmountRowBinding((LinearLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
