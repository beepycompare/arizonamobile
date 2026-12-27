package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class HudStopAnimationHintBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView stopAnimationText;

    private HudStopAnimationHintBinding(CustomCardView rootView, TextView stopAnimationText) {
        this.rootView = rootView;
        this.stopAnimationText = stopAnimationText;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static HudStopAnimationHintBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudStopAnimationHintBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_stop_animation_hint, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudStopAnimationHintBinding bind(View rootView) {
        int i = R.id.stop_animation_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            return new HudStopAnimationHintBinding((CustomCardView) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
