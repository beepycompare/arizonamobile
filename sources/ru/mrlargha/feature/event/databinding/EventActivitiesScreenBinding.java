package ru.mrlargha.feature.event.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.event.R;
public final class EventActivitiesScreenBinding implements ViewBinding {
    public final TextView bonfireBoxes;
    public final CustomCardView bonfireInfo;
    public final CustomCardView bonfireProgress;
    private final LinearLayout rootView;
    public final RecyclerView rvActivities;

    private EventActivitiesScreenBinding(LinearLayout linearLayout, TextView textView, CustomCardView customCardView, CustomCardView customCardView2, RecyclerView recyclerView) {
        this.rootView = linearLayout;
        this.bonfireBoxes = textView;
        this.bonfireInfo = customCardView;
        this.bonfireProgress = customCardView2;
        this.rvActivities = recyclerView;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventActivitiesScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EventActivitiesScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.event_activities_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventActivitiesScreenBinding bind(View view) {
        int i = R.id.bonfire_boxes;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.bonfire_info;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
            if (customCardView != null) {
                i = R.id.bonfire_progress;
                CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(view, i);
                if (customCardView2 != null) {
                    i = R.id.rv_activities;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        return new EventActivitiesScreenBinding((LinearLayout) view, textView, customCardView, customCardView2, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
