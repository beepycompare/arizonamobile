package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WinterBattlepassPinkRatingLayoutBinding implements ViewBinding {
    public final TextView rodinaRatingEmptyState;
    public final CustomCardView rodinaRatingGlobalTab;
    public final TextView rodinaRatingGlobalTabText;
    public final TextView rodinaRatingHeaderName;
    public final TextView rodinaRatingHeaderServer;
    public final RecyclerView rodinaRatingList;
    public final CustomCardView rodinaRatingOwnRow;
    public final WinterBattlepassPinkRatingItemBinding rodinaRatingOwnRowContent;
    public final LinearLayout rodinaRatingPageRoot;
    public final CustomCardView rodinaRatingRemainingChip;
    public final TextView rodinaRatingRemainingText;
    public final CustomCardView rodinaRatingServerTab;
    public final TextView rodinaRatingServerTabText;
    public final CustomCardView rodinaRatingSummaryChip;
    public final TextView rodinaRatingSummaryText;
    public final TextView rodinaRatingUpdatedText;
    private final LinearLayout rootView;

    private WinterBattlepassPinkRatingLayoutBinding(LinearLayout linearLayout, TextView textView, CustomCardView customCardView, TextView textView2, TextView textView3, TextView textView4, RecyclerView recyclerView, CustomCardView customCardView2, WinterBattlepassPinkRatingItemBinding winterBattlepassPinkRatingItemBinding, LinearLayout linearLayout2, CustomCardView customCardView3, TextView textView5, CustomCardView customCardView4, TextView textView6, CustomCardView customCardView5, TextView textView7, TextView textView8) {
        this.rootView = linearLayout;
        this.rodinaRatingEmptyState = textView;
        this.rodinaRatingGlobalTab = customCardView;
        this.rodinaRatingGlobalTabText = textView2;
        this.rodinaRatingHeaderName = textView3;
        this.rodinaRatingHeaderServer = textView4;
        this.rodinaRatingList = recyclerView;
        this.rodinaRatingOwnRow = customCardView2;
        this.rodinaRatingOwnRowContent = winterBattlepassPinkRatingItemBinding;
        this.rodinaRatingPageRoot = linearLayout2;
        this.rodinaRatingRemainingChip = customCardView3;
        this.rodinaRatingRemainingText = textView5;
        this.rodinaRatingServerTab = customCardView4;
        this.rodinaRatingServerTabText = textView6;
        this.rodinaRatingSummaryChip = customCardView5;
        this.rodinaRatingSummaryText = textView7;
        this.rodinaRatingUpdatedText = textView8;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WinterBattlepassPinkRatingLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WinterBattlepassPinkRatingLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.winter_battlepass_pink_rating_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WinterBattlepassPinkRatingLayoutBinding bind(View view) {
        View findChildViewById;
        int i = R.id.rodina_rating_empty_state;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.rodina_rating_global_tab;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.rodina_rating_global_tab_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.rodina_rating_header_name;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.rodina_rating_header_server;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.rodina_rating_list;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.rodina_rating_own_row;
                                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                if (customCardView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.rodina_rating_own_row_content))) != null) {
                                    WinterBattlepassPinkRatingItemBinding bind = WinterBattlepassPinkRatingItemBinding.bind(findChildViewById);
                                    LinearLayout linearLayout = (LinearLayout) view;
                                    i = R.id.rodina_rating_remaining_chip;
                                    CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                    if (customCardView3 != null) {
                                        i = R.id.rodina_rating_remaining_text;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView5 != null) {
                                            i = R.id.rodina_rating_server_tab;
                                            CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                            if (customCardView4 != null) {
                                                i = R.id.rodina_rating_server_tab_text;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView6 != null) {
                                                    i = R.id.rodina_rating_summary_chip;
                                                    CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                    if (customCardView5 != null) {
                                                        i = R.id.rodina_rating_summary_text;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView7 != null) {
                                                            i = R.id.rodina_rating_updated_text;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView8 != null) {
                                                                return new WinterBattlepassPinkRatingLayoutBinding(linearLayout, textView, customCardView, textView2, textView3, textView4, recyclerView, customCardView2, bind, linearLayout, customCardView3, textView5, customCardView4, textView6, customCardView5, textView7, textView8);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
