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
public final class EventTraderItemBinding implements ViewBinding {
    public final CustomCardView action;
    public final TextView actionText;
    public final ImageView art;
    public final TextView description;
    public final EventPriseItemEventBinding item1;
    public final EventPriseItemEventBinding item2;
    public final EventPriseItemEventBinding item3;
    public final LinearLayout items;
    private final FrameLayout rootView;
    public final TextView title;

    private EventTraderItemBinding(FrameLayout frameLayout, CustomCardView customCardView, TextView textView, ImageView imageView, TextView textView2, EventPriseItemEventBinding eventPriseItemEventBinding, EventPriseItemEventBinding eventPriseItemEventBinding2, EventPriseItemEventBinding eventPriseItemEventBinding3, LinearLayout linearLayout, TextView textView3) {
        this.rootView = frameLayout;
        this.action = customCardView;
        this.actionText = textView;
        this.art = imageView;
        this.description = textView2;
        this.item1 = eventPriseItemEventBinding;
        this.item2 = eventPriseItemEventBinding2;
        this.item3 = eventPriseItemEventBinding3;
        this.items = linearLayout;
        this.title = textView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static EventTraderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EventTraderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.event_trader_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventTraderItemBinding bind(View view) {
        View findChildViewById;
        int i = R.id.action;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.action_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.art;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.description;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.item1))) != null) {
                        EventPriseItemEventBinding bind = EventPriseItemEventBinding.bind(findChildViewById);
                        i = R.id.item2;
                        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById2 != null) {
                            EventPriseItemEventBinding bind2 = EventPriseItemEventBinding.bind(findChildViewById2);
                            i = R.id.item3;
                            View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById3 != null) {
                                EventPriseItemEventBinding bind3 = EventPriseItemEventBinding.bind(findChildViewById3);
                                i = R.id.items;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        return new EventTraderItemBinding((FrameLayout) view, customCardView, textView, imageView, textView2, bind, bind2, bind3, linearLayout, textView3);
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
