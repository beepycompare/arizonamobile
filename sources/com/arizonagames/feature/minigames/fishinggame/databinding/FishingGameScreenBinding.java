package com.arizonagames.feature.minigames.fishinggame.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.fishinggame.R;
import com.arizonagames.feature.minigames.fishinggame.ui.FishingGaugeView;
import com.arizonagames.feature.minigames.fishinggame.ui.FishingRaysView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class FishingGameScreenBinding implements ViewBinding {
    public final CustomCardView fishingClose;
    public final FishingGameMetricBinding fishingDistance;
    public final FrameLayout fishingDistanceTrack;
    public final ImageView fishingFishMarker;
    public final FrameLayout fishingGameRoot;
    public final FishingGaugeView fishingGauge;
    public final TextView fishingInstruction;
    public final LinearLayout fishingModal;
    public final CustomCardView fishingModalButton;
    public final TextView fishingModalButtonLabel;
    public final ImageView fishingModalClose;
    public final ImageView fishingModalFish;
    public final CustomCardView fishingModalGlow;
    public final TextView fishingModalHeader;
    public final ImageView fishingModalItem;
    public final FrameLayout fishingModalLayer;
    public final FishingRaysView fishingModalRays;
    public final LinearLayout fishingModalStats;
    public final LinearLayout fishingModalTags;
    public final TextView fishingModalText;
    public final TextView fishingModalTimer;
    public final CustomCardView fishingModalTint;
    public final TextView fishingModalTitle;
    public final FishingGameStatBinding fishingStatAccuracy;
    public final FishingGameStatBinding fishingStatPrecise;
    public final FishingGameStatBinding fishingStatTime;
    public final LinearLayout fishingStatus;
    public final CustomCardView fishingTagNewSpecies;
    public final CustomCardView fishingTagRarity;
    public final TextView fishingTagRarityLabel;
    public final CustomCardView fishingTagTrophy;
    public final FishingGameMetricBinding fishingTension;
    public final FishingGameMetricBinding fishingTime;
    public final TextView fishingTitle;
    private final FrameLayout rootView;

    private FishingGameScreenBinding(FrameLayout frameLayout, CustomCardView customCardView, FishingGameMetricBinding fishingGameMetricBinding, FrameLayout frameLayout2, ImageView imageView, FrameLayout frameLayout3, FishingGaugeView fishingGaugeView, TextView textView, LinearLayout linearLayout, CustomCardView customCardView2, TextView textView2, ImageView imageView2, ImageView imageView3, CustomCardView customCardView3, TextView textView3, ImageView imageView4, FrameLayout frameLayout4, FishingRaysView fishingRaysView, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView4, TextView textView5, CustomCardView customCardView4, TextView textView6, FishingGameStatBinding fishingGameStatBinding, FishingGameStatBinding fishingGameStatBinding2, FishingGameStatBinding fishingGameStatBinding3, LinearLayout linearLayout4, CustomCardView customCardView5, CustomCardView customCardView6, TextView textView7, CustomCardView customCardView7, FishingGameMetricBinding fishingGameMetricBinding2, FishingGameMetricBinding fishingGameMetricBinding3, TextView textView8) {
        this.rootView = frameLayout;
        this.fishingClose = customCardView;
        this.fishingDistance = fishingGameMetricBinding;
        this.fishingDistanceTrack = frameLayout2;
        this.fishingFishMarker = imageView;
        this.fishingGameRoot = frameLayout3;
        this.fishingGauge = fishingGaugeView;
        this.fishingInstruction = textView;
        this.fishingModal = linearLayout;
        this.fishingModalButton = customCardView2;
        this.fishingModalButtonLabel = textView2;
        this.fishingModalClose = imageView2;
        this.fishingModalFish = imageView3;
        this.fishingModalGlow = customCardView3;
        this.fishingModalHeader = textView3;
        this.fishingModalItem = imageView4;
        this.fishingModalLayer = frameLayout4;
        this.fishingModalRays = fishingRaysView;
        this.fishingModalStats = linearLayout2;
        this.fishingModalTags = linearLayout3;
        this.fishingModalText = textView4;
        this.fishingModalTimer = textView5;
        this.fishingModalTint = customCardView4;
        this.fishingModalTitle = textView6;
        this.fishingStatAccuracy = fishingGameStatBinding;
        this.fishingStatPrecise = fishingGameStatBinding2;
        this.fishingStatTime = fishingGameStatBinding3;
        this.fishingStatus = linearLayout4;
        this.fishingTagNewSpecies = customCardView5;
        this.fishingTagRarity = customCardView6;
        this.fishingTagRarityLabel = textView7;
        this.fishingTagTrophy = customCardView7;
        this.fishingTension = fishingGameMetricBinding2;
        this.fishingTime = fishingGameMetricBinding3;
        this.fishingTitle = textView8;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FishingGameScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FishingGameScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fishing_game_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FishingGameScreenBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.fishing_close;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.fishing_distance))) != null) {
            FishingGameMetricBinding bind = FishingGameMetricBinding.bind(findChildViewById);
            i = R.id.fishing_distance_track;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.fishing_fish_marker;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    FrameLayout frameLayout2 = (FrameLayout) view;
                    i = R.id.fishing_gauge;
                    FishingGaugeView fishingGaugeView = (FishingGaugeView) ViewBindings.findChildViewById(view, i);
                    if (fishingGaugeView != null) {
                        i = R.id.fishing_instruction;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.fishing_modal;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.fishing_modal_button;
                                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView2 != null) {
                                    i = R.id.fishing_modal_button_label;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.fishing_modal_close;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.fishing_modal_fish;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.fishing_modal_glow;
                                                CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                if (customCardView3 != null) {
                                                    i = R.id.fishing_modal_header;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView3 != null) {
                                                        i = R.id.fishing_modal_item;
                                                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView4 != null) {
                                                            i = R.id.fishing_modal_layer;
                                                            FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                            if (frameLayout3 != null) {
                                                                i = R.id.fishing_modal_rays;
                                                                FishingRaysView fishingRaysView = (FishingRaysView) ViewBindings.findChildViewById(view, i);
                                                                if (fishingRaysView != null) {
                                                                    i = R.id.fishing_modal_stats;
                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout2 != null) {
                                                                        i = R.id.fishing_modal_tags;
                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout3 != null) {
                                                                            i = R.id.fishing_modal_text;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.fishing_modal_timer;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.fishing_modal_tint;
                                                                                    CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                    if (customCardView4 != null) {
                                                                                        i = R.id.fishing_modal_title;
                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView6 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.fishing_stat_accuracy))) != null) {
                                                                                            FishingGameStatBinding bind2 = FishingGameStatBinding.bind(findChildViewById2);
                                                                                            i = R.id.fishing_stat_precise;
                                                                                            View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                                                                                            if (findChildViewById4 != null) {
                                                                                                FishingGameStatBinding bind3 = FishingGameStatBinding.bind(findChildViewById4);
                                                                                                i = R.id.fishing_stat_time;
                                                                                                View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                                                                                                if (findChildViewById5 != null) {
                                                                                                    FishingGameStatBinding bind4 = FishingGameStatBinding.bind(findChildViewById5);
                                                                                                    i = R.id.fishing_status;
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (linearLayout4 != null) {
                                                                                                        i = R.id.fishing_tag_new_species;
                                                                                                        CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (customCardView5 != null) {
                                                                                                            i = R.id.fishing_tag_rarity;
                                                                                                            CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (customCardView6 != null) {
                                                                                                                i = R.id.fishing_tag_rarity_label;
                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView7 != null) {
                                                                                                                    i = R.id.fishing_tag_trophy;
                                                                                                                    CustomCardView customCardView7 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (customCardView7 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.fishing_tension))) != null) {
                                                                                                                        FishingGameMetricBinding bind5 = FishingGameMetricBinding.bind(findChildViewById3);
                                                                                                                        i = R.id.fishing_time;
                                                                                                                        View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                                                                                                        if (findChildViewById6 != null) {
                                                                                                                            FishingGameMetricBinding bind6 = FishingGameMetricBinding.bind(findChildViewById6);
                                                                                                                            i = R.id.fishing_title;
                                                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView8 != null) {
                                                                                                                                return new FishingGameScreenBinding(frameLayout2, customCardView, bind, frameLayout, imageView, frameLayout2, fishingGaugeView, textView, linearLayout, customCardView2, textView2, imageView2, imageView3, customCardView3, textView3, imageView4, frameLayout3, fishingRaysView, linearLayout2, linearLayout3, textView4, textView5, customCardView4, textView6, bind2, bind3, bind4, linearLayout4, customCardView5, customCardView6, textView7, customCardView7, bind5, bind6, textView8);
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
