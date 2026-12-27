package com.arizonagames.feature.minigames.fishcutting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.fishcutting.R;
import com.arizonagames.feature.minigames.fishcutting.ui.CuttingRaysView;
import com.arizonagames.feature.minigames.fishcutting.ui.FishBoardView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.commonui.utils.ui.GradientText.ArizonaGradientTextView;
public final class FishCuttingScreenBinding implements ViewBinding {
    public final FishBoardView fishCuttingBoard;
    public final CustomCardView fishCuttingClose;
    public final FishCuttingStatCellBinding fishCuttingFailureErrors;
    public final FishCuttingStatCellBinding fishCuttingFailureStage;
    public final LinearLayout fishCuttingFailureStats;
    public final FishCuttingStatCellBinding fishCuttingFailureTime;
    public final TextView fishCuttingFishJars;
    public final TextView fishCuttingFishName;
    public final TextView fishCuttingInstruction;
    public final LinearLayout fishCuttingModal;
    public final CustomCardView fishCuttingModalButton;
    public final ImageView fishCuttingModalClose;
    public final CustomCardView fishCuttingModalGlow;
    public final TextView fishCuttingModalHeader;
    public final FrameLayout fishCuttingModalLayer;
    public final CuttingRaysView fishCuttingModalRays;
    public final CustomCardView fishCuttingModalTint;
    public final View fishCuttingQualityLevel;
    public final TextView fishCuttingQualityValue;
    public final TextView fishCuttingResultClean;
    public final TextView fishCuttingResultDescription;
    public final CustomCardView fishCuttingResultFishCard;
    public final ImageView fishCuttingResultFishIcon;
    public final ArizonaGradientTextView fishCuttingResultFishName;
    public final LinearLayout fishCuttingResultFishRow;
    public final ImageView fishCuttingResultImage;
    public final ImageView fishCuttingResultJarIcon;
    public final TextView fishCuttingResultJars;
    public final TextView fishCuttingResultQuality;
    public final LinearLayout fishCuttingResultStats;
    public final CustomCardView fishCuttingResultTag;
    public final TextView fishCuttingResultTagLabel;
    public final TextView fishCuttingResultTitle;
    public final FrameLayout fishCuttingRoot;
    public final TextView fishCuttingStageLabel;
    public final TextView fishCuttingStageValue;
    public final View fishCuttingStep1;
    public final View fishCuttingStep2;
    public final View fishCuttingStep3;
    public final TextView fishCuttingTimeValue;
    public final TextView fishCuttingTitle;
    private final FrameLayout rootView;

