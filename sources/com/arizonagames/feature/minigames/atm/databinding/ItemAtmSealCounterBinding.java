package com.arizonagames.feature.minigames.atm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.atm.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class ItemAtmSealCounterBinding implements ViewBinding {
    public final TextView counterText;
    private final CustomCardView rootView;

    private ItemAtmSealCounterBinding(CustomCardView customCardView, TextView textView) {
        this.rootView = customCardView;
        this.counterText = textView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static ItemAtmSealCounterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAtmSealCounterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_atm_seal_counter, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAtmSealCounterBinding bind(View view) {
        int i = R.id.counterText;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new ItemAtmSealCounterBinding((CustomCardView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
