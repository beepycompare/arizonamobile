package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionInfoRowBinding implements ViewBinding {
    public final CustomCardView infoRowDot;
    public final TextView infoRowText;
    private final LinearLayout rootView;

    private DonateAuctionInfoRowBinding(LinearLayout rootView, CustomCardView infoRowDot, TextView infoRowText) {
        this.rootView = rootView;
        this.infoRowDot = infoRowDot;
        this.infoRowText = infoRowText;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionInfoRowBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionInfoRowBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_info_row, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionInfoRowBinding bind(View rootView) {
        int i = R.id.info_row_dot;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.info_row_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new DonateAuctionInfoRowBinding((LinearLayout) rootView, customCardView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
