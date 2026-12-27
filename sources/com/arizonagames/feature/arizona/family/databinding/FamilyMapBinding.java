package com.arizonagames.feature.arizona.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.family.GridOverlayView;
import com.arizonagames.feature.arizona.family.R;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class FamilyMapBinding implements ViewBinding {
    public final LinearLayout familyMap;
    public final CustomCardView mapCityTabs;
    public final TextView mapConditions;
    public final LinearLayout mapControls;
    public final SubsamplingScaleImageView mapView;
    public final FrameLayout mapViewport;
    public final GridOverlayView overlayView;
    private final LinearLayout rootView;
    public final CustomCardView tabLasVenturas;
    public final CustomCardView tabSanFierro;

    private FamilyMapBinding(LinearLayout linearLayout, LinearLayout linearLayout2, CustomCardView customCardView, TextView textView, LinearLayout linearLayout3, SubsamplingScaleImageView subsamplingScaleImageView, FrameLayout frameLayout, GridOverlayView gridOverlayView, CustomCardView customCardView2, CustomCardView customCardView3) {
        this.rootView = linearLayout;
        this.familyMap = linearLayout2;
        this.mapCityTabs = customCardView;
        this.mapConditions = textView;
        this.mapControls = linearLayout3;
        this.mapView = subsamplingScaleImageView;
        this.mapViewport = frameLayout;
        this.overlayView = gridOverlayView;
        this.tabLasVenturas = customCardView2;
        this.tabSanFierro = customCardView3;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FamilyMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FamilyMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.family_map, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FamilyMapBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.map_city_tabs;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.map_conditions;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.map_controls;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.mapView;
                    SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) ViewBindings.findChildViewById(view, i);
                    if (subsamplingScaleImageView != null) {
                        i = R.id.map_viewport;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.overlayView;
                            GridOverlayView gridOverlayView = (GridOverlayView) ViewBindings.findChildViewById(view, i);
                            if (gridOverlayView != null) {
                                i = R.id.tab_las_venturas;
                                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView2 != null) {
                                    i = R.id.tab_san_fierro;
                                    CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                    if (customCardView3 != null) {
                                        return new FamilyMapBinding(linearLayout, linearLayout, customCardView, textView, linearLayout2, subsamplingScaleImageView, frameLayout, gridOverlayView, customCardView2, customCardView3);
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
