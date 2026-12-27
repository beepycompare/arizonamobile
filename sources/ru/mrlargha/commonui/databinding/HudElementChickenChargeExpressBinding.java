package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class HudElementChickenChargeExpressBinding implements ViewBinding {
    public final CustomCardView expressAccuracy;
    public final TextView expressAccuracyLabel;
    public final TextView expressAccuracyValue;
    public final CustomCardView expressActionBackground;
    public final FrameLayout expressActionContent;
    public final View expressActionHit;
    public final ImageView expressActionIcon;
    public final TextView expressActionLabel;
    public final ImageView expressBackground;
    public final View expressCloseHit;
    public final ImageView expressCloseImage;
    public final FrameLayout expressControls;
    public final FrameLayout expressHeader;
    public final TextView expressInstruction;
    public final View expressMarker1;
    public final View expressMarker2;
    public final View expressMarker3;
    public final View expressMarker4;
    public final View expressMarker5;
    public final LinearLayout expressMarkers;
    public final ImageView expressPointer;
    public final FrameLayout expressProgress;
    public final TextView expressResultSummary;
    public final TextView expressResultTitle;
    public final FrameLayout expressRoot;
    public final TextView expressRound;
    public final FrameLayout expressRoundBlock;
    public final ImageView expressSyringe;
    public final ImageView expressTest;
    public final ImageView expressTitle;
    public final CustomCardView expressTrack;
    public final FrameLayout expressZone;
    public final CustomCardView expressZoneCenter;
    private final FrameLayout rootView;

    private HudElementChickenChargeExpressBinding(FrameLayout rootView, CustomCardView expressAccuracy, TextView expressAccuracyLabel, TextView expressAccuracyValue, CustomCardView expressActionBackground, FrameLayout expressActionContent, View expressActionHit, ImageView expressActionIcon, TextView expressActionLabel, ImageView expressBackground, View expressCloseHit, ImageView expressCloseImage, FrameLayout expressControls, FrameLayout expressHeader, TextView expressInstruction, View expressMarker1, View expressMarker2, View expressMarker3, View expressMarker4, View expressMarker5, LinearLayout expressMarkers, ImageView expressPointer, FrameLayout expressProgress, TextView expressResultSummary, TextView expressResultTitle, FrameLayout expressRoot, TextView expressRound, FrameLayout expressRoundBlock, ImageView expressSyringe, ImageView expressTest, ImageView expressTitle, CustomCardView expressTrack, FrameLayout expressZone, CustomCardView expressZoneCenter) {
        this.rootView = rootView;
        this.expressAccuracy = expressAccuracy;
        this.expressAccuracyLabel = expressAccuracyLabel;
        this.expressAccuracyValue = expressAccuracyValue;
        this.expressActionBackground = expressActionBackground;
        this.expressActionContent = expressActionContent;
        this.expressActionHit = expressActionHit;
        this.expressActionIcon = expressActionIcon;
        this.expressActionLabel = expressActionLabel;
        this.expressBackground = expressBackground;
        this.expressCloseHit = expressCloseHit;
        this.expressCloseImage = expressCloseImage;
        this.expressControls = expressControls;
        this.expressHeader = expressHeader;
        this.expressInstruction = expressInstruction;
        this.expressMarker1 = expressMarker1;
        this.expressMarker2 = expressMarker2;
        this.expressMarker3 = expressMarker3;
        this.expressMarker4 = expressMarker4;
        this.expressMarker5 = expressMarker5;
        this.expressMarkers = expressMarkers;
        this.expressPointer = expressPointer;
        this.expressProgress = expressProgress;
        this.expressResultSummary = expressResultSummary;
        this.expressResultTitle = expressResultTitle;
        this.expressRoot = expressRoot;
        this.expressRound = expressRound;
        this.expressRoundBlock = expressRoundBlock;
        this.expressSyringe = expressSyringe;
        this.expressTest = expressTest;
        this.expressTitle = expressTitle;
        this.expressTrack = expressTrack;
        this.expressZone = expressZone;
        this.expressZoneCenter = expressZoneCenter;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudElementChickenChargeExpressBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudElementChickenChargeExpressBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_element_chicken_charge_express, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudElementChickenChargeExpressBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        View findChildViewById7;
        int i = R.id.express_accuracy;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
        if (customCardView != null) {
            i = R.id.express_accuracy_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.express_accuracy_value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.express_action_background;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                    if (customCardView2 != null) {
                        i = R.id.express_action_content;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.express_action_hit))) != null) {
                            i = R.id.express_action_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.express_action_label;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.express_background;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView2 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.express_close_hit))) != null) {
                                        i = R.id.express_close_image;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView3 != null) {
                                            i = R.id.express_controls;
                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (frameLayout2 != null) {
                                                i = R.id.express_header;
                                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (frameLayout3 != null) {
                                                    i = R.id.express_instruction;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.express_marker_1))) != null && (findChildViewById4 = ViewBindings.findChildViewById(rootView, (i = R.id.express_marker_2))) != null && (findChildViewById5 = ViewBindings.findChildViewById(rootView, (i = R.id.express_marker_3))) != null && (findChildViewById6 = ViewBindings.findChildViewById(rootView, (i = R.id.express_marker_4))) != null && (findChildViewById7 = ViewBindings.findChildViewById(rootView, (i = R.id.express_marker_5))) != null) {
                                                        i = R.id.express_markers;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout != null) {
                                                            i = R.id.express_pointer;
                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                            if (imageView4 != null) {
                                                                i = R.id.express_progress;
                                                                FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                if (frameLayout4 != null) {
                                                                    i = R.id.express_result_summary;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView5 != null) {
                                                                        i = R.id.express_result_title;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView6 != null) {
                                                                            FrameLayout frameLayout5 = (FrameLayout) rootView;
                                                                            i = R.id.express_round;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView7 != null) {
                                                                                i = R.id.express_round_block;
                                                                                FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (frameLayout6 != null) {
                                                                                    i = R.id.express_syringe;
                                                                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (imageView5 != null) {
                                                                                        i = R.id.express_test;
                                                                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (imageView6 != null) {
                                                                                            i = R.id.express_title;
                                                                                            ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (imageView7 != null) {
                                                                                                i = R.id.express_track;
                                                                                                CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (customCardView3 != null) {
                                                                                                    i = R.id.express_zone;
                                                                                                    FrameLayout frameLayout7 = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (frameLayout7 != null) {
                                                                                                        i = R.id.express_zone_center;
                                                                                                        CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (customCardView4 != null) {
                                                                                                            return new HudElementChickenChargeExpressBinding(frameLayout5, customCardView, textView, textView2, customCardView2, frameLayout, findChildViewById, imageView, textView3, imageView2, findChildViewById2, imageView3, frameLayout2, frameLayout3, textView4, findChildViewById3, findChildViewById4, findChildViewById5, findChildViewById6, findChildViewById7, linearLayout, imageView4, frameLayout4, textView5, textView6, frameLayout5, textView7, frameLayout6, imageView5, imageView6, imageView7, customCardView3, frameLayout7, customCardView4);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
