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
public final class DonateAuctionOverlayBinding implements ViewBinding {
    public final DonateAuctionConfirmDialogBinding auctionConfirmDialog;
    public final DonateAuctionInfoDialogBinding auctionInfoDialog;
    public final DonateAuctionLotsDialogBinding auctionLotsDialog;
    public final FrameLayout auctionModalRoot;
    public final CustomCardView auctionToast;
    public final ImageView auctionToastIcon;
    public final CustomCardView auctionToastIconBg;
    public final TextView auctionToastText;
    private final FrameLayout rootView;

    private DonateAuctionOverlayBinding(FrameLayout rootView, DonateAuctionConfirmDialogBinding auctionConfirmDialog, DonateAuctionInfoDialogBinding auctionInfoDialog, DonateAuctionLotsDialogBinding auctionLotsDialog, FrameLayout auctionModalRoot, CustomCardView auctionToast, ImageView auctionToastIcon, CustomCardView auctionToastIconBg, TextView auctionToastText) {
        this.rootView = rootView;
        this.auctionConfirmDialog = auctionConfirmDialog;
        this.auctionInfoDialog = auctionInfoDialog;
        this.auctionLotsDialog = auctionLotsDialog;
        this.auctionModalRoot = auctionModalRoot;
        this.auctionToast = auctionToast;
        this.auctionToastIcon = auctionToastIcon;
        this.auctionToastIconBg = auctionToastIconBg;
        this.auctionToastText = auctionToastText;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionOverlayBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionOverlayBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_overlay, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionOverlayBinding bind(View rootView) {
        int i = R.id.auction_confirm_dialog;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            DonateAuctionConfirmDialogBinding bind = DonateAuctionConfirmDialogBinding.bind(findChildViewById);
            i = R.id.auction_info_dialog;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById2 != null) {
                DonateAuctionInfoDialogBinding bind2 = DonateAuctionInfoDialogBinding.bind(findChildViewById2);
                i = R.id.auction_lots_dialog;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (findChildViewById3 != null) {
                    DonateAuctionLotsDialogBinding bind3 = DonateAuctionLotsDialogBinding.bind(findChildViewById3);
                    i = R.id.auction_modal_root;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.auction_toast;
                        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView != null) {
                            i = R.id.auction_toast_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.auction_toast_icon_bg;
                                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                                if (customCardView2 != null) {
                                    i = R.id.auction_toast_text;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        return new DonateAuctionOverlayBinding((FrameLayout) rootView, bind, bind2, bind3, frameLayout, customCardView, imageView, customCardView2, textView);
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
