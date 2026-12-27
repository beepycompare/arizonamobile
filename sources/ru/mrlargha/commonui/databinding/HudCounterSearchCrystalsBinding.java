package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterSearchCrystalsBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final TextView tvSecond;

    private HudCounterSearchCrystalsBinding(FrameLayout rootView, TextView tvSecond) {
        this.rootView = rootView;
        this.tvSecond = tvSecond;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterSearchCrystalsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterSearchCrystalsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_search_crystals, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterSearchCrystalsBinding bind(View rootView) {
        int i = R.id.tv_second;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            return new HudCounterSearchCrystalsBinding((FrameLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
