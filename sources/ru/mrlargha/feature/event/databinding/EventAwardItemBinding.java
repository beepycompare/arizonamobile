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
import ru.mrlargha.feature.event.R;
public final class EventAwardItemBinding implements ViewBinding {
    public final TextView button;
    public final ImageView itemLevelIcUsually;
    public final TextView itemLevelNameUsually;
    public final FrameLayout itemLevelUsuallyContainer;
    public final FrameLayout itemLevelUsuallyContainerFull;
    public final TextView levelText;
    public final FrameLayout locked;
    public final LinearLayout received;
    private final LinearLayout rootView;
    public final TextView tvErrorText;
    public final View viewAfterLevel;
    public final View viewBeforeLevel;

    private EventAwardItemBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView3, FrameLayout frameLayout3, LinearLayout linearLayout2, TextView textView4, View view, View view2) {
        this.rootView = linearLayout;
        this.button = textView;
        this.itemLevelIcUsually = imageView;
        this.itemLevelNameUsually = textView2;
        this.itemLevelUsuallyContainer = frameLayout;
        this.itemLevelUsuallyContainerFull = frameLayout2;
        this.levelText = textView3;
        this.locked = frameLayout3;
        this.received = linearLayout2;
        this.tvErrorText = textView4;
        this.viewAfterLevel = view;
        this.viewBeforeLevel = view2;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventAwardItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EventAwardItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.event_award_item, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventAwardItemBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.button;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.item_level_ic_usually;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.item_level_name_usually;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.item_level_usually_container;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.item_level_usually_container_full;
                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout2 != null) {
                            i = R.id.level_text;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.locked;
                                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout3 != null) {
                                    i = R.id.received;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.tv_error_text;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_after_level))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_before_level))) != null) {
                                            return new EventAwardItemBinding((LinearLayout) view, textView, imageView, textView2, frameLayout, frameLayout2, textView3, frameLayout3, linearLayout, textView4, findChildViewById, findChildViewById2);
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
