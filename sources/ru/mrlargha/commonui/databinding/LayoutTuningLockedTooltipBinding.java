package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class LayoutTuningLockedTooltipBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView tvText;
    public final TextView tvTitle;

    private LayoutTuningLockedTooltipBinding(LinearLayout rootView, TextView tvText, TextView tvTitle) {
        this.rootView = rootView;
        this.tvText = tvText;
        this.tvTitle = tvTitle;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutTuningLockedTooltipBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutTuningLockedTooltipBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_tuning_locked_tooltip, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutTuningLockedTooltipBinding bind(View rootView) {
        int i = R.id.tvText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tvTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                return new LayoutTuningLockedTooltipBinding((LinearLayout) rootView, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
