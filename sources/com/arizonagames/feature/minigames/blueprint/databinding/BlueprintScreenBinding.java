package com.arizonagames.feature.minigames.blueprint.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.blueprint.R;
public final class BlueprintScreenBinding implements ViewBinding {
    public final BlueprintLayoutAkBinding akContainer;
    public final TextView blueprintsText;
    public final AppCompatButton btnClose;
    public final LinearLayout containerDrawing;
    public final LinearLayout containerExperience;
    public final TextView experienceText;
    public final BlueprintGarlandBinding garland;
    public final BlueprintHalloweenBinding halloween;
    public final ImageView imgMoney;
    public final TextView infoDesc;
    public final LinearLayout infoPanel;
    public final TextView infoTitle;
    public final LinearLayout moneyContainer;
    public final TextView moneyText;
    public final BlueprintOfficeBinding officeContainer;
    public final LinearLayout partsCounterContainer;
    public final TextView partsCounterValue;
    public final BlueprintPipeFiveBinding pipeFive;
    public final BlueprintPipeFourBinding pipeFour;
    public final BlueprintPipeOneBinding pipeOne;
    public final BlueprintPipeThreeBinding pipeThree;
    public final BlueprintPipeTwoBinding pipeTwo;
    public final BlueprintLayoutPmBinding pmContainer;
    public final LinearLayout rewardsPanelContainer;
    public final BlueprintLayoutRifleBinding rifleContainer;
    public final ConstraintLayout rodinaProposalScreen;
    private final ConstraintLayout rootView;
    public final BlueprintLayoutRpgBinding rpgContainer;
    public final BlueprintLayoutSnipeBinding snipeContainer;
    public final TextView weaponTitle;

    private BlueprintScreenBinding(ConstraintLayout constraintLayout, BlueprintLayoutAkBinding blueprintLayoutAkBinding, TextView textView, AppCompatButton appCompatButton, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView2, BlueprintGarlandBinding blueprintGarlandBinding, BlueprintHalloweenBinding blueprintHalloweenBinding, ImageView imageView, TextView textView3, LinearLayout linearLayout3, TextView textView4, LinearLayout linearLayout4, TextView textView5, BlueprintOfficeBinding blueprintOfficeBinding, LinearLayout linearLayout5, TextView textView6, BlueprintPipeFiveBinding blueprintPipeFiveBinding, BlueprintPipeFourBinding blueprintPipeFourBinding, BlueprintPipeOneBinding blueprintPipeOneBinding, BlueprintPipeThreeBinding blueprintPipeThreeBinding, BlueprintPipeTwoBinding blueprintPipeTwoBinding, BlueprintLayoutPmBinding blueprintLayoutPmBinding, LinearLayout linearLayout6, BlueprintLayoutRifleBinding blueprintLayoutRifleBinding, ConstraintLayout constraintLayout2, BlueprintLayoutRpgBinding blueprintLayoutRpgBinding, BlueprintLayoutSnipeBinding blueprintLayoutSnipeBinding, TextView textView7) {
        this.rootView = constraintLayout;
        this.akContainer = blueprintLayoutAkBinding;
        this.blueprintsText = textView;
        this.btnClose = appCompatButton;
        this.containerDrawing = linearLayout;
        this.containerExperience = linearLayout2;
        this.experienceText = textView2;
        this.garland = blueprintGarlandBinding;
        this.halloween = blueprintHalloweenBinding;
        this.imgMoney = imageView;
        this.infoDesc = textView3;
        this.infoPanel = linearLayout3;
        this.infoTitle = textView4;
        this.moneyContainer = linearLayout4;
        this.moneyText = textView5;
        this.officeContainer = blueprintOfficeBinding;
        this.partsCounterContainer = linearLayout5;
        this.partsCounterValue = textView6;
        this.pipeFive = blueprintPipeFiveBinding;
        this.pipeFour = blueprintPipeFourBinding;
        this.pipeOne = blueprintPipeOneBinding;
        this.pipeThree = blueprintPipeThreeBinding;
        this.pipeTwo = blueprintPipeTwoBinding;
        this.pmContainer = blueprintLayoutPmBinding;
        this.rewardsPanelContainer = linearLayout6;
        this.rifleContainer = blueprintLayoutRifleBinding;
        this.rodinaProposalScreen = constraintLayout2;
        this.rpgContainer = blueprintLayoutRpgBinding;
        this.snipeContainer = blueprintLayoutSnipeBinding;
        this.weaponTitle = textView7;
    }

