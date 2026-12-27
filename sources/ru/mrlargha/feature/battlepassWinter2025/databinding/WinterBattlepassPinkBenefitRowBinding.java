package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkBenefitRowBinding implements ViewBinding {
    public final CustomCardView benefitBadge;
    public final TextView benefitBadgeText;
    public final TextView benefitText;
    private final LinearLayout rootView;

    private WinterBattlepassPinkBenefitRowBinding(LinearLayout linearLayout, CustomCardView customCardView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.benefitBadge = customCardView;
        this.benefitBadgeText = textView;
        this.benefitText = textView2;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkBenefitRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkBenefitRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_benefit_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkBenefitRowBinding bind(View view) {
        int i = R.id.benefit_badge;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.benefit_badge_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.benefit_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new WinterBattlepassPinkBenefitRowBinding((LinearLayout) view, customCardView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
