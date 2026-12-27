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
public final class DonateAuctionLotItemBinding implements ViewBinding {
    public final CustomCardView lotItemCard;
    public final DonateAuctionChipBinding lotItemChip;
    public final ImageView lotItemImage;
    public final TextView lotItemName;
    public final DonateAuctionLotItemRowBinding lotItemRowFirst;
    public final DonateAuctionLotItemRowBinding lotItemRowSecond;
    public final DonateAuctionLotItemRowBinding lotItemRowThird;
    private final FrameLayout rootView;

    private DonateAuctionLotItemBinding(FrameLayout rootView, CustomCardView lotItemCard, DonateAuctionChipBinding lotItemChip, ImageView lotItemImage, TextView lotItemName, DonateAuctionLotItemRowBinding lotItemRowFirst, DonateAuctionLotItemRowBinding lotItemRowSecond, DonateAuctionLotItemRowBinding lotItemRowThird) {
        this.rootView = rootView;
        this.lotItemCard = lotItemCard;
        this.lotItemChip = lotItemChip;
        this.lotItemImage = lotItemImage;
        this.lotItemName = lotItemName;
        this.lotItemRowFirst = lotItemRowFirst;
        this.lotItemRowSecond = lotItemRowSecond;
        this.lotItemRowThird = lotItemRowThird;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLotItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLotItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_lot_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLotItemBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.lot_item_card;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.lot_item_chip))) != null) {
            DonateAuctionChipBinding bind = DonateAuctionChipBinding.bind(findChildViewById);
            i = R.id.lot_item_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.lot_item_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.lot_item_row_first))) != null) {
                    DonateAuctionLotItemRowBinding bind2 = DonateAuctionLotItemRowBinding.bind(findChildViewById2);
                    i = R.id.lot_item_row_second;
                    View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                    if (findChildViewById3 != null) {
                        DonateAuctionLotItemRowBinding bind3 = DonateAuctionLotItemRowBinding.bind(findChildViewById3);
                        i = R.id.lot_item_row_third;
                        View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                        if (findChildViewById4 != null) {
                            return new DonateAuctionLotItemBinding((FrameLayout) rootView, customCardView, bind, imageView, textView, bind2, bind3, DonateAuctionLotItemRowBinding.bind(findChildViewById4));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
