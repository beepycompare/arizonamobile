package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionDialogCloseBinding implements ViewBinding {
    private final CustomCardView rootView;

    private DonateAuctionDialogCloseBinding(CustomCardView rootView) {
        this.rootView = rootView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionDialogCloseBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionDialogCloseBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_dialog_close, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionDialogCloseBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new DonateAuctionDialogCloseBinding((CustomCardView) rootView);
    }
}
