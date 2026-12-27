package com.arizonagames.feature.minigames.blueprint.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.blueprint.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class BlueprintOfficeBinding implements ViewBinding {
    public final ImageView officeBackground;
    public final FrameLayout officeBoard;
    public final CustomCardView officeBtnClose;
    public final LinearLayout officeDraftsContainer;
    public final TextView officeDraftsText;
    public final LinearLayout officeExperienceContainer;
    public final TextView officeExperienceText;
    public final FrameLayout officeFragmentFive;
    public final FrameLayout officeFragmentFour;
    public final ImageView officeFragmentImageFive;
    public final ImageView officeFragmentImageFour;
    public final ImageView officeFragmentImageOne;
    public final ImageView officeFragmentImageSix;
    public final ImageView officeFragmentImageThree;
    public final ImageView officeFragmentImageTwo;
    public final FrameLayout officeFragmentOne;
    public final FrameLayout officeFragmentSix;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetFive;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetFour;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetOne;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetSix;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetThree;
    public final BlueprintOfficeFragmentTargetBinding officeFragmentTargetTwo;
    public final FrameLayout officeFragmentThree;
    public final FrameLayout officeFragmentTwo;
    public final ImageView officeGridOverlay;
    public final LinearLayout officeHeader;
    public final TextView officeInfoMessage;
    public final CustomCardView officeInfoPanel;
    public final LinearLayout officeMoneyContainer;
    public final TextView officeMoneyText;
    public final CustomCardView officeRewardsPanel;
    public final FrameLayout officeRoot;
    public final TextView officeSubtitle;
    public final TextView officeTitle;
    private final FrameLayout rootView;

    private BlueprintOfficeBinding(FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, CustomCardView customCardView, LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2, FrameLayout frameLayout3, FrameLayout frameLayout4, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, FrameLayout frameLayout5, FrameLayout frameLayout6, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding2, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding3, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding4, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding5, BlueprintOfficeFragmentTargetBinding blueprintOfficeFragmentTargetBinding6, FrameLayout frameLayout7, FrameLayout frameLayout8, ImageView imageView8, LinearLayout linearLayout3, TextView textView3, CustomCardView customCardView2, LinearLayout linearLayout4, TextView textView4, CustomCardView customCardView3, FrameLayout frameLayout9, TextView textView5, TextView textView6) {
        this.rootView = frameLayout;
        this.officeBackground = imageView;
        this.officeBoard = frameLayout2;
        this.officeBtnClose = customCardView;
        this.officeDraftsContainer = linearLayout;
        this.officeDraftsText = textView;
        this.officeExperienceContainer = linearLayout2;
        this.officeExperienceText = textView2;
        this.officeFragmentFive = frameLayout3;
        this.officeFragmentFour = frameLayout4;
        this.officeFragmentImageFive = imageView2;
        this.officeFragmentImageFour = imageView3;
        this.officeFragmentImageOne = imageView4;
        this.officeFragmentImageSix = imageView5;
        this.officeFragmentImageThree = imageView6;
        this.officeFragmentImageTwo = imageView7;
        this.officeFragmentOne = frameLayout5;
        this.officeFragmentSix = frameLayout6;
        this.officeFragmentTargetFive = blueprintOfficeFragmentTargetBinding;
        this.officeFragmentTargetFour = blueprintOfficeFragmentTargetBinding2;
        this.officeFragmentTargetOne = blueprintOfficeFragmentTargetBinding3;
        this.officeFragmentTargetSix = blueprintOfficeFragmentTargetBinding4;
        this.officeFragmentTargetThree = blueprintOfficeFragmentTargetBinding5;
        this.officeFragmentTargetTwo = blueprintOfficeFragmentTargetBinding6;
        this.officeFragmentThree = frameLayout7;
        this.officeFragmentTwo = frameLayout8;
        this.officeGridOverlay = imageView8;
        this.officeHeader = linearLayout3;
        this.officeInfoMessage = textView3;
        this.officeInfoPanel = customCardView2;
        this.officeMoneyContainer = linearLayout4;
        this.officeMoneyText = textView4;
        this.officeRewardsPanel = customCardView3;
        this.officeRoot = frameLayout9;
        this.officeSubtitle = textView5;
        this.officeTitle = textView6;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BlueprintOfficeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BlueprintOfficeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.blueprint_office, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BlueprintOfficeBinding bind(View view) {
        View findChildViewById;
        int i = R.id.office_background;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.office_board;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.office_btn_close;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView != null) {
                    i = R.id.office_drafts_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.office_drafts_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.office_experience_container;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.office_experience_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.office_fragment_five;
                                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                    if (frameLayout2 != null) {
                                        i = R.id.office_fragment_four;
                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout3 != null) {
                                            i = R.id.office_fragment_image_five;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.office_fragment_image_four;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView3 != null) {
                                                    i = R.id.office_fragment_image_one;
                                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView4 != null) {
                                                        i = R.id.office_fragment_image_six;
                                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView5 != null) {
                                                            i = R.id.office_fragment_image_three;
                                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView6 != null) {
                                                                i = R.id.office_fragment_image_two;
                                                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView7 != null) {
                                                                    i = R.id.office_fragment_one;
                                                                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (frameLayout4 != null) {
                                                                        i = R.id.office_fragment_six;
                                                                        FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (frameLayout5 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.office_fragment_target_five))) != null) {
                                                                            BlueprintOfficeFragmentTargetBinding bind = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById);
                                                                            i = R.id.office_fragment_target_four;
                                                                            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                                                                            if (findChildViewById2 != null) {
                                                                                BlueprintOfficeFragmentTargetBinding bind2 = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById2);
                                                                                i = R.id.office_fragment_target_one;
                                                                                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                                                                                if (findChildViewById3 != null) {
                                                                                    BlueprintOfficeFragmentTargetBinding bind3 = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById3);
                                                                                    i = R.id.office_fragment_target_six;
                                                                                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                                                                                    if (findChildViewById4 != null) {
                                                                                        BlueprintOfficeFragmentTargetBinding bind4 = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById4);
                                                                                        i = R.id.office_fragment_target_three;
                                                                                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                                                                                        if (findChildViewById5 != null) {
                                                                                            BlueprintOfficeFragmentTargetBinding bind5 = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById5);
                                                                                            i = R.id.office_fragment_target_two;
                                                                                            View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                                                                            if (findChildViewById6 != null) {
                                                                                                BlueprintOfficeFragmentTargetBinding bind6 = BlueprintOfficeFragmentTargetBinding.bind(findChildViewById6);
                                                                                                i = R.id.office_fragment_three;
                                                                                                FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (frameLayout6 != null) {
                                                                                                    i = R.id.office_fragment_two;
                                                                                                    FrameLayout frameLayout7 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (frameLayout7 != null) {
                                                                                                        i = R.id.office_grid_overlay;
                                                                                                        ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (imageView8 != null) {
                                                                                                            i = R.id.office_header;
                                                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout3 != null) {
                                                                                                                i = R.id.office_info_message;
                                                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView3 != null) {
                                                                                                                    i = R.id.office_info_panel;
                                                                                                                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (customCardView2 != null) {
                                                                                                                        i = R.id.office_money_container;
                                                                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (linearLayout4 != null) {
                                                                                                                            i = R.id.office_money_text;
                                                                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView4 != null) {
                                                                                                                                i = R.id.office_rewards_panel;
                                                                                                                                CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (customCardView3 != null) {
                                                                                                                                    FrameLayout frameLayout8 = (FrameLayout) view;
                                                                                                                                    i = R.id.office_subtitle;
                                                                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView5 != null) {
                                                                                                                                        i = R.id.office_title;
                                                                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView6 != null) {
                                                                                                                                            return new BlueprintOfficeBinding(frameLayout8, imageView, frameLayout, customCardView, linearLayout, textView, linearLayout2, textView2, frameLayout2, frameLayout3, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, frameLayout4, frameLayout5, bind, bind2, bind3, bind4, bind5, bind6, frameLayout6, frameLayout7, imageView8, linearLayout3, textView3, customCardView2, linearLayout4, textView4, customCardView3, frameLayout8, textView5, textView6);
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
