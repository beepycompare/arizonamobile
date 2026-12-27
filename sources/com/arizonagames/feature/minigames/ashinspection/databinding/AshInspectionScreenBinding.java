package com.arizonagames.feature.minigames.ashinspection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.ashinspection.R;
import com.arizonagames.feature.minigames.ashinspection.ui.AshCrossOutView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshDropZoneView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshSceneView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshStampView;
import com.arizonagames.feature.minigames.ashinspection.ui.AshTimerView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class AshInspectionScreenBinding implements ViewBinding {
    public final TextView ashActDate;
    public final TextView ashActIssuer;
    public final ImageView ashBackSheet;
    public final CustomCardView ashBottomHint;
    public final LinearLayout ashCards;
    public final CustomCardView ashClose;
    public final AshCrossOutView ashCrossOut;
    public final TextView ashDragHint;
    public final FrameLayout ashDragLayer;
    public final LinearLayout ashEntriesCause;
    public final LinearLayout ashEntriesDamage;
    public final LinearLayout ashErrorIcons;
    public final LinearLayout ashErrorsResult;
    public final CustomCardView ashErrorsTryAgain;
    public final TextView ashErrorsWarning;
    public final TextView ashFoundCount;
    public final TextView ashHintCause;
    public final TextView ashHintDamage;
    public final TextView ashHintPenalty;
    public final FrameLayout ashInspectionRoot;
    public final TextView ashInspector;
    public final FrameLayout ashPanel;
    public final ImageView ashPanelTexture;
    public final FrameLayout ashReport;
    public final LinearLayout ashReportStatus;
    public final AshSceneView ashScene;
    public final LinearLayout ashSearchStatus;
    public final LinearLayout ashSlots;
    public final FrameLayout ashStage2;
    public final AshStampView ashStampErrors;
    public final AshStampView ashStampSuccess;
    public final AshStampView ashStampTime;
    public final CustomCardView ashStartHint;
    public final TextView ashStartHintText;
    public final TextView ashSubtitle;
    public final LinearLayout ashTimeResult;
    public final TextView ashTimeTryAgain;
    public final AshTimerView ashTimer;
    public final AshDropZoneView ashZoneCause;
    public final AshDropZoneView ashZoneDamage;
    private final FrameLayout rootView;

    private AshInspectionScreenBinding(FrameLayout frameLayout, TextView textView, TextView textView2, ImageView imageView, CustomCardView customCardView, LinearLayout linearLayout, CustomCardView customCardView2, AshCrossOutView ashCrossOutView, TextView textView3, FrameLayout frameLayout2, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, CustomCardView customCardView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, FrameLayout frameLayout3, TextView textView9, FrameLayout frameLayout4, ImageView imageView2, FrameLayout frameLayout5, LinearLayout linearLayout6, AshSceneView ashSceneView, LinearLayout linearLayout7, LinearLayout linearLayout8, FrameLayout frameLayout6, AshStampView ashStampView, AshStampView ashStampView2, AshStampView ashStampView3, CustomCardView customCardView4, TextView textView10, TextView textView11, LinearLayout linearLayout9, TextView textView12, AshTimerView ashTimerView, AshDropZoneView ashDropZoneView, AshDropZoneView ashDropZoneView2) {
        this.rootView = frameLayout;
        this.ashActDate = textView;
        this.ashActIssuer = textView2;
        this.ashBackSheet = imageView;
        this.ashBottomHint = customCardView;
        this.ashCards = linearLayout;
        this.ashClose = customCardView2;
        this.ashCrossOut = ashCrossOutView;
        this.ashDragHint = textView3;
        this.ashDragLayer = frameLayout2;
        this.ashEntriesCause = linearLayout2;
        this.ashEntriesDamage = linearLayout3;
        this.ashErrorIcons = linearLayout4;
        this.ashErrorsResult = linearLayout5;
        this.ashErrorsTryAgain = customCardView3;
        this.ashErrorsWarning = textView4;
        this.ashFoundCount = textView5;
        this.ashHintCause = textView6;
        this.ashHintDamage = textView7;
        this.ashHintPenalty = textView8;
        this.ashInspectionRoot = frameLayout3;
        this.ashInspector = textView9;
        this.ashPanel = frameLayout4;
        this.ashPanelTexture = imageView2;
        this.ashReport = frameLayout5;
        this.ashReportStatus = linearLayout6;
        this.ashScene = ashSceneView;
        this.ashSearchStatus = linearLayout7;
        this.ashSlots = linearLayout8;
        this.ashStage2 = frameLayout6;
        this.ashStampErrors = ashStampView;
        this.ashStampSuccess = ashStampView2;
        this.ashStampTime = ashStampView3;
        this.ashStartHint = customCardView4;
        this.ashStartHintText = textView10;
        this.ashSubtitle = textView11;
        this.ashTimeResult = linearLayout9;
        this.ashTimeTryAgain = textView12;
        this.ashTimer = ashTimerView;
        this.ashZoneCause = ashDropZoneView;
        this.ashZoneDamage = ashDropZoneView2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static AshInspectionScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AshInspectionScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ash_inspection_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static AshInspectionScreenBinding bind(View view) {
        int i = R.id.ash_act_date;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.ash_act_issuer;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.ash_back_sheet;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.ash_bottom_hint;
                    CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView != null) {
                        i = R.id.ash_cards;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.ash_close;
                            CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView2 != null) {
                                i = R.id.ash_cross_out;
                                AshCrossOutView ashCrossOutView = (AshCrossOutView) ViewBindings.findChildViewById(view, i);
                                if (ashCrossOutView != null) {
                                    i = R.id.ash_drag_hint;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.ash_drag_layer;
                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout != null) {
                                            i = R.id.ash_entries_cause;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.ash_entries_damage;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.ash_error_icons;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.ash_errors_result;
                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout5 != null) {
                                                            i = R.id.ash_errors_try_again;
                                                            CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                            if (customCardView3 != null) {
                                                                i = R.id.ash_errors_warning;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.ash_found_count;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.ash_hint_cause;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView6 != null) {
                                                                            i = R.id.ash_hint_damage;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView7 != null) {
                                                                                i = R.id.ash_hint_penalty;
                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView8 != null) {
                                                                                    FrameLayout frameLayout2 = (FrameLayout) view;
                                                                                    i = R.id.ash_inspector;
                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView9 != null) {
                                                                                        i = R.id.ash_panel;
                                                                                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (frameLayout3 != null) {
                                                                                            i = R.id.ash_panel_texture;
                                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                            if (imageView2 != null) {
                                                                                                i = R.id.ash_report;
                                                                                                FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (frameLayout4 != null) {
                                                                                                    i = R.id.ash_report_status;
                                                                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (linearLayout6 != null) {
                                                                                                        i = R.id.ash_scene;
                                                                                                        AshSceneView ashSceneView = (AshSceneView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (ashSceneView != null) {
                                                                                                            i = R.id.ash_search_status;
                                                                                                            LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout7 != null) {
                                                                                                                i = R.id.ash_slots;
                                                                                                                LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout8 != null) {
                                                                                                                    i = R.id.ash_stage2;
                                                                                                                    FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (frameLayout5 != null) {
                                                                                                                        i = R.id.ash_stamp_errors;
                                                                                                                        AshStampView ashStampView = (AshStampView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (ashStampView != null) {
                                                                                                                            i = R.id.ash_stamp_success;
                                                                                                                            AshStampView ashStampView2 = (AshStampView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (ashStampView2 != null) {
                                                                                                                                i = R.id.ash_stamp_time;
                                                                                                                                AshStampView ashStampView3 = (AshStampView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (ashStampView3 != null) {
                                                                                                                                    i = R.id.ash_start_hint;
                                                                                                                                    CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (customCardView4 != null) {
                                                                                                                                        i = R.id.ash_start_hint_text;
                                                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView10 != null) {
                                                                                                                                            i = R.id.ash_subtitle;
                                                                                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView11 != null) {
                                                                                                                                                i = R.id.ash_time_result;
                                                                                                                                                LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (linearLayout9 != null) {
                                                                                                                                                    i = R.id.ash_time_try_again;
                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                        i = R.id.ash_timer;
                                                                                                                                                        AshTimerView ashTimerView = (AshTimerView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (ashTimerView != null) {
                                                                                                                                                            i = R.id.ash_zone_cause;
                                                                                                                                                            AshDropZoneView ashDropZoneView = (AshDropZoneView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (ashDropZoneView != null) {
                                                                                                                                                                i = R.id.ash_zone_damage;
                                                                                                                                                                AshDropZoneView ashDropZoneView2 = (AshDropZoneView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (ashDropZoneView2 != null) {
                                                                                                                                                                    return new AshInspectionScreenBinding(frameLayout2, textView, textView2, imageView, customCardView, linearLayout, customCardView2, ashCrossOutView, textView3, frameLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, customCardView3, textView4, textView5, textView6, textView7, textView8, frameLayout2, textView9, frameLayout3, imageView2, frameLayout4, linearLayout6, ashSceneView, linearLayout7, linearLayout8, frameLayout5, ashStampView, ashStampView2, ashStampView3, customCardView4, textView10, textView11, linearLayout9, textView12, ashTimerView, ashDropZoneView, ashDropZoneView2);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
