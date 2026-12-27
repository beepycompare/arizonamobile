package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.elements.donate.presentation.views.DonateAuctionConfettiView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionPageBinding implements ViewBinding {
    public final DonateAuctionBidBlockBinding bidBlock;
    public final TextView bidsCount;
    public final DonateAuctionEmptyStateBinding bidsEmpty;
    public final LinearLayout bidsHeader;
    public final DonateAuctionLeaderCardBinding bidsLeader;
    public final CustomCardView bidsPanel;
    public final CustomCardView btnLotInfo;
    public final DonateAuctionLotsButtonBinding btnLots;
    public final DonateAuctionEmptyStateBinding lotAllFinished;
    public final LinearLayout lotBadges;
    public final FrameLayout lotBody;
    public final CustomCardView lotCard;
    public final DonateAuctionConfettiView lotConfetti;
    public final LinearLayout lotContent;
    public final DonateAuctionChipBinding lotCounterChip;
    public final ImageView lotImage;
    public final TextView lotLeaderId;
    public final TextView lotLeaderLabel;
    public final DonateAuctionChipBinding lotLeaderMeChip;
    public final TextView lotLeaderName;
    public final LinearLayout lotLeaderRow;
    public final TextView lotPrice;
    public final ImageView lotPriceCurrency;
    public final TextView lotPriceLabel;
    public final TextView lotPriceNote;
    public final DonateAuctionChipBinding lotStatusChip;
    public final TextView lotTitle;
    public final DonateAuctionResultBlockBinding resultBlock;
    private final LinearLayout rootView;
    public final RecyclerView rvBids;
    public final LinearLayout winnerHeader;

    private DonateAuctionPageBinding(LinearLayout rootView, DonateAuctionBidBlockBinding bidBlock, TextView bidsCount, DonateAuctionEmptyStateBinding bidsEmpty, LinearLayout bidsHeader, DonateAuctionLeaderCardBinding bidsLeader, CustomCardView bidsPanel, CustomCardView btnLotInfo, DonateAuctionLotsButtonBinding btnLots, DonateAuctionEmptyStateBinding lotAllFinished, LinearLayout lotBadges, FrameLayout lotBody, CustomCardView lotCard, DonateAuctionConfettiView lotConfetti, LinearLayout lotContent, DonateAuctionChipBinding lotCounterChip, ImageView lotImage, TextView lotLeaderId, TextView lotLeaderLabel, DonateAuctionChipBinding lotLeaderMeChip, TextView lotLeaderName, LinearLayout lotLeaderRow, TextView lotPrice, ImageView lotPriceCurrency, TextView lotPriceLabel, TextView lotPriceNote, DonateAuctionChipBinding lotStatusChip, TextView lotTitle, DonateAuctionResultBlockBinding resultBlock, RecyclerView rvBids, LinearLayout winnerHeader) {
        this.rootView = rootView;
        this.bidBlock = bidBlock;
        this.bidsCount = bidsCount;
        this.bidsEmpty = bidsEmpty;
        this.bidsHeader = bidsHeader;
        this.bidsLeader = bidsLeader;
        this.bidsPanel = bidsPanel;
        this.btnLotInfo = btnLotInfo;
        this.btnLots = btnLots;
        this.lotAllFinished = lotAllFinished;
        this.lotBadges = lotBadges;
        this.lotBody = lotBody;
        this.lotCard = lotCard;
        this.lotConfetti = lotConfetti;
        this.lotContent = lotContent;
        this.lotCounterChip = lotCounterChip;
        this.lotImage = lotImage;
        this.lotLeaderId = lotLeaderId;
        this.lotLeaderLabel = lotLeaderLabel;
        this.lotLeaderMeChip = lotLeaderMeChip;
        this.lotLeaderName = lotLeaderName;
        this.lotLeaderRow = lotLeaderRow;
        this.lotPrice = lotPrice;
        this.lotPriceCurrency = lotPriceCurrency;
        this.lotPriceLabel = lotPriceLabel;
        this.lotPriceNote = lotPriceNote;
        this.lotStatusChip = lotStatusChip;
        this.lotTitle = lotTitle;
        this.resultBlock = resultBlock;
        this.rvBids = rvBids;
        this.winnerHeader = winnerHeader;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionPageBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionPageBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_page, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionPageBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        View findChildViewById7;
        int i = R.id.bid_block;
        View findChildViewById8 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById8 != null) {
            DonateAuctionBidBlockBinding bind = DonateAuctionBidBlockBinding.bind(findChildViewById8);
            i = R.id.bids_count;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.bids_empty))) != null) {
                DonateAuctionEmptyStateBinding bind2 = DonateAuctionEmptyStateBinding.bind(findChildViewById);
                i = R.id.bids_header;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.bids_leader))) != null) {
                    DonateAuctionLeaderCardBinding bind3 = DonateAuctionLeaderCardBinding.bind(findChildViewById2);
                    i = R.id.bids_panel;
                    CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                    if (customCardView != null) {
                        i = R.id.btn_lot_info;
                        CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView2 != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.btn_lots))) != null) {
                            DonateAuctionLotsButtonBinding bind4 = DonateAuctionLotsButtonBinding.bind(findChildViewById3);
                            i = R.id.lot_all_finished;
                            View findChildViewById9 = ViewBindings.findChildViewById(rootView, i);
                            if (findChildViewById9 != null) {
                                DonateAuctionEmptyStateBinding bind5 = DonateAuctionEmptyStateBinding.bind(findChildViewById9);
                                i = R.id.lot_badges;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.lot_body;
                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (frameLayout != null) {
                                        i = R.id.lot_card;
                                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                                        if (customCardView3 != null) {
                                            i = R.id.lot_confetti;
                                            DonateAuctionConfettiView donateAuctionConfettiView = (DonateAuctionConfettiView) ViewBindings.findChildViewById(rootView, i);
                                            if (donateAuctionConfettiView != null) {
                                                i = R.id.lot_content;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout3 != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.lot_counter_chip))) != null) {
                                                    DonateAuctionChipBinding bind6 = DonateAuctionChipBinding.bind(findChildViewById4);
                                                    i = R.id.lot_image;
                                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (imageView != null) {
                                                        i = R.id.lot_leader_id;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView2 != null) {
                                                            i = R.id.lot_leader_label;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView3 != null && (findChildViewById5 = ViewBindings.findChildViewById(rootView, (i = R.id.lot_leader_me_chip))) != null) {
                                                                DonateAuctionChipBinding bind7 = DonateAuctionChipBinding.bind(findChildViewById5);
                                                                i = R.id.lot_leader_name;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.lot_leader_row;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (linearLayout4 != null) {
                                                                        i = R.id.lot_price;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.lot_price_currency;
                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (imageView2 != null) {
                                                                                i = R.id.lot_price_label;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.lot_price_note;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (textView7 != null && (findChildViewById6 = ViewBindings.findChildViewById(rootView, (i = R.id.lot_status_chip))) != null) {
                                                                                        DonateAuctionChipBinding bind8 = DonateAuctionChipBinding.bind(findChildViewById6);
                                                                                        i = R.id.lot_title;
                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView8 != null && (findChildViewById7 = ViewBindings.findChildViewById(rootView, (i = R.id.result_block))) != null) {
                                                                                            DonateAuctionResultBlockBinding bind9 = DonateAuctionResultBlockBinding.bind(findChildViewById7);
                                                                                            i = R.id.rv_bids;
                                                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (recyclerView != null) {
                                                                                                i = R.id.winner_header;
                                                                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (linearLayout5 != null) {
                                                                                                    return new DonateAuctionPageBinding((LinearLayout) rootView, bind, textView, bind2, linearLayout, bind3, customCardView, customCardView2, bind4, bind5, linearLayout2, frameLayout, customCardView3, donateAuctionConfettiView, linearLayout3, bind6, imageView, textView2, textView3, bind7, textView4, linearLayout4, textView5, imageView2, textView6, textView7, bind8, textView8, bind9, recyclerView, linearLayout5);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
