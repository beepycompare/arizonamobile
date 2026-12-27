package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightMainPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final CustomCardView wildNightMainBuyLevelsButton;
    public final LinearProgressIndicator wildNightMainExperienceProgress;
    public final TextView wildNightMainExperienceText;
    public final LinearLayout wildNightMainLeftFooter;
    public final TextView wildNightMainLevel;
    public final RecyclerView wildNightMainLevelItems;
    public final ImageView wildNightMainLogo;
    public final FrameLayout wildNightMainPageRoot;
    public final CustomCardView wildNightMainPassBadge;
    public final TextView wildNightMainPassBadgeText;
    public final CustomCardView wildNightMainPremiumAction;
    public final TextView wildNightMainPremiumActionText;
    public final CustomCardView wildNightMainPremiumLabel;
    public final CustomCardView wildNightMainRegularLabel;
    public final CustomCardView wildNightMainRemainingChip;
    public final TextView wildNightMainRemainingTime;
    public final ImageView wildNightMainSecretRewards;
    public final LinearLayout wildNightMainTopStatus;
    public final TextView wildNightMainTotalLevel;
    public final CustomCardView wildNightMainTotalLevelChip;

    private WildNightMainPageBinding(FrameLayout frameLayout, CustomCardView customCardView, LinearProgressIndicator linearProgressIndicator, TextView textView, LinearLayout linearLayout, TextView textView2, RecyclerView recyclerView, ImageView imageView, FrameLayout frameLayout2, CustomCardView customCardView2, TextView textView3, CustomCardView customCardView3, TextView textView4, CustomCardView customCardView4, CustomCardView customCardView5, CustomCardView customCardView6, TextView textView5, ImageView imageView2, LinearLayout linearLayout2, TextView textView6, CustomCardView customCardView7) {
        this.rootView = frameLayout;
        this.wildNightMainBuyLevelsButton = customCardView;
        this.wildNightMainExperienceProgress = linearProgressIndicator;
        this.wildNightMainExperienceText = textView;
        this.wildNightMainLeftFooter = linearLayout;
        this.wildNightMainLevel = textView2;
        this.wildNightMainLevelItems = recyclerView;
        this.wildNightMainLogo = imageView;
        this.wildNightMainPageRoot = frameLayout2;
        this.wildNightMainPassBadge = customCardView2;
        this.wildNightMainPassBadgeText = textView3;
        this.wildNightMainPremiumAction = customCardView3;
        this.wildNightMainPremiumActionText = textView4;
        this.wildNightMainPremiumLabel = customCardView4;
        this.wildNightMainRegularLabel = customCardView5;
        this.wildNightMainRemainingChip = customCardView6;
        this.wildNightMainRemainingTime = textView5;
        this.wildNightMainSecretRewards = imageView2;
        this.wildNightMainTopStatus = linearLayout2;
        this.wildNightMainTotalLevel = textView6;
        this.wildNightMainTotalLevelChip = customCardView7;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightMainPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightMainPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_main_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightMainPageBinding bind(View view) {
        int i = R.id.wild_night_main_buy_levels_button;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.wild_night_main_experience_progress;
            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(view, i);
            if (linearProgressIndicator != null) {
                i = R.id.wild_night_main_experience_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.wild_night_main_left_footer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.wild_night_main_level;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.wild_night_main_level_items;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.wild_night_main_logo;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    FrameLayout frameLayout = (FrameLayout) view;
                                    i = R.id.wild_night_main_pass_badge;
                                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                    if (customCardView2 != null) {
                                        i = R.id.wild_night_main_pass_badge_text;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.wild_night_main_premium_action;
                                            CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                            if (customCardView3 != null) {
                                                i = R.id.wild_night_main_premium_action_text;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.wild_night_main_premium_label;
                                                    CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                    if (customCardView4 != null) {
                                                        i = R.id.wild_night_main_regular_label;
                                                        CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                        if (customCardView5 != null) {
                                                            i = R.id.wild_night_main_remaining_chip;
                                                            CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                            if (customCardView6 != null) {
                                                                i = R.id.wild_night_main_remaining_time;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.wild_night_main_secret_rewards;
                                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                    if (imageView2 != null) {
                                                                        i = R.id.wild_night_main_top_status;
                                                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout2 != null) {
                                                                            i = R.id.wild_night_main_total_level;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.wild_night_main_total_level_chip;
                                                                                CustomCardView customCardView7 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                                if (customCardView7 != null) {
                                                                                    return new WildNightMainPageBinding(frameLayout, customCardView, linearProgressIndicator, textView, linearLayout, textView2, recyclerView, imageView, frameLayout, customCardView2, textView3, customCardView3, textView4, customCardView4, customCardView5, customCardView6, textView5, imageView2, linearLayout2, textView6, customCardView7);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
