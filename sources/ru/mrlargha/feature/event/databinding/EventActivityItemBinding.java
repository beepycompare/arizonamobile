package ru.mrlargha.feature.event.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.event.R;
public final class EventActivityItemBinding implements ViewBinding {
    public final TextView actionText;
    public final ImageView cardBg;
    public final TextView description;
    public final EventActivityRewardItemBinding reward1;
    public final EventActivityRewardItemBinding reward2;
    public final EventActivityRewardItemBinding reward3;
    private final FrameLayout rootView;
    public final ImageView scene;
    public final TextView title;

    private EventActivityItemBinding(FrameLayout frameLayout, TextView textView, ImageView imageView, TextView textView2, EventActivityRewardItemBinding eventActivityRewardItemBinding, EventActivityRewardItemBinding eventActivityRewardItemBinding2, EventActivityRewardItemBinding eventActivityRewardItemBinding3, ImageView imageView2, TextView textView3) {
        this.rootView = frameLayout;
        this.actionText = textView;
        this.cardBg = imageView;
        this.description = textView2;
        this.reward1 = eventActivityRewardItemBinding;
        this.reward2 = eventActivityRewardItemBinding2;
        this.reward3 = eventActivityRewardItemBinding3;
        this.scene = imageView2;
        this.title = textView3;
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
        int i = R.id.action_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.card_bg;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.description;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.reward1))) != null) {
                    EventActivityRewardItemBinding bind = EventActivityRewardItemBinding.bind(findChildViewById);
                    i = R.id.reward2;
                    View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById2 != null) {
                        EventActivityRewardItemBinding bind2 = EventActivityRewardItemBinding.bind(findChildViewById2);
                        i = R.id.reward3;
                        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById3 != null) {
                            EventActivityRewardItemBinding bind3 = EventActivityRewardItemBinding.bind(findChildViewById3);
                            i = R.id.scene;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    return new EventActivityItemBinding((FrameLayout) view, textView, imageView, textView2, bind, bind2, bind3, imageView2, textView3);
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
