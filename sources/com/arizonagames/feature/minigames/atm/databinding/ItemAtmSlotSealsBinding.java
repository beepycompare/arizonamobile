package com.arizonagames.feature.minigames.atm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.atm.R;
public final class ItemAtmSlotSealsBinding implements ViewBinding {
    public final ItemAtmSealCounterBinding counter;
    private final LinearLayout rootView;
    public final ImageView slotBill1;
    public final ImageView slotBody;
    public final FrameLayout tray;

    private ItemAtmSlotSealsBinding(LinearLayout linearLayout, ItemAtmSealCounterBinding itemAtmSealCounterBinding, ImageView imageView, ImageView imageView2, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.counter = itemAtmSealCounterBinding;
        this.slotBill1 = imageView;
        this.slotBody = imageView2;
        this.tray = frameLayout;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemAtmSlotSealsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAtmSlotSealsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_atm_slot_seals, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAtmSlotSealsBinding bind(View view) {
        int i = R.id.counter;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ItemAtmSealCounterBinding bind = ItemAtmSealCounterBinding.bind(findChildViewById);
            i = R.id.slotBill1;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.slotBody;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.tray;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        return new ItemAtmSlotSealsBinding((LinearLayout) view, bind, imageView, imageView2, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