    private FishCuttingScreenBinding(FrameLayout frameLayout, FishBoardView fishBoardView, CustomCardView customCardView, FishCuttingStatCellBinding fishCuttingStatCellBinding, FishCuttingStatCellBinding fishCuttingStatCellBinding2, LinearLayout linearLayout, FishCuttingStatCellBinding fishCuttingStatCellBinding3, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout2, CustomCardView customCardView2, ImageView imageView, CustomCardView customCardView3, TextView textView4, FrameLayout frameLayout2, CuttingRaysView cuttingRaysView, CustomCardView customCardView4, View view, TextView textView5, TextView textView6, TextView textView7, CustomCardView customCardView5, ImageView imageView2, ArizonaGradientTextView arizonaGradientTextView, LinearLayout linearLayout3, ImageView imageView3, ImageView imageView4, TextView textView8, TextView textView9, LinearLayout linearLayout4, CustomCardView customCardView6, TextView textView10, TextView textView11, FrameLayout frameLayout3, TextView textView12, TextView textView13, View view2, View view3, View view4, TextView textView14, TextView textView15) {
        this.rootView = frameLayout;
        this.fishCuttingBoard = fishBoardView;
        this.fishCuttingClose = customCardView;
        this.fishCuttingFailureErrors = fishCuttingStatCellBinding;
        this.fishCuttingFailureStage = fishCuttingStatCellBinding2;
        this.fishCuttingFailureStats = linearLayout;
        this.fishCuttingFailureTime = fishCuttingStatCellBinding3;
        this.fishCuttingFishJars = textView;
        this.fishCuttingFishName = textView2;
        this.fishCuttingInstruction = textView3;
        this.fishCuttingModal = linearLayout2;
        this.fishCuttingModalButton = customCardView2;
        this.fishCuttingModalClose = imageView;
        this.fishCuttingModalGlow = customCardView3;
        this.fishCuttingModalHeader = textView4;
        this.fishCuttingModalLayer = frameLayout2;
        this.fishCuttingModalRays = cuttingRaysView;
        this.fishCuttingModalTint = customCardView4;
        this.fishCuttingQualityLevel = view;
        this.fishCuttingQualityValue = textView5;
        this.fishCuttingResultClean = textView6;
        this.fishCuttingResultDescription = textView7;
        this.fishCuttingResultFishCard = customCardView5;
        this.fishCuttingResultFishIcon = imageView2;
        this.fishCuttingResultFishName = arizonaGradientTextView;
        this.fishCuttingResultFishRow = linearLayout3;
        this.fishCuttingResultImage = imageView3;
        this.fishCuttingResultJarIcon = imageView4;
        this.fishCuttingResultJars = textView8;
        this.fishCuttingResultQuality = textView9;
        this.fishCuttingResultStats = linearLayout4;
        this.fishCuttingResultTag = customCardView6;
        this.fishCuttingResultTagLabel = textView10;
        this.fishCuttingResultTitle = textView11;
        this.fishCuttingRoot = frameLayout3;
        this.fishCuttingStageLabel = textView12;
        this.fishCuttingStageValue = textView13;
        this.fishCuttingStep1 = view2;
        this.fishCuttingStep2 = view3;
        this.fishCuttingStep3 = view4;
        this.fishCuttingTimeValue = textView14;
        this.fishCuttingTitle = textView15;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FishCuttingScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FishCuttingScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fish_cutting_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FishCuttingScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        int i = R.id.fish_cutting_board;
        FishBoardView fishBoardView = (FishBoardView) ViewBindings.findChildViewById(view, i);
        if (fishBoardView != null) {
            i = R.id.fish_cutting_close;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_failure_errors))) != null) {
                FishCuttingStatCellBinding bind = FishCuttingStatCellBinding.bind(findChildViewById);
                i = R.id.fish_cutting_failure_stage;
                View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById7 != null) {
                    FishCuttingStatCellBinding bind2 = FishCuttingStatCellBinding.bind(findChildViewById7);
                    i = R.id.fish_cutting_failure_stats;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_failure_time))) != null) {
                        FishCuttingStatCellBinding bind3 = FishCuttingStatCellBinding.bind(findChildViewById2);
                        i = R.id.fish_cutting_fish_jars;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.fish_cutting_fish_name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.fish_cutting_instruction;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.fish_cutting_modal;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.fish_cutting_modal_button;
                                        CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                        if (customCardView2 != null) {
                                            i = R.id.fish_cutting_modal_close;
                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView != null) {
                                                i = R.id.fish_cutting_modal_glow;
                                                CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                if (customCardView3 != null) {
                                                    i = R.id.fish_cutting_modal_header;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        i = R.id.fish_cutting_modal_layer;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                        if (frameLayout != null) {
                                                            i = R.id.fish_cutting_modal_rays;
                                                            CuttingRaysView cuttingRaysView = (CuttingRaysView) ViewBindings.findChildViewById(view, i);
                                                            if (cuttingRaysView != null) {
                                                                i = R.id.fish_cutting_modal_tint;
                                                                CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                if (customCardView4 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_quality_level))) != null) {
                                                                    i = R.id.fish_cutting_quality_value;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.fish_cutting_result_clean;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView6 != null) {
                                                                            i = R.id.fish_cutting_result_description;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView7 != null) {
                                                                                i = R.id.fish_cutting_result_fish_card;
                                                                                CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                if (customCardView5 != null) {
                                                                                    i = R.id.fish_cutting_result_fish_icon;
                                                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                    if (imageView2 != null) {
                                                                                        i = R.id.fish_cutting_result_fish_name;
                                                                                        ArizonaGradientTextView arizonaGradientTextView = (ArizonaGradientTextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (arizonaGradientTextView != null) {
                                                                                            i = R.id.fish_cutting_result_fish_row;
                                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (linearLayout3 != null) {
                                                                                                i = R.id.fish_cutting_result_image;
                                                                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                if (imageView3 != null) {
                                                                                                    i = R.id.fish_cutting_result_jar_icon;
                                                                                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (imageView4 != null) {
                                                                                                        i = R.id.fish_cutting_result_jars;
                                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView8 != null) {
                                                                                                            i = R.id.fish_cutting_result_quality;
                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView9 != null) {
                                                                                                                i = R.id.fish_cutting_result_stats;
                                                                                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout4 != null) {
                                                                                                                    i = R.id.fish_cutting_result_tag;
                                                                                                                    CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (customCardView6 != null) {
                                                                                                                        i = R.id.fish_cutting_result_tag_label;
                                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView10 != null) {
                                                                                                                            i = R.id.fish_cutting_result_title;
                                                                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView11 != null) {
                                                                                                                                FrameLayout frameLayout2 = (FrameLayout) view;
                                                                                                                                i = R.id.fish_cutting_stage_label;
                                                                                                                                TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView12 != null) {
                                                                                                                                    i = R.id.fish_cutting_stage_value;
                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView13 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_step1))) != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_step2))) != null && (findChildViewById6 = ViewBindings.findChildViewById(view, (i = R.id.fish_cutting_step3))) != null) {
                                                                                                                                        i = R.id.fish_cutting_time_value;
                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView14 != null) {
                                                                                                                                            i = R.id.fish_cutting_title;
                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView15 != null) {
                                                                                                                                                return new FishCuttingScreenBinding(frameLayout2, fishBoardView, customCardView, bind, bind2, linearLayout, bind3, textView, textView2, textView3, linearLayout2, customCardView2, imageView, customCardView3, textView4, frameLayout, cuttingRaysView, customCardView4, findChildViewById3, textView5, textView6, textView7, customCardView5, imageView2, arizonaGradientTextView, linearLayout3, imageView3, imageView4, textView8, textView9, linearLayout4, customCardView6, textView10, textView11, frameLayout2, textView12, textView13, findChildViewById4, findChildViewById5, findChildViewById6, textView14, textView15);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
