package com.arizonagames.feature.minigames.blueprint.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.blueprint.GarlandRevealImageView;
import com.arizonagames.feature.minigames.blueprint.R;
public final class BlueprintGarlandBinding implements ViewBinding {
    public final BlueprintGarlandCellBinding cellFive;
    public final BlueprintGarlandCellBinding cellFour;
    public final BlueprintGarlandCellBinding cellOne;
    public final BlueprintGarlandCellBinding cellSix;
    public final BlueprintGarlandCellBinding cellThree;
    public final BlueprintGarlandCellBinding cellTwo;
    public final FrameLayout garlandPanel;
    public final ImageView ivGarlandEmpty;
    public final GarlandRevealImageView ivGarlandFull;
    private final FrameLayout rootView;

    private BlueprintGarlandBinding(FrameLayout frameLayout, BlueprintGarlandCellBinding blueprintGarlandCellBinding, BlueprintGarlandCellBinding blueprintGarlandCellBinding2, BlueprintGarlandCellBinding blueprintGarlandCellBinding3, BlueprintGarlandCellBinding blueprintGarlandCellBinding4, BlueprintGarlandCellBinding blueprintGarlandCellBinding5, BlueprintGarlandCellBinding blueprintGarlandCellBinding6, FrameLayout frameLayout2, ImageView imageView, GarlandRevealImageView garlandRevealImageView) {
        this.rootView = frameLayout;
        this.cellFive = blueprintGarlandCellBinding;
        this.cellFour = blueprintGarlandCellBinding2;
        this.cellOne = blueprintGarlandCellBinding3;
        this.cellSix = blueprintGarlandCellBinding4;
        this.cellThree = blueprintGarlandCellBinding5;
        this.cellTwo = blueprintGarlandCellBinding6;
        this.garlandPanel = frameLayout2;
        this.ivGarlandEmpty = imageView;
        this.ivGarlandFull = garlandRevealImageView;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static BlueprintGarlandBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BlueprintGarlandBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.blueprint_garland, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static BlueprintGarlandBinding bind(View view) {
        int i = R.id.cell_five;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            BlueprintGarlandCellBinding bind = BlueprintGarlandCellBinding.bind(findChildViewById);
            i = R.id.cell_four;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                BlueprintGarlandCellBinding bind2 = BlueprintGarlandCellBinding.bind(findChildViewById2);
                i = R.id.cell_one;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    BlueprintGarlandCellBinding bind3 = BlueprintGarlandCellBinding.bind(findChildViewById3);
                    i = R.id.cell_six;
                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById4 != null) {
                        BlueprintGarlandCellBinding bind4 = BlueprintGarlandCellBinding.bind(findChildViewById4);
                        i = R.id.cell_three;
                        View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById5 != null) {
                            BlueprintGarlandCellBinding bind5 = BlueprintGarlandCellBinding.bind(findChildViewById5);
                            i = R.id.cell_two;
                            View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById6 != null) {
                                BlueprintGarlandCellBinding bind6 = BlueprintGarlandCellBinding.bind(findChildViewById6);
                                i = R.id.garland_panel;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout != null) {
                                    i = R.id.iv_garland_empty;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.iv_garland_full;
                                        GarlandRevealImageView garlandRevealImageView = (GarlandRevealImageView) ViewBindings.findChildViewById(view, i);
                                        if (garlandRevealImageView != null) {
                                            return new BlueprintGarlandBinding((FrameLayout) view, bind, bind2, bind3, bind4, bind5, bind6, frameLayout, imageView, garlandRevealImageView);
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
