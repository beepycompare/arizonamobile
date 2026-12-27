package com.arizonagames.feature.arizona.moonbonuses.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.moonbonuses.R;
public final class MoonBonusesScreenBinding implements ViewBinding {
    public final MoonBonusCardBinding moonBonusCardBarrier;
    public final MoonBonusCardBinding moonBonusCardDouble;
    public final MoonBonusCardBinding moonBonusCardFast;
    public final MoonBonusCardBinding moonBonusCardMagnet;
    public final FrameLayout moonBonusesPanel;
    public final FrameLayout moonBonusesRoot;
    private final FrameLayout rootView;

    private MoonBonusesScreenBinding(FrameLayout frameLayout, MoonBonusCardBinding moonBonusCardBinding, MoonBonusCardBinding moonBonusCardBinding2, MoonBonusCardBinding moonBonusCardBinding3, MoonBonusCardBinding moonBonusCardBinding4, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.rootView = frameLayout;
        this.moonBonusCardBarrier = moonBonusCardBinding;
        this.moonBonusCardDouble = moonBonusCardBinding2;
        this.moonBonusCardFast = moonBonusCardBinding3;
        this.moonBonusCardMagnet = moonBonusCardBinding4;
        this.moonBonusesPanel = frameLayout2;
        this.moonBonusesRoot = frameLayout3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static MoonBonusesScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MoonBonusesScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.moon_bonuses_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static MoonBonusesScreenBinding bind(View view) {
        int i = R.id.moon_bonus_card_barrier;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            MoonBonusCardBinding bind = MoonBonusCardBinding.bind(findChildViewById);
            i = R.id.moon_bonus_card_double;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                MoonBonusCardBinding bind2 = MoonBonusCardBinding.bind(findChildViewById2);
                i = R.id.moon_bonus_card_fast;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    MoonBonusCardBinding bind3 = MoonBonusCardBinding.bind(findChildViewById3);
                    i = R.id.moon_bonus_card_magnet;
                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById4 != null) {
                        MoonBonusCardBinding bind4 = MoonBonusCardBinding.bind(findChildViewById4);
                        i = R.id.moon_bonuses_panel;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            FrameLayout frameLayout2 = (FrameLayout) view;
                            return new MoonBonusesScreenBinding(frameLayout2, bind, bind2, bind3, bind4, frameLayout, frameLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
