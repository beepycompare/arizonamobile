package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionLotsDialogBinding implements ViewBinding {
    public final DonateAuctionDialogCloseBinding lotsClose;
    public final TextView lotsEmpty;
    private final CustomCardView rootView;
    public final RecyclerView rvLots;
    public final DonateAuctionLotsTabBinding tabFinished;
    public final DonateAuctionLotsTabBinding tabUpcoming;

    private DonateAuctionLotsDialogBinding(CustomCardView rootView, DonateAuctionDialogCloseBinding lotsClose, TextView lotsEmpty, RecyclerView rvLots, DonateAuctionLotsTabBinding tabFinished, DonateAuctionLotsTabBinding tabUpcoming) {
        this.rootView = rootView;
        this.lotsClose = lotsClose;
        this.lotsEmpty = lotsEmpty;
        this.rvLots = rvLots;
        this.tabFinished = tabFinished;
        this.tabUpcoming = tabUpcoming;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLotsDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLotsDialogBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_lots_dialog, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLotsDialogBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.lots_close;
        View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById2 != null) {
            DonateAuctionDialogCloseBinding bind = DonateAuctionDialogCloseBinding.bind(findChildViewById2);
            i = R.id.lots_empty;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.rv_lots;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.tab_finished))) != null) {
                    DonateAuctionLotsTabBinding bind2 = DonateAuctionLotsTabBinding.bind(findChildViewById);
                    i = R.id.tab_upcoming;
                    View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                    if (findChildViewById3 != null) {
                        return new DonateAuctionLotsDialogBinding((CustomCardView) rootView, bind, textView, recyclerView, bind2, DonateAuctionLotsTabBinding.bind(findChildViewById3));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
