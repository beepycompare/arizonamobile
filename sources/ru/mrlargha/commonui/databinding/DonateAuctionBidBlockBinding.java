package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.elements.keyboard.customKeyboard.KeyboardEditText;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionBidBlockBinding implements ViewBinding {
    public final ImageView balanceCurrency;
    public final TextView balanceValue;
    public final CustomCardView bidBlockCard;
    public final KeyboardEditText bidInput;
    public final CustomCardView bidInputCard;
    public final ImageView bidInputCurrency;
    public final CustomCardView btnMakeBid;
    public final ImageView btnMakeBidIcon;
    public final ProgressBar btnMakeBidProgress;
    public final TextView btnMakeBidText;
    public final ImageView minBidCurrency;
    public final TextView minBidValue;
    private final CustomCardView rootView;
    public final DonateAuctionStepChipBinding stepFive;
    public final DonateAuctionStepChipBinding stepOne;
    public final DonateAuctionStepChipBinding stepTen;
    public final DonateAuctionChipBinding timerExtendChip;
    public final ImageView timerIcon;
    public final TextView timerLabel;
    public final TextView timerValue;

    private DonateAuctionBidBlockBinding(CustomCardView rootView, ImageView balanceCurrency, TextView balanceValue, CustomCardView bidBlockCard, KeyboardEditText bidInput, CustomCardView bidInputCard, ImageView bidInputCurrency, CustomCardView btnMakeBid, ImageView btnMakeBidIcon, ProgressBar btnMakeBidProgress, TextView btnMakeBidText, ImageView minBidCurrency, TextView minBidValue, DonateAuctionStepChipBinding stepFive, DonateAuctionStepChipBinding stepOne, DonateAuctionStepChipBinding stepTen, DonateAuctionChipBinding timerExtendChip, ImageView timerIcon, TextView timerLabel, TextView timerValue) {
        this.rootView = rootView;
        this.balanceCurrency = balanceCurrency;
        this.balanceValue = balanceValue;
        this.bidBlockCard = bidBlockCard;
        this.bidInput = bidInput;
        this.bidInputCard = bidInputCard;
        this.bidInputCurrency = bidInputCurrency;
        this.btnMakeBid = btnMakeBid;
        this.btnMakeBidIcon = btnMakeBidIcon;
        this.btnMakeBidProgress = btnMakeBidProgress;
        this.btnMakeBidText = btnMakeBidText;
        this.minBidCurrency = minBidCurrency;
        this.minBidValue = minBidValue;
        this.stepFive = stepFive;
        this.stepOne = stepOne;
        this.stepTen = stepTen;
        this.timerExtendChip = timerExtendChip;
        this.timerIcon = timerIcon;
        this.timerLabel = timerLabel;
        this.timerValue = timerValue;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionBidBlockBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionBidBlockBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_bid_block, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionBidBlockBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.balance_currency;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.balance_value;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                CustomCardView customCardView = (CustomCardView) rootView;
                i = R.id.bid_input;
                KeyboardEditText keyboardEditText = (KeyboardEditText) ViewBindings.findChildViewById(rootView, i);
                if (keyboardEditText != null) {
                    i = R.id.bid_input_card;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                    if (customCardView2 != null) {
                        i = R.id.bid_input_currency;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.btn_make_bid;
                            CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                            if (customCardView3 != null) {
                                i = R.id.btn_make_bid_icon;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView3 != null) {
                                    i = R.id.btn_make_bid_progress;
                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                    if (progressBar != null) {
                                        i = R.id.btn_make_bid_text;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.min_bid_currency;
                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView4 != null) {
                                                i = R.id.min_bid_value;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.step_five))) != null) {
                                                    DonateAuctionStepChipBinding bind = DonateAuctionStepChipBinding.bind(findChildViewById);
                                                    i = R.id.step_one;
                                                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
                                                    if (findChildViewById2 != null) {
                                                        DonateAuctionStepChipBinding bind2 = DonateAuctionStepChipBinding.bind(findChildViewById2);
                                                        i = R.id.step_ten;
                                                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                                                        if (findChildViewById3 != null) {
                                                            DonateAuctionStepChipBinding bind3 = DonateAuctionStepChipBinding.bind(findChildViewById3);
                                                            i = R.id.timer_extend_chip;
                                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                                                            if (findChildViewById4 != null) {
                                                                DonateAuctionChipBinding bind4 = DonateAuctionChipBinding.bind(findChildViewById4);
                                                                i = R.id.timer_icon;
                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                if (imageView5 != null) {
                                                                    i = R.id.timer_label;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.timer_value;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView5 != null) {
                                                                            return new DonateAuctionBidBlockBinding(customCardView, imageView, textView, customCardView, keyboardEditText, customCardView2, imageView2, customCardView3, imageView3, progressBar, textView2, imageView4, textView3, bind, bind2, bind3, bind4, imageView5, textView4, textView5);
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
