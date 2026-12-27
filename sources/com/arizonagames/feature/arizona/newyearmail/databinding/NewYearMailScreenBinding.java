package com.arizonagames.feature.arizona.newyearmail.databinding;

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
import com.arizonagames.feature.arizona.newyearmail.R;
import com.arizonagames.feature.arizona.newyearmail.ui.MailSnowView;
import com.arizonagames.feature.arizona.newyearmail.ui.MailTileStripView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailScreenBinding implements ViewBinding {
    public final NewYearMailSquareButtonBinding btnClose;
    public final NewYearMailSquareButtonBinding btnInfo;
    public final CustomCardView btnTakeAll;
    public final CustomCardView cardNewBadge;
    public final CustomCardView cardTakeAllCount;
    public final NewYearMailEmptyPageBinding emptyPage;
    public final CustomCardView filters;
    public final MailTileStripView garland;
    public final ImageView ivFolds;
    public final ImageView ivTitle;
    public final NewYearMailLetterPageBinding letterPage;
    public final LinearLayout listEmpty;
    public final CustomCardView listFade;
    public final FrameLayout newYearMailRoot;
    public final CustomCardView panelLetters;
    public final CustomCardView panelPaper;
    private final FrameLayout rootView;
    public final RecyclerView rvLetters;
    public final MailSnowView snow;
    public final CustomCardView storageFill;
    public final NewYearMailFilterTabBinding tabAll;
    public final NewYearMailFilterTabBinding tabNew;
    public final NewYearMailFilterTabBinding tabSoon;
    public final TextView tvFilterEmpty;
    public final TextView tvNewBadge;
    public final TextView tvStorage;
    public final TextView tvSubtitle;
    public final TextView tvTakeAll;
    public final TextView tvTakeAllCount;

    private NewYearMailScreenBinding(FrameLayout frameLayout, NewYearMailSquareButtonBinding newYearMailSquareButtonBinding, NewYearMailSquareButtonBinding newYearMailSquareButtonBinding2, CustomCardView customCardView, CustomCardView customCardView2, CustomCardView customCardView3, NewYearMailEmptyPageBinding newYearMailEmptyPageBinding, CustomCardView customCardView4, MailTileStripView mailTileStripView, ImageView imageView, ImageView imageView2, NewYearMailLetterPageBinding newYearMailLetterPageBinding, LinearLayout linearLayout, CustomCardView customCardView5, FrameLayout frameLayout2, CustomCardView customCardView6, CustomCardView customCardView7, RecyclerView recyclerView, MailSnowView mailSnowView, CustomCardView customCardView8, NewYearMailFilterTabBinding newYearMailFilterTabBinding, NewYearMailFilterTabBinding newYearMailFilterTabBinding2, NewYearMailFilterTabBinding newYearMailFilterTabBinding3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = frameLayout;
        this.btnClose = newYearMailSquareButtonBinding;
        this.btnInfo = newYearMailSquareButtonBinding2;
        this.btnTakeAll = customCardView;
        this.cardNewBadge = customCardView2;
        this.cardTakeAllCount = customCardView3;
        this.emptyPage = newYearMailEmptyPageBinding;
        this.filters = customCardView4;
        this.garland = mailTileStripView;
        this.ivFolds = imageView;
        this.ivTitle = imageView2;
        this.letterPage = newYearMailLetterPageBinding;
        this.listEmpty = linearLayout;
        this.listFade = customCardView5;
        this.newYearMailRoot = frameLayout2;
        this.panelLetters = customCardView6;
        this.panelPaper = customCardView7;
        this.rvLetters = recyclerView;
        this.snow = mailSnowView;
        this.storageFill = customCardView8;
        this.tabAll = newYearMailFilterTabBinding;
        this.tabNew = newYearMailFilterTabBinding2;
        this.tabSoon = newYearMailFilterTabBinding3;
        this.tvFilterEmpty = textView;
        this.tvNewBadge = textView2;
        this.tvStorage = textView3;
        this.tvSubtitle = textView4;
        this.tvTakeAll = textView5;
        this.tvTakeAllCount = textView6;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearMailScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.btn_close;
        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById4 != null) {
            NewYearMailSquareButtonBinding bind = NewYearMailSquareButtonBinding.bind(findChildViewById4);
            i = R.id.btn_info;
            View findChildViewById5 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById5 != null) {
                NewYearMailSquareButtonBinding bind2 = NewYearMailSquareButtonBinding.bind(findChildViewById5);
                i = R.id.btn_take_all;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView != null) {
                    i = R.id.card_new_badge;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView2 != null) {
                        i = R.id.card_take_all_count;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.empty_page))) != null) {
                            NewYearMailEmptyPageBinding bind3 = NewYearMailEmptyPageBinding.bind(findChildViewById);
                            i = R.id.filters;
                            CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView4 != null) {
                                i = R.id.garland;
                                MailTileStripView mailTileStripView = (MailTileStripView) ViewBindings.findChildViewById(view, i);
                                if (mailTileStripView != null) {
                                    i = R.id.iv_folds;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.iv_title;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.letter_page))) != null) {
                                            NewYearMailLetterPageBinding bind4 = NewYearMailLetterPageBinding.bind(findChildViewById2);
                                            i = R.id.list_empty;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout != null) {
                                                i = R.id.list_fade;
                                                CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                if (customCardView5 != null) {
                                                    FrameLayout frameLayout = (FrameLayout) view;
                                                    i = R.id.panel_letters;
                                                    CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                    if (customCardView6 != null) {
                                                        i = R.id.panel_paper;
                                                        CustomCardView customCardView7 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                        if (customCardView7 != null) {
                                                            i = R.id.rv_letters;
                                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                            if (recyclerView != null) {
                                                                i = R.id.snow;
                                                                MailSnowView mailSnowView = (MailSnowView) ViewBindings.findChildViewById(view, i);
                                                                if (mailSnowView != null) {
                                                                    i = R.id.storage_fill;
                                                                    CustomCardView customCardView8 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                    if (customCardView8 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.tab_all))) != null) {
                                                                        NewYearMailFilterTabBinding bind5 = NewYearMailFilterTabBinding.bind(findChildViewById3);
                                                                        i = R.id.tab_new;
                                                                        View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                                                        if (findChildViewById6 != null) {
                                                                            NewYearMailFilterTabBinding bind6 = NewYearMailFilterTabBinding.bind(findChildViewById6);
                                                                            i = R.id.tab_soon;
                                                                            View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                                                            if (findChildViewById7 != null) {
                                                                                NewYearMailFilterTabBinding bind7 = NewYearMailFilterTabBinding.bind(findChildViewById7);
                                                                                i = R.id.tv_filter_empty;
                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView != null) {
                                                                                    i = R.id.tv_new_badge;
                                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView2 != null) {
                                                                                        i = R.id.tv_storage;
                                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView3 != null) {
                                                                                            i = R.id.tv_subtitle;
                                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView4 != null) {
                                                                                                i = R.id.tv_take_all;
                                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView5 != null) {
                                                                                                    i = R.id.tv_take_all_count;
                                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView6 != null) {
                                                                                                        return new NewYearMailScreenBinding(frameLayout, bind, bind2, customCardView, customCardView2, customCardView3, bind3, customCardView4, mailTileStripView, imageView, imageView2, bind4, linearLayout, customCardView5, frameLayout, customCardView6, customCardView7, recyclerView, mailSnowView, customCardView8, bind5, bind6, bind7, textView, textView2, textView3, textView4, textView5, textView6);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
