package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightRatingPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final ImageView wildNightRatingBackground;
    public final TextView wildNightRatingEndSeason;
    public final TextView wildNightRatingFrozenState;
    public final CustomCardView wildNightRatingGlobalButton;
    public final TextView wildNightRatingGlobalText;
    public final RecyclerView wildNightRatingList;
    public final ProgressBar wildNightRatingLoading;
    public final CustomCardView wildNightRatingLocalButton;
    public final TextView wildNightRatingLocalText;
    public final CustomCardView wildNightRatingNext;
    public final FrameLayout wildNightRatingPageRoot;
    public final TextView wildNightRatingPageText;
    public final WildNightRatingItemBinding wildNightRatingPinned;
    public final CustomCardView wildNightRatingPrevious;
    public final TextView wildNightRatingPrizeCaption;
    public final CustomCardView wildNightRatingPrizeCard;
    public final ImageView wildNightRatingPrizeImage;
    public final TextView wildNightRatingPrizeTitle;
    public final CustomCardView wildNightRatingRetry;
    public final TextView wildNightRatingServerHeader;
    public final TextView wildNightRatingState;
    public final TextView wildNightRatingTimer;
    public final TextView wildNightRatingUpdated;

    private WildNightRatingPageBinding(FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, CustomCardView customCardView, TextView textView3, RecyclerView recyclerView, ProgressBar progressBar, CustomCardView customCardView2, TextView textView4, CustomCardView customCardView3, FrameLayout frameLayout2, TextView textView5, WildNightRatingItemBinding wildNightRatingItemBinding, CustomCardView customCardView4, TextView textView6, CustomCardView customCardView5, ImageView imageView2, TextView textView7, CustomCardView customCardView6, TextView textView8, TextView textView9, TextView textView10, TextView textView11) {
        this.rootView = frameLayout;
        this.wildNightRatingBackground = imageView;
        this.wildNightRatingEndSeason = textView;
        this.wildNightRatingFrozenState = textView2;
        this.wildNightRatingGlobalButton = customCardView;
        this.wildNightRatingGlobalText = textView3;
        this.wildNightRatingList = recyclerView;
        this.wildNightRatingLoading = progressBar;
        this.wildNightRatingLocalButton = customCardView2;
        this.wildNightRatingLocalText = textView4;
        this.wildNightRatingNext = customCardView3;
        this.wildNightRatingPageRoot = frameLayout2;
        this.wildNightRatingPageText = textView5;
        this.wildNightRatingPinned = wildNightRatingItemBinding;
        this.wildNightRatingPrevious = customCardView4;
        this.wildNightRatingPrizeCaption = textView6;
        this.wildNightRatingPrizeCard = customCardView5;
        this.wildNightRatingPrizeImage = imageView2;
        this.wildNightRatingPrizeTitle = textView7;
        this.wildNightRatingRetry = customCardView6;
        this.wildNightRatingServerHeader = textView8;
        this.wildNightRatingState = textView9;
        this.wildNightRatingTimer = textView10;
        this.wildNightRatingUpdated = textView11;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightRatingPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightRatingPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_rating_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightRatingPageBinding bind(View view) {
        View findChildViewById;
        int i = R.id.wild_night_rating_background;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.wild_night_rating_end_season;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wild_night_rating_frozen_state;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.wild_night_rating_global_button;
                    CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
                    if (customCardView != null) {
                        i = R.id.wild_night_rating_global_text;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.wild_night_rating_list;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                i = R.id.wild_night_rating_loading;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                if (progressBar != null) {
                                    i = R.id.wild_night_rating_local_button;
                                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                    if (customCardView2 != null) {
                                        i = R.id.wild_night_rating_local_text;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.wild_night_rating_next;
                                            CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                            if (customCardView3 != null) {
                                                FrameLayout frameLayout = (FrameLayout) view;
                                                i = R.id.wild_night_rating_page_text;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_rating_pinned))) != null) {
                                                    WildNightRatingItemBinding bind = WildNightRatingItemBinding.bind(findChildViewById);
                                                    i = R.id.wild_night_rating_previous;
                                                    CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                    if (customCardView4 != null) {
                                                        i = R.id.wild_night_rating_prize_caption;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView6 != null) {
                                                            i = R.id.wild_night_rating_prize_card;
                                                            CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                            if (customCardView5 != null) {
                                                                i = R.id.wild_night_rating_prize_image;
                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                if (imageView2 != null) {
                                                                    i = R.id.wild_night_rating_prize_title;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView7 != null) {
                                                                        i = R.id.wild_night_rating_retry;
                                                                        CustomCardView customCardView6 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                                                                        if (customCardView6 != null) {
                                                                            i = R.id.wild_night_rating_server_header;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.wild_night_rating_state;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.wild_night_rating_timer;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.wild_night_rating_updated;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView11 != null) {
                                                                                            return new WildNightRatingPageBinding(frameLayout, imageView, textView, textView2, customCardView, textView3, recyclerView, progressBar, customCardView2, textView4, customCardView3, frameLayout, textView5, bind, customCardView4, textView6, customCardView5, imageView2, textView7, customCardView6, textView8, textView9, textView10, textView11);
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
