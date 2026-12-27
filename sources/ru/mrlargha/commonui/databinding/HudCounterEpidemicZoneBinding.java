package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class HudCounterEpidemicZoneBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final HudCounterEpidemicZoneTaskBinding taskDisinfection;
    public final HudCounterEpidemicZoneTaskBinding taskDisposal;
    public final HudCounterEpidemicZoneTaskBinding taskExpressTests;
    public final HudCounterEpidemicZoneTaskBinding taskPatientZero;
    public final TextView tvTime;

    private HudCounterEpidemicZoneBinding(FrameLayout rootView, HudCounterEpidemicZoneTaskBinding taskDisinfection, HudCounterEpidemicZoneTaskBinding taskDisposal, HudCounterEpidemicZoneTaskBinding taskExpressTests, HudCounterEpidemicZoneTaskBinding taskPatientZero, TextView tvTime) {
        this.rootView = rootView;
        this.taskDisinfection = taskDisinfection;
        this.taskDisposal = taskDisposal;
        this.taskExpressTests = taskExpressTests;
        this.taskPatientZero = taskPatientZero;
        this.tvTime = tvTime;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static HudCounterEpidemicZoneBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static HudCounterEpidemicZoneBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.hud_counter_epidemic_zone, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static HudCounterEpidemicZoneBinding bind(View rootView) {
        int i = R.id.task_disinfection;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            HudCounterEpidemicZoneTaskBinding bind = HudCounterEpidemicZoneTaskBinding.bind(findChildViewById);
            i = R.id.task_disposal;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById2 != null) {
                HudCounterEpidemicZoneTaskBinding bind2 = HudCounterEpidemicZoneTaskBinding.bind(findChildViewById2);
                i = R.id.task_express_tests;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (findChildViewById3 != null) {
                    HudCounterEpidemicZoneTaskBinding bind3 = HudCounterEpidemicZoneTaskBinding.bind(findChildViewById3);
                    i = R.id.task_patient_zero;
                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, i);
                    if (findChildViewById4 != null) {
                        HudCounterEpidemicZoneTaskBinding bind4 = HudCounterEpidemicZoneTaskBinding.bind(findChildViewById4);
                        i = R.id.tv_time;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new HudCounterEpidemicZoneBinding((FrameLayout) rootView, bind, bind2, bind3, bind4, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
