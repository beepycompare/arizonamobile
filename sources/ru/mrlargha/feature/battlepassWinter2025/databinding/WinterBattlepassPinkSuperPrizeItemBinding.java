package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkSuperPrizeItemBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView superPrizeAction;
    public final TextView superPrizeActionText;
    public final CustomCardView superPrizeCard;
    public final TextView superPrizeCount;
    public final CustomCardView superPrizeCountContainer;
    public final ImageView superPrizeIcon;
    public final ImageView superPrizeInfo;
    public final TextView superPrizeLabel;
    public final ImageView superPrizeLock;
    public final TextView superPrizeName;
    public final TextView superPrizeQuestion;
    public final LinearLayout superPrizeReceived;

    private WinterBattlepassPinkSuperPrizeItemBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, TextView textView2, CustomCardView customCardView3, ImageView imageView, ImageView imageView2, TextView textView3, ImageView imageView3, TextView textView4, TextView textView5, LinearLayout linearLayout) {
        this.rootView = frameLayout;
        this.superPrizeAction = customCardView;
        this.superPrizeActionText = textView;
        this.superPrizeCard = customCardView2;
        this.superPrizeCount = textView2;
        this.superPrizeCountContainer = customCardView3;
        this.superPrizeIcon = imageView;
        this.superPrizeInfo = imageView2;
        this.superPrizeLabel = textView3;
        this.superPrizeLock = imageView3;
        this.superPrizeName = textView4;
        this.superPrizeQuestion = textView5;
        this.superPrizeReceived = linearLayout;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkSuperPrizeItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkSuperPrizeItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_super_prize_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkSuperPrizeItemBinding bind(View view) {
        int i = R.id.super_prize_action;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.super_prize_action_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.super_prize_card;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.super_prize_count;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.super_prize_count_container;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null) {
                            i = R.id.super_prize_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.super_prize_info;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.super_prize_label;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.super_prize_lock;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.super_prize_name;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.super_prize_question;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.super_prize_received;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout != null) {
                                                        return new WinterBattlepassPinkSuperPrizeItemBinding((FrameLayout) view, customCardView, textView, customCardView2, textView2, customCardView3, imageView, imageView2, textView3, imageView3, textView4, textView5, linearLayout);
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
