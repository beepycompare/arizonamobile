package ru.mrlargha.feature.event.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.event.R;
public final class EventActivityItemBinding implements ViewBinding {
    public final CustomCardView action;
    public final TextView actionText;
    public final TextView description;
    public final TextView players;
    public final LinearLayout playersContainer;
    public final EventActivityRewardItemBinding reward1;
    public final EventActivityRewardItemBinding reward2;
    public final EventActivityRewardItemBinding reward3;
    public final LinearLayout rewards;
    private final FrameLayout rootView;
    public final ImageView scene;
    public final TextView title;

    private EventActivityItemBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, EventActivityRewardItemBinding eventActivityRewardItemBinding, EventActivityRewardItemBinding eventActivityRewardItemBinding2, EventActivityRewardItemBinding eventActivityRewardItemBinding3, LinearLayout linearLayout2, ImageView imageView, TextView textView4) {
        this.rootView = frameLayout;
        this.action = customCardView;
        this.actionText = textView;
        this.description = textView2;
        this.players = textView3;
        this.playersContainer = linearLayout;
        this.reward1 = eventActivityRewardItemBinding;
        this.reward2 = eventActivityRewardItemBinding2;
        this.reward3 = eventActivityRewardItemBinding3;
        this.rewards = linearLayout2;
        this.scene = imageView;
        this.title = textView4;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static EventActivityItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EventActivityItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.event_activity_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventActivityItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.action;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.action_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.description;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.players;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.players_container;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.reward1))) != null) {
                            EventActivityRewardItemBinding bind = EventActivityRewardItemBinding.bind(findChildViewById);
                            i = R.id.reward2;
                            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById2 != null) {
                                EventActivityRewardItemBinding bind2 = EventActivityRewardItemBinding.bind(findChildViewById2);
                                i = R.id.reward3;
                                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById3 != null) {
                                    EventActivityRewardItemBinding bind3 = EventActivityRewardItemBinding.bind(findChildViewById3);
                                    i = R.id.rewards;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.scene;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView != null) {
                                            i = R.id.title;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                return new EventActivityItemBinding((FrameLayout) view, customCardView, textView, textView2, textView3, linearLayout, bind, bind2, bind3, linearLayout2, imageView, textView4);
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
