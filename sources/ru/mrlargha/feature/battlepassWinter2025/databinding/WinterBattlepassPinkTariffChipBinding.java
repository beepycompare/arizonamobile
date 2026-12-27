package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkTariffChipBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView tariffText;

    private WinterBattlepassPinkTariffChipBinding(CustomCardView customCardView, TextView textView) {
        this.rootView = customCardView;
        this.tariffText = textView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkTariffChipBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkTariffChipBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_tariff_chip, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkTariffChipBinding bind(View view) {
        int i = R.id.tariff_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new WinterBattlepassPinkTariffChipBinding((CustomCardView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
