package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import com.arizonagames.feature.arizona.newyearmail.ui.MailCandyButton;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailLetterPageBinding implements ViewBinding {
    public final MailCandyButton btnTake;
    public final CustomCardView cardAvatar;
    public final CustomCardView cardRare;
    public final CustomCardView cardReward;
    public final CustomCardView cardRewardCount;
    public final CustomCardView cardTimer;
    public final ImageView ivPostmark;
    public final ImageView ivRewardQuestion;
    public final ImageView ivTimer;
    public final CustomCardView rewardBand;
    private final FrameLayout rootView;
    public final TextView tvAvatar;
    public final TextView tvRewardCount;
    public final TextView tvRewardDesc;
    public final TextView tvRewardTitle;
    public final TextView tvSender;
    public final TextView tvSignature;
    public final TextView tvTake;
    public final TextView tvTeam;
    public final TextView tvText;
    public final TextView tvTimer;
    public final TextView tvTitle;

    private NewYearMailLetterPageBinding(FrameLayout frameLayout, MailCandyButton mailCandyButton, CustomCardView customCardView, CustomCardView customCardView2, CustomCardView customCardView3, CustomCardView customCardView4, CustomCardView customCardView5, ImageView imageView, ImageView imageView2, ImageView imageView3, CustomCardView customCardView6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11) {
        this.rootView = frameLayout;
        this.btnTake = mailCandyButton;
        this.cardAvatar = customCardView;
        this.cardRare = customCardView2;
        this.cardReward = customCardView3;
        this.cardRewardCount = customCardView4;
        this.cardTimer = customCardView5;
        this.ivPostmark = imageView;
        this.ivRewardQuestion = imageView2;
        this.ivTimer = imageView3;
        this.rewardBand = customCardView6;
        this.tvAvatar = textView;
        this.tvRewardCount = textView2;
        this.tvRewardDesc = textView3;
        this.tvRewardTitle = textView4;
        this.tvSender = textView5;
        this.tvSignature = textView6;
        this.tvTake = textView7;
        this.tvTeam = textView8;
        this.tvText = textView9;
        this.tvTimer = textView10;
        this.tvTitle = textView11;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NewYearMailLetterPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailLetterPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_letter_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailLetterPageBinding bind(View view) {
        int i = R.id.btn_take;
        MailCandyButton mailCandyButton = (MailCandyButton) ViewBindings.findChildViewById(view, i);
        if (mailCandyButton != null) {
            i = R.id.card_avatar;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.card_rare;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.card_reward;
                    CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView3 != null) {
                        i = R.id.card_reward_count;
                        CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView4 != null) {
                            i = R.id.card_timer;
                            CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView5 != null) {
                                i = R.id.iv_postmark;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.iv_reward_question;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView2 != null) {
                                        i = R.id.iv_timer;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView3 != null) {
                                            i = R.id.reward_band;
                                            CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                            if (customCardView6 != null) {
                                                i = R.id.tv_avatar;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.tv_reward_count;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.tv_reward_desc;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.tv_reward_title;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null) {
                                                                i = R.id.tv_sender;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tv_signature;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.tv_take;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.tv_team;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.tv_text;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.tv_timer;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.tv_title;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView11 != null) {
                                                                                            return new NewYearMailLetterPageBinding((FrameLayout) view, mailCandyButton, customCardView, customCardView2, customCardView3, customCardView4, customCardView5, imageView, imageView2, imageView3, customCardView6, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
