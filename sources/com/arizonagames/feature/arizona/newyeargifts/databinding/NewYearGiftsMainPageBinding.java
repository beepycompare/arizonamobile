package com.arizonagames.feature.arizona.newyeargifts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyeargifts.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearGiftsMainPageBinding implements ViewBinding {
    public final NewYearGiftsRedButtonBinding btnOpenGift;
    public final View canWinDim;
    public final FrameLayout canWinHeader;
    public final CustomCardView canWinSheet;
    public final NewYearGiftsGiftTitleBinding giftTitle;
    public final ImageView ivCanWinArrow;
    public final ImageView ivGift;
    public final CustomCardView leftCountContainer;
    private final FrameLayout rootView;
    public final RecyclerView rvCanWin;
    public final RecyclerView rvMainPrizes;
    public final RecyclerView rvSimilarGifts;
    public final TextView tvLeftCount;

    private NewYearGiftsMainPageBinding(FrameLayout frameLayout, NewYearGiftsRedButtonBinding newYearGiftsRedButtonBinding, View view, FrameLayout frameLayout2, CustomCardView customCardView, NewYearGiftsGiftTitleBinding newYearGiftsGiftTitleBinding, ImageView imageView, ImageView imageView2, CustomCardView customCardView2, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, TextView textView) {
        this.rootView = frameLayout;
        this.btnOpenGift = newYearGiftsRedButtonBinding;
        this.canWinDim = view;
        this.canWinHeader = frameLayout2;
        this.canWinSheet = customCardView;
        this.giftTitle = newYearGiftsGiftTitleBinding;
        this.ivCanWinArrow = imageView;
        this.ivGift = imageView2;
        this.leftCountContainer = customCardView2;
        this.rvCanWin = recyclerView;
        this.rvMainPrizes = recyclerView2;
        this.rvSimilarGifts = recyclerView3;
        this.tvLeftCount = textView;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearGiftsMainPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearGiftsMainPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_gifts_main_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearGiftsMainPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.btn_open_gift;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            NewYearGiftsRedButtonBinding bind = NewYearGiftsRedButtonBinding.bind(findChildViewById2);
            i = R.id.can_win_dim;
            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById3 != null) {
                i = R.id.can_win_header;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.can_win_sheet;
                    CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.gift_title))) != null) {
                        NewYearGiftsGiftTitleBinding bind2 = NewYearGiftsGiftTitleBinding.bind(findChildViewById);
                        i = R.id.iv_can_win_arrow;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView != null) {
                            i = R.id.iv_gift;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.left_count_container;
                                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView2 != null) {
                                    i = R.id.rv_can_win;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                    if (recyclerView != null) {
                                        i = R.id.rv_main_prizes;
                                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                        if (recyclerView2 != null) {
                                            i = R.id.rv_similar_gifts;
                                            RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                            if (recyclerView3 != null) {
                                                i = R.id.tv_left_count;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    return new NewYearGiftsMainPageBinding((FrameLayout) view, bind, findChildViewById3, frameLayout, customCardView, bind2, imageView, imageView2, customCardView2, recyclerView, recyclerView2, recyclerView3, textView);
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
