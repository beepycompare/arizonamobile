package com.arizonagames.feature.arizona.newyeargifts.databinding;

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
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsStatsDialogBinding implements ViewBinding {
    public final NewYearGiftsCloseButtonBinding btnBack;
    public final CustomCardView btnReset;
    public final NewYearGiftsMoneyRowBinding earned;
    public final NewYearGiftsMoneyRowBinding earnedTotal;
    public final LinearLayout emptyState;
    public final NewYearGiftsGiftTitleBinding giftTitle;
    public final ImageView ivBestPrize;
    public final ImageView ivGift;
    public final View overlay;
    private final FrameLayout rootView;
    public final RecyclerView rvGifts;
    public final RecyclerView rvPrizes;
    public final TextView tvBestPrize;
    public final TextView tvDetailsLoading;
    public final TextView tvOpenedGifts;
    public final TextView tvPrizesCount;
    public final TextView tvReceivedPrizes;

    private NewYearGiftsStatsDialogBinding(FrameLayout frameLayout, NewYearGiftsCloseButtonBinding newYearGiftsCloseButtonBinding, CustomCardView customCardView, NewYearGiftsMoneyRowBinding newYearGiftsMoneyRowBinding, NewYearGiftsMoneyRowBinding newYearGiftsMoneyRowBinding2, LinearLayout linearLayout, NewYearGiftsGiftTitleBinding newYearGiftsGiftTitleBinding, ImageView imageView, ImageView imageView2, View view, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = frameLayout;
        this.btnBack = newYearGiftsCloseButtonBinding;
        this.btnReset = customCardView;
        this.earned = newYearGiftsMoneyRowBinding;
        this.earnedTotal = newYearGiftsMoneyRowBinding2;
        this.emptyState = linearLayout;
        this.giftTitle = newYearGiftsGiftTitleBinding;
        this.ivBestPrize = imageView;
        this.ivGift = imageView2;
        this.overlay = view;
        this.rvGifts = recyclerView;
        this.rvPrizes = recyclerView2;
        this.tvBestPrize = textView;
        this.tvDetailsLoading = textView2;
        this.tvOpenedGifts = textView3;
        this.tvPrizesCount = textView4;
        this.tvReceivedPrizes = textView5;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsStatsDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsStatsDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_stats_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsStatsDialogBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.btn_back;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null) {
            NewYearGiftsCloseButtonBinding bind = NewYearGiftsCloseButtonBinding.bind(findChildViewById4);
            i = R.id.btn_reset;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.earned))) != null) {
                NewYearGiftsMoneyRowBinding bind2 = NewYearGiftsMoneyRowBinding.bind(findChildViewById);
                i = R.id.earned_total;
                View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById5 != null) {
                    NewYearGiftsMoneyRowBinding bind3 = NewYearGiftsMoneyRowBinding.bind(findChildViewById5);
                    i = R.id.empty_state;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.gift_title))) != null) {
                        NewYearGiftsGiftTitleBinding bind4 = NewYearGiftsGiftTitleBinding.bind(findChildViewById2);
                        i = R.id.iv_best_prize;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.iv_gift;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.overlay))) != null) {
                                i = R.id.rv_gifts;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView != null) {
                                    i = R.id.rv_prizes;
                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                    if (recyclerView2 != null) {
                                        i = R.id.tv_best_prize;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.tv_details_loading;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_opened_gifts;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_prizes_count;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_received_prizes;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null) {
                                                            return new NewYearGiftsStatsDialogBinding((FrameLayout) view, bind, customCardView, bind2, bind3, linearLayout, bind4, imageView, imageView2, findChildViewById3, recyclerView, recyclerView2, textView, textView2, textView3, textView4, textView5);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
