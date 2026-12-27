package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class SettingsPerformanceWarningBinding implements ViewBinding {
    public final LinearLayout performanceWarningApplyButton;
    public final TextView performanceWarningMessage;
    public final LinearLayout performanceWarningResetButton;
    private final FrameLayout rootView;

    private SettingsPerformanceWarningBinding(FrameLayout rootView, LinearLayout performanceWarningApplyButton, TextView performanceWarningMessage, LinearLayout performanceWarningResetButton) {
        this.rootView = rootView;
        this.performanceWarningApplyButton = performanceWarningApplyButton;
        this.performanceWarningMessage = performanceWarningMessage;
        this.performanceWarningResetButton = performanceWarningResetButton;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static SettingsPerformanceWarningBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static SettingsPerformanceWarningBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.settings_performance_warning, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static SettingsPerformanceWarningBinding bind(View rootView) {
        int i = R.id.performance_warning_apply_button;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.performance_warning_message;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.performance_warning_reset_button;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    return new SettingsPerformanceWarningBinding((FrameLayout) rootView, linearLayout, textView, linearLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
