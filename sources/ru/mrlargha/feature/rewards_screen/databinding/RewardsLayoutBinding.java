package ru.mrlargha.feature.rewards_screen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.R;
public final class RewardsLayoutBinding implements ViewBinding {
    public final LinearLayout actionButton;
    public final Guideline actionButtonTopLine;
    public final TextView actionButtonTxt;
    public final ConstraintLayout classicContent;
    public final TextView description;
    public final CustomCardView endDateContainer;
    public final TextView endDateText;
    public final ImageView exitButton;
    public final RewardsLayoutItemBinding firstItem;
    public final ConstraintLayout firstItemContainer;
    public final RewardsLayoutItemBinding firstLongItem;
    public final ConstraintLayout firstLongItemContainer;
    public final ImageView layoutBg;
    public final Guideline leftLine;
    public final RewardsPosterBinding poster;
    public final Guideline prizesSecondTopLine;
    public final Guideline prizesTopLine;
    public final ConstraintLayout rewardsLayout;
    public final Guideline rightLine;
    private final ConstraintLayout rootView;
    public final Guideline secondColumnPrizesLeftLine;
    public final RewardsLayoutItemBinding secondItem;
    public final ConstraintLayout secondItemContainer;
    public final RewardsLayoutItemBinding secondLongItem;
    public final ConstraintLayout secondLongItemContainer;
    public final TextView title;
    public final CustomCardView titleBadge;
    public final TextView titleBadgeText;
    public final ConstraintLayout titleContainer;
    public final Guideline topLine;

    private RewardsLayoutBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, Guideline guideline, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, CustomCardView customCardView, TextView textView3, ImageView imageView, RewardsLayoutItemBinding rewardsLayoutItemBinding, ConstraintLayout constraintLayout3, RewardsLayoutItemBinding rewardsLayoutItemBinding2, ConstraintLayout constraintLayout4, ImageView imageView2, Guideline guideline2, RewardsPosterBinding rewardsPosterBinding, Guideline guideline3, Guideline guideline4, ConstraintLayout constraintLayout5, Guideline guideline5, Guideline guideline6, RewardsLayoutItemBinding rewardsLayoutItemBinding3, ConstraintLayout constraintLayout6, RewardsLayoutItemBinding rewardsLayoutItemBinding4, ConstraintLayout constraintLayout7, TextView textView4, CustomCardView customCardView2, TextView textView5, ConstraintLayout constraintLayout8, Guideline guideline7) {
        this.rootView = constraintLayout;
        this.actionButton = linearLayout;
        this.actionButtonTopLine = guideline;
        this.actionButtonTxt = textView;
        this.classicContent = constraintLayout2;
        this.description = textView2;
        this.endDateContainer = customCardView;
        this.endDateText = textView3;
        this.exitButton = imageView;
        this.firstItem = rewardsLayoutItemBinding;
        this.firstItemContainer = constraintLayout3;
        this.firstLongItem = rewardsLayoutItemBinding2;
        this.firstLongItemContainer = constraintLayout4;
        this.layoutBg = imageView2;
        this.leftLine = guideline2;
        this.poster = rewardsPosterBinding;
        this.prizesSecondTopLine = guideline3;
        this.prizesTopLine = guideline4;
        this.rewardsLayout = constraintLayout5;
        this.rightLine = guideline5;
        this.secondColumnPrizesLeftLine = guideline6;
        this.secondItem = rewardsLayoutItemBinding3;
        this.secondItemContainer = constraintLayout6;
        this.secondLongItem = rewardsLayoutItemBinding4;
        this.secondLongItemContainer = constraintLayout7;
        this.title = textView4;
        this.titleBadge = customCardView2;
        this.titleBadgeText = textView5;
        this.titleContainer = constraintLayout8;
        this.topLine = guideline7;
    }

    @Override
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static RewardsLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RewardsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.rewards_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RewardsLayoutBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.action_button;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.action_button_top_line;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
            if (guideline != null) {
                i = R.id.action_button_txt;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.classic_content;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.description;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.end_date_container;
                            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView != null) {
                                i = R.id.end_date_text;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.exit_button;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.first_item))) != null) {
                                        RewardsLayoutItemBinding bind = RewardsLayoutItemBinding.bind(findChildViewById);
                                        i = R.id.first_item_container;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout2 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.first_long_item))) != null) {
                                            RewardsLayoutItemBinding bind2 = RewardsLayoutItemBinding.bind(findChildViewById2);
                                            i = R.id.first_long_item_container;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                            if (constraintLayout3 != null) {
                                                i = R.id.layout_bg;
                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView2 != null) {
                                                    i = R.id.left_line;
                                                    Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                    if (guideline2 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.poster))) != null) {
                                                        RewardsPosterBinding bind3 = RewardsPosterBinding.bind(findChildViewById3);
                                                        i = R.id.prizes_second_top_line;
                                                        Guideline guideline3 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                        if (guideline3 != null) {
                                                            i = R.id.prizes_top_line;
                                                            Guideline guideline4 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                            if (guideline4 != null) {
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) view;
                                                                i = R.id.right_line;
                                                                Guideline guideline5 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                if (guideline5 != null) {
                                                                    i = R.id.second_column_prizes_left_line;
                                                                    Guideline guideline6 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                    if (guideline6 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.second_item))) != null) {
                                                                        RewardsLayoutItemBinding bind4 = RewardsLayoutItemBinding.bind(findChildViewById4);
                                                                        i = R.id.second_item_container;
                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (constraintLayout5 != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.second_long_item))) != null) {
                                                                            RewardsLayoutItemBinding bind5 = RewardsLayoutItemBinding.bind(findChildViewById5);
                                                                            i = R.id.second_long_item_container;
                                                                            ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (constraintLayout6 != null) {
                                                                                i = R.id.title;
                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView4 != null) {
                                                                                    i = R.id.title_badge;
                                                                                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                    if (customCardView2 != null) {
                                                                                        i = R.id.title_badge_text;
                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView5 != null) {
                                                                                            i = R.id.title_container;
                                                                                            ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (constraintLayout7 != null) {
                                                                                                i = R.id.top_line;
                                                                                                Guideline guideline7 = (Guideline) ViewBindings.findChildViewById(view, i);
                                                                                                if (guideline7 != null) {
                                                                                                    return new RewardsLayoutBinding(constraintLayout4, linearLayout, guideline, textView, constraintLayout, textView2, customCardView, textView3, imageView, bind, constraintLayout2, bind2, constraintLayout3, imageView2, guideline2, bind3, guideline3, guideline4, constraintLayout4, guideline5, guideline6, bind4, constraintLayout5, bind5, constraintLayout6, textView4, customCardView2, textView5, constraintLayout7, guideline7);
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
