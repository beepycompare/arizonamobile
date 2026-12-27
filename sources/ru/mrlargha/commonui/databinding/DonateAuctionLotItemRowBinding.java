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
public final class DonateAuctionLotItemRowBinding implements ViewBinding {
    public final ImageView lotRowCurrency;
    public final ImageView lotRowIcon;
    public final TextView lotRowLabel;
    public final TextView lotRowValue;
    private final LinearLayout rootView;

    private DonateAuctionLotItemRowBinding(LinearLayout rootView, ImageView lotRowCurrency, ImageView lotRowIcon, TextView lotRowLabel, TextView lotRowValue) {
        this.rootView = rootView;
        this.lotRowCurrency = lotRowCurrency;
        this.lotRowIcon = lotRowIcon;
        this.lotRowLabel = lotRowLabel;
        this.lotRowValue = lotRowValue;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLotItemRowBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLotItemRowBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_lot_item_row, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLotItemRowBinding bind(View rootView) {
        int i = R.id.lot_row_currency;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.lot_row_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.lot_row_label;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.lot_row_value;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new DonateAuctionLotItemRowBinding((LinearLayout) rootView, imageView, imageView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
