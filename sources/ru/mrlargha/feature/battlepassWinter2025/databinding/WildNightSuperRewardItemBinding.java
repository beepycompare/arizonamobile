package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightSuperRewardItemBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final CustomCardView wildNightSuperRewardAction;
    public final TextView wildNightSuperRewardActionText;
    public final CustomCardView wildNightSuperRewardCard;
    public final ImageView wildNightSuperRewardImage;
    public final CustomCardView wildNightSuperRewardInfo;
    public final CustomCardView wildNightSuperRewardLabel;
    public final TextView wildNightSuperRewardLabelText;
    public final TextView wildNightSuperRewardLevel;
    public final View wildNightSuperRewardLineAfter;
    public final View wildNightSuperRewardLineBefore;
    public final ImageView wildNightSuperRewardLock;
    public final ImageView wildNightSuperRewardMarker;
    public final LinearLayout wildNightSuperRewardReceived;
    public final TextView wildNightSuperRewardTitle;

    private WildNightSuperRewardItemBinding(LinearLayout linearLayout, CustomCardView customCardView, TextView textView, CustomCardView customCardView2, ImageView imageView, CustomCardView customCardView3, CustomCardView customCardView4, TextView textView2, TextView textView3, View view, View view2, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, TextView textView4) {
        this.rootView = linearLayout;
        this.wildNightSuperRewardAction = customCardView;
        this.wildNightSuperRewardActionText = textView;
        this.wildNightSuperRewardCard = customCardView2;
        this.wildNightSuperRewardImage = imageView;
        this.wildNightSuperRewardInfo = customCardView3;
        this.wildNightSuperRewardLabel = customCardView4;
        this.wildNightSuperRewardLabelText = textView2;
        this.wildNightSuperRewardLevel = textView3;
        this.wildNightSuperRewardLineAfter = view;
        this.wildNightSuperRewardLineBefore = view2;
        this.wildNightSuperRewardLock = imageView2;
        this.wildNightSuperRewardMarker = imageView3;
        this.wildNightSuperRewardReceived = linearLayout2;
        this.wildNightSuperRewardTitle = textView4;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WildNightSuperRewardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightSuperRewardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_super_reward_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightSuperRewardItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.wild_night_super_reward_action;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.wild_night_super_reward_action_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.wild_night_super_reward_card;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.wild_night_super_reward_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.wild_night_super_reward_info;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                        if (customCardView3 != null) {
                            i = R.id.wild_night_super_reward_label;
                            CustomCardView customCardView4 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                            if (customCardView4 != null) {
                                i = R.id.wild_night_super_reward_label_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.wild_night_super_reward_level;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.wild_night_super_reward_line_after))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.wild_night_super_reward_line_before))) != null) {
                                        i = R.id.wild_night_super_reward_lock;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.wild_night_super_reward_marker;
                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView3 != null) {
                                                i = R.id.wild_night_super_reward_received;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout != null) {
                                                    i = R.id.wild_night_super_reward_title;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        return new WildNightSuperRewardItemBinding((LinearLayout) view, customCardView, textView, customCardView2, imageView, customCardView3, customCardView4, textView2, textView3, findChildViewById, findChildViewById2, imageView2, imageView3, linearLayout, textView4);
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