    @Override
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static BlueprintScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BlueprintScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.blueprint_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BlueprintScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        int i = R.id.ak_container;
        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById5 != null) {
            BlueprintLayoutAkBinding bind = BlueprintLayoutAkBinding.bind(findChildViewById5);
            i = R.id.blueprints_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.btn_close;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i);
                if (appCompatButton != null) {
                    i = R.id.container_drawing;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.container_experience;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.experience_text;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.garland))) != null) {
                                BlueprintGarlandBinding bind2 = BlueprintGarlandBinding.bind(findChildViewById);
                                i = R.id.halloween;
                                View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById6 != null) {
                                    BlueprintHalloweenBinding bind3 = BlueprintHalloweenBinding.bind(findChildViewById6);
                                    i = R.id.img_money;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.info_desc;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.info_panel;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.info_title;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.money_container;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.money_text;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView5 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.office_container))) != null) {
                                                            BlueprintOfficeBinding bind4 = BlueprintOfficeBinding.bind(findChildViewById2);
                                                            i = R.id.parts_counter_container;
                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout5 != null) {
                                                                i = R.id.parts_counter_value;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView6 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.pipe_five))) != null) {
                                                                    BlueprintPipeFiveBinding bind5 = BlueprintPipeFiveBinding.bind(findChildViewById3);
                                                                    i = R.id.pipe_four;
                                                                    View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                                                    if (findChildViewById7 != null) {
                                                                        BlueprintPipeFourBinding bind6 = BlueprintPipeFourBinding.bind(findChildViewById7);
                                                                        i = R.id.pipe_one;
                                                                        View findChildViewById8 = ViewBindings.findChildViewById(view, i);
                                                                        if (findChildViewById8 != null) {
                                                                            BlueprintPipeOneBinding bind7 = BlueprintPipeOneBinding.bind(findChildViewById8);
                                                                            i = R.id.pipe_three;
                                                                            View findChildViewById9 = ViewBindings.findChildViewById(view, i);
                                                                            if (findChildViewById9 != null) {
                                                                                BlueprintPipeThreeBinding bind8 = BlueprintPipeThreeBinding.bind(findChildViewById9);
                                                                                i = R.id.pipe_two;
                                                                                View findChildViewById10 = ViewBindings.findChildViewById(view, i);
                                                                                if (findChildViewById10 != null) {
                                                                                    BlueprintPipeTwoBinding bind9 = BlueprintPipeTwoBinding.bind(findChildViewById10);
                                                                                    i = R.id.pm_container;
                                                                                    View findChildViewById11 = ViewBindings.findChildViewById(view, i);
                                                                                    if (findChildViewById11 != null) {
                                                                                        BlueprintLayoutPmBinding bind10 = BlueprintLayoutPmBinding.bind(findChildViewById11);
                                                                                        i = R.id.rewards_panel_container;
                                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (linearLayout6 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.rifle_container))) != null) {
                                                                                            BlueprintLayoutRifleBinding bind11 = BlueprintLayoutRifleBinding.bind(findChildViewById4);
                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                                                            i = R.id.rpg_container;
                                                                                            View findChildViewById12 = ViewBindings.findChildViewById(view, i);
                                                                                            if (findChildViewById12 != null) {
                                                                                                BlueprintLayoutRpgBinding bind12 = BlueprintLayoutRpgBinding.bind(findChildViewById12);
                                                                                                i = R.id.snipe_container;
                                                                                                View findChildViewById13 = ViewBindings.findChildViewById(view, i);
                                                                                                if (findChildViewById13 != null) {
                                                                                                    BlueprintLayoutSnipeBinding bind13 = BlueprintLayoutSnipeBinding.bind(findChildViewById13);
                                                                                                    i = R.id.weapon_title;
                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView7 != null) {
                                                                                                        return new BlueprintScreenBinding(constraintLayout, bind, textView, appCompatButton, linearLayout, linearLayout2, textView2, bind2, bind3, imageView, textView3, linearLayout3, textView4, linearLayout4, textView5, bind4, linearLayout5, textView6, bind5, bind6, bind7, bind8, bind9, bind10, linearLayout6, bind11, constraintLayout, bind12, bind13, textView7);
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
