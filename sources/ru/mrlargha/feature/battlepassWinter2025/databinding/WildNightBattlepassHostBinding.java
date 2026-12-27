package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightBattlepassHostBinding implements ViewBinding {
    public final WinterBattlepassLayoutBinding legacy;
    private final FrameLayout rootView;
    public final ImageView wildNightBackButton;
    public final FrameLayout wildNightBattlepassHost;
    public final LinearLayout wildNightCasesNavButton;
    public final ImageView wildNightCasesNavIcon;
    public final TextView wildNightCasesNavText;
    public final FrameLayout wildNightChrome;
    public final ImageView wildNightCurrencyAddButton;
    public final LinearLayout wildNightCurrencyContainer;
    public final TextView wildNightCurrencyText;
    public final WildNightLevelsPageBinding wildNightLevelsPage;
    public final LinearLayout wildNightMainNavButton;
    public final ImageView wildNightMainNavIcon;
    public final TextView wildNightMainNavText;
    public final WildNightMainPageBinding wildNightMainPage;
    public final WildNightModalBinding wildNightModal;
    public final LinearLayout wildNightNavigation;
    public final LinearLayout wildNightPassCoinsContainer;
    public final TextView wildNightPassCoinsText;
    public final WildNightPremiumPageBinding wildNightPremiumPage;
    public final LinearLayout wildNightRatingNavButton;
    public final ImageView wildNightRatingNavIcon;
    public final TextView wildNightRatingNavText;
    public final WildNightRatingPageBinding wildNightRatingPage;
    public final WildNightSecretRewardsPageBinding wildNightSecretRewardsPage;
    public final LinearLayout wildNightTasksNavButton;
    public final ImageView wildNightTasksNavIcon;
    public final TextView wildNightTasksNavText;
    public final WildNightTasksPageBinding wildNightTasksPage;

    private WildNightBattlepassHostBinding(FrameLayout frameLayout, WinterBattlepassLayoutBinding winterBattlepassLayoutBinding, ImageView imageView, FrameLayout frameLayout2, LinearLayout linearLayout, ImageView imageView2, TextView textView, FrameLayout frameLayout3, ImageView imageView3, LinearLayout linearLayout2, TextView textView2, WildNightLevelsPageBinding wildNightLevelsPageBinding, LinearLayout linearLayout3, ImageView imageView4, TextView textView3, WildNightMainPageBinding wildNightMainPageBinding, WildNightModalBinding wildNightModalBinding, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4, WildNightPremiumPageBinding wildNightPremiumPageBinding, LinearLayout linearLayout6, ImageView imageView5, TextView textView5, WildNightRatingPageBinding wildNightRatingPageBinding, WildNightSecretRewardsPageBinding wildNightSecretRewardsPageBinding, LinearLayout linearLayout7, ImageView imageView6, TextView textView6, WildNightTasksPageBinding wildNightTasksPageBinding) {
        this.rootView = frameLayout;
        this.legacy = winterBattlepassLayoutBinding;
        this.wildNightBackButton = imageView;
        this.wildNightBattlepassHost = frameLayout2;
        this.wildNightCasesNavButton = linearLayout;
        this.wildNightCasesNavIcon = imageView2;
        this.wildNightCasesNavText = textView;
        this.wildNightChrome = frameLayout3;
        this.wildNightCurrencyAddButton = imageView3;
        this.wildNightCurrencyContainer = linearLayout2;
        this.wildNightCurrencyText = textView2;
        this.wildNightLevelsPage = wildNightLevelsPageBinding;
        this.wildNightMainNavButton = linearLayout3;
        this.wildNightMainNavIcon = imageView4;
        this.wildNightMainNavText = textView3;
        this.wildNightMainPage = wildNightMainPageBinding;
        this.wildNightModal = wildNightModalBinding;
        this.wildNightNavigation = linearLayout4;
        this.wildNightPassCoinsContainer = linearLayout5;
        this.wildNightPassCoinsText = textView4;
        this.wildNightPremiumPage = wildNightPremiumPageBinding;
        this.wildNightRatingNavButton = linearLayout6;
        this.wildNightRatingNavIcon = imageView5;
        this.wildNightRatingNavText = textView5;
        this.wildNightRatingPage = wildNightRatingPageBinding;
        this.wildNightSecretRewardsPage = wildNightSecretRewardsPageBinding;
        this.wildNightTasksNavButton = linearLayout7;
        this.wildNightTasksNavIcon = imageView6;
        this.wildNightTasksNavText = textView6;
        this.wildNightTasksPage = wildNightTasksPageBinding;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightBattlepassHostBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightBattlepassHostBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_battlepass_host, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightBattlepassHostBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        int i = R.id.legacy;
        View findChildViewById6 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById6 != null) {
            WinterBattlepassLayoutBinding bind = WinterBattlepassLayoutBinding.bind(findChildViewById6);
            i = R.id.wild_night_back_button;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.wild_night_cases_nav_button;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.wild_night_cases_nav_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.wild_night_cases_nav_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.wild_night_chrome;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                            if (frameLayout2 != null) {
                                i = R.id.wild_night_currency_add_button;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView3 != null) {
                                    i = R.id.wild_night_currency_container;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.wild_night_currency_text;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_levels_page))) != null) {
                                            WildNightLevelsPageBinding bind2 = WildNightLevelsPageBinding.bind(findChildViewById);
                                            i = R.id.wild_night_main_nav_button;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.wild_night_main_nav_icon;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView4 != null) {
                                                    i = R.id.wild_night_main_nav_text;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView3 != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.wild_night_main_page))) != null) {
                                                        WildNightMainPageBinding bind3 = WildNightMainPageBinding.bind(findChildViewById2);
                                                        i = R.id.wild_night_modal;
                                                        View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                                        if (findChildViewById7 != null) {
                                                            WildNightModalBinding bind4 = WildNightModalBinding.bind(findChildViewById7);
                                                            i = R.id.wild_night_navigation;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.wild_night_pass_coins_container;
                                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                if (linearLayout5 != null) {
                                                                    i = R.id.wild_night_pass_coins_text;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.wild_night_premium_page))) != null) {
                                                                        WildNightPremiumPageBinding bind5 = WildNightPremiumPageBinding.bind(findChildViewById3);
                                                                        i = R.id.wild_night_rating_nav_button;
                                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout6 != null) {
                                                                            i = R.id.wild_night_rating_nav_icon;
                                                                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (imageView5 != null) {
                                                                                i = R.id.wild_night_rating_nav_text;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.wild_night_rating_page))) != null) {
                                                                                    WildNightRatingPageBinding bind6 = WildNightRatingPageBinding.bind(findChildViewById4);
                                                                                    i = R.id.wild_night_secret_rewards_page;
                                                                                    View findChildViewById8 = ViewBindings.findChildViewById(view, i);
                                                                                    if (findChildViewById8 != null) {
                                                                                        WildNightSecretRewardsPageBinding bind7 = WildNightSecretRewardsPageBinding.bind(findChildViewById8);
                                                                                        i = R.id.wild_night_tasks_nav_button;
                                                                                        LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (linearLayout7 != null) {
                                                                                            i = R.id.wild_night_tasks_nav_icon;
                                                                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                            if (imageView6 != null) {
                                                                                                i = R.id.wild_night_tasks_nav_text;
                                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView6 != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.wild_night_tasks_page))) != null) {
                                                                                                    return new WildNightBattlepassHostBinding(frameLayout, bind, imageView, frameLayout, linearLayout, imageView2, textView, frameLayout2, imageView3, linearLayout2, textView2, bind2, linearLayout3, imageView4, textView3, bind3, bind4, linearLayout4, linearLayout5, textView4, bind5, linearLayout6, imageView5, textView5, bind6, bind7, linearLayout7, imageView6, textView6, WildNightTasksPageBinding.bind(findChildViewById5));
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
