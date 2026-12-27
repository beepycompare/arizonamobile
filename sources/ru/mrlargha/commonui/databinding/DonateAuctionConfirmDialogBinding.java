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
public final class DonateAuctionConfirmDialogBinding implements ViewBinding {
    public final CustomCardView confirmAccept;
    public final CustomCardView confirmCancel;
    public final DonateAuctionDialogCloseBinding confirmClose;
    public final ImageView confirmLotImage;
    public final TextView confirmLotMeta;
    public final TextView confirmLotName;
    public final DonateAuctionAmountRowBinding confirmRowAfter;
    public final DonateAuctionAmountRowBinding confirmRowAvailable;
    public final DonateAuctionAmountRowBinding confirmRowBid;
    public final DonateAuctionAmountRowBinding confirmRowCurrent;
    public final TextView confirmWarning;
    private final CustomCardView rootView;

    private DonateAuctionConfirmDialogBinding(CustomCardView rootView, CustomCardView confirmAccept, CustomCardView confirmCancel, DonateAuctionDialogCloseBinding confirmClose, ImageView confirmLotImage, TextView confirmLotMeta, TextView confirmLotName, DonateAuctionAmountRowBinding confirmRowAfter, DonateAuctionAmountRowBinding confirmRowAvailable, DonateAuctionAmountRowBinding confirmRowBid, DonateAuctionAmountRowBinding confirmRowCurrent, TextView confirmWarning) {
        this.rootView = rootView;
        this.confirmAccept = confirmAccept;
        this.confirmCancel = confirmCancel;
        this.confirmClose = confirmClose;
        this.confirmLotImage = confirmLotImage;
        this.confirmLotMeta = confirmLotMeta;
        this.confirmLotName = confirmLotName;
        this.confirmRowAfter = confirmRowAfter;
        this.confirmRowAvailable = confirmRowAvailable;
        this.confirmRowBid = confirmRowBid;
        this.confirmRowCurrent = confirmRowCurrent;
        this.confirmWarning = confirmWarning;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionConfirmDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionConfirmDialogBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_confirm_dialog, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionConfirmDialogBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.confirm_accept;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.confirm_cancel;
            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
            if (customCardView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.confirm_close))) != null) {
                DonateAuctionDialogCloseBinding bind = DonateAuctionDialogCloseBinding.bind(findChildViewById);
                i = R.id.confirm_lot_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.confirm_lot_meta;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.confirm_lot_name;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.confirm_row_after))) != null) {
                            DonateAuctionAmountRowBinding bind2 = DonateAuctionAmountRowBinding.bind(findChildViewById2);
                            i = R.id.confirm_row_available;
                            View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                            if (findChildViewById3 != null) {
                                DonateAuctionAmountRowBinding bind3 = DonateAuctionAmountRowBinding.bind(findChildViewById3);
                                i = R.id.confirm_row_bid;
                                View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                                if (findChildViewById4 != null) {
                                    DonateAuctionAmountRowBinding bind4 = DonateAuctionAmountRowBinding.bind(findChildViewById4);
                                    i = R.id.confirm_row_current;
                                    View findChildViewById5 = ViewBindings.findChildViewById(rootView, i);
                                    if (findChildViewById5 != null) {
                                        DonateAuctionAmountRowBinding bind5 = DonateAuctionAmountRowBinding.bind(findChildViewById5);
                                        i = R.id.confirm_warning;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            return new DonateAuctionConfirmDialogBinding((CustomCardView) rootView, customCardView, customCardView2, bind, imageView, textView, textView2, bind2, bind3, bind4, bind5, textView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
