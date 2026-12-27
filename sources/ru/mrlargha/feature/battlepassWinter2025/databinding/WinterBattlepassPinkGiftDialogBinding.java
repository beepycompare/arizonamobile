package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkGiftDialogBinding implements ViewBinding {
    public final CustomCardView rodinaGiftBackButton;
    public final FrameLayout rodinaGiftDialogRoot;
    public final TextView rodinaGiftError;
    public final CustomCardView rodinaGiftNextButton;
    public final TextView rodinaGiftNextText;
    public final EditText rodinaGiftNickname;
    public final WinterBattlepassPinkTariffChipBinding rodinaGiftTariff0;
    public final WinterBattlepassPinkTariffChipBinding rodinaGiftTariff1;
    public final WinterBattlepassPinkTariffChipBinding rodinaGiftTariff2;
    public final WinterBattlepassPinkTariffChipBinding rodinaGiftTariff3;
    public final LinearLayout rodinaGiftTariffs;
    public final TextView rodinaGiftText;
    private final FrameLayout rootView;

    private WinterBattlepassPinkGiftDialogBinding(FrameLayout frameLayout, CustomCardView customCardView, FrameLayout frameLayout2, TextView textView, CustomCardView customCardView2, TextView textView2, EditText editText, WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding, WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding2, WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding3, WinterBattlepassPinkTariffChipBinding winterBattlepassPinkTariffChipBinding4, LinearLayout linearLayout, TextView textView3) {
        this.rootView = frameLayout;
        this.rodinaGiftBackButton = customCardView;
        this.rodinaGiftDialogRoot = frameLayout2;
        this.rodinaGiftError = textView;
        this.rodinaGiftNextButton = customCardView2;
        this.rodinaGiftNextText = textView2;
        this.rodinaGiftNickname = editText;
        this.rodinaGiftTariff0 = winterBattlepassPinkTariffChipBinding;
        this.rodinaGiftTariff1 = winterBattlepassPinkTariffChipBinding2;
        this.rodinaGiftTariff2 = winterBattlepassPinkTariffChipBinding3;
        this.rodinaGiftTariff3 = winterBattlepassPinkTariffChipBinding4;
        this.rodinaGiftTariffs = linearLayout;
        this.rodinaGiftText = textView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkGiftDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkGiftDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_gift_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkGiftDialogBinding bind(View view) {
        View findChildViewById;
        int i = R.id.rodina_gift_back_button;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = R.id.rodina_gift_error;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.rodina_gift_next_button;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.rodina_gift_next_text;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.rodina_gift_nickname;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.rodina_gift_tariff_0))) != null) {
                            WinterBattlepassPinkTariffChipBinding bind = WinterBattlepassPinkTariffChipBinding.bind(findChildViewById);
                            i = R.id.rodina_gift_tariff_1;
                            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById2 != null) {
                                WinterBattlepassPinkTariffChipBinding bind2 = WinterBattlepassPinkTariffChipBinding.bind(findChildViewById2);
                                i = R.id.rodina_gift_tariff_2;
                                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById3 != null) {
                                    WinterBattlepassPinkTariffChipBinding bind3 = WinterBattlepassPinkTariffChipBinding.bind(findChildViewById3);
                                    i = R.id.rodina_gift_tariff_3;
                                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                                    if (findChildViewById4 != null) {
                                        WinterBattlepassPinkTariffChipBinding bind4 = WinterBattlepassPinkTariffChipBinding.bind(findChildViewById4);
                                        i = R.id.rodina_gift_tariffs;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.rodina_gift_text;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                return new WinterBattlepassPinkGiftDialogBinding(frameLayout, customCardView, frameLayout, textView, customCardView2, textView2, editText, bind, bind2, bind3, bind4, linearLayout, textView3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
