package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class HudCounterPlagueShipCrewItemBinding implements ViewBinding {
    public final CustomCardView crewCard;
    public final ImageView ivPortrait;
    private final CustomCardView rootView;
    public final TextView tvHp;

    private HudCounterPlagueShipCrewItemBinding(CustomCardView rootView, CustomCardView crewCard, ImageView ivPortrait, TextView tvHp) {
        this.rootView = rootView;
        this.crewCard = crewCard;
        this.ivPortrait = ivPortrait;
        this.tvHp = tvHp;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static HudCounterPlagueShipCrewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterPlagueShipCrewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_plague_ship_crew_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterPlagueShipCrewItemBinding bind(View rootView) {
        CustomCardView customCardView = (CustomCardView) rootView;
        int i = R.id.iv_portrait;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tv_hp;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new HudCounterPlagueShipCrewItemBinding(customCardView, customCardView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
