package ru.mrlargha.feature.event.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.event.R;
public final class EventScreenBinding implements ViewBinding {
    public final EventActivitiesScreenBinding activities;
    public final LinearLayout bg;
    public final ConstraintLayout easterBattlepassChoose;
    public final EventEventsScreenBinding events;
    public final TextView infoText;
    public final FrameLayout infoTextBg;
    public final EventMainScreenBinding main;
    public final EventRatingScreenBinding rating;
    public final EventMainResultScreenBinding resultMain;
    private final ConstraintLayout rootView;
    public final EventShipScreenBinding ship;
    public final EventShopSceenBinding shop;
    public final EventTaskScreenBinding task;
    public final EventTopbarBinding topElements;
    public final EventTradersScreenBinding traders;
    public final EventVideoScreenBinding video;

    private EventScreenBinding(ConstraintLayout constraintLayout, EventActivitiesScreenBinding eventActivitiesScreenBinding, LinearLayout linearLayout, ConstraintLayout constraintLayout2, EventEventsScreenBinding eventEventsScreenBinding, TextView textView, FrameLayout frameLayout, EventMainScreenBinding eventMainScreenBinding, EventRatingScreenBinding eventRatingScreenBinding, EventMainResultScreenBinding eventMainResultScreenBinding, EventShipScreenBinding eventShipScreenBinding, EventShopSceenBinding eventShopSceenBinding, EventTaskScreenBinding eventTaskScreenBinding, EventTopbarBinding eventTopbarBinding, EventTradersScreenBinding eventTradersScreenBinding, EventVideoScreenBinding eventVideoScreenBinding) {
        this.rootView = constraintLayout;
        this.activities = eventActivitiesScreenBinding;
        this.bg = linearLayout;
        this.easterBattlepassChoose = constraintLayout2;
        this.events = eventEventsScreenBinding;
        this.infoText = textView;
        this.infoTextBg = frameLayout;
        this.main = eventMainScreenBinding;
        this.rating = eventRatingScreenBinding;
        this.resultMain = eventMainResultScreenBinding;
        this.ship = eventShipScreenBinding;
        this.shop = eventShopSceenBinding;
        this.task = eventTaskScreenBinding;
        this.topElements = eventTopbarBinding;
        this.traders = eventTradersScreenBinding;
        this.video = eventVideoScreenBinding;
    }

    @Override
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static EventScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EventScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.event_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventScreenBinding bind(View view) {
        View findChildViewById;
        int i = R.id.activities;
        View findChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById2 != null) {
            EventActivitiesScreenBinding bind = EventActivitiesScreenBinding.bind(findChildViewById2);
            i = R.id.bg;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.events;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    EventEventsScreenBinding bind2 = EventEventsScreenBinding.bind(findChildViewById3);
                    i = R.id.info_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.info_text_bg;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.main))) != null) {
                            EventMainScreenBinding bind3 = EventMainScreenBinding.bind(findChildViewById);
                            i = R.id.rating;
                            View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                            if (findChildViewById4 != null) {
                                EventRatingScreenBinding bind4 = EventRatingScreenBinding.bind(findChildViewById4);
                                i = R.id.result_main;
                                View findChildViewById5 = ViewBindings.findChildViewById(view, i);
                                if (findChildViewById5 != null) {
                                    EventMainResultScreenBinding bind5 = EventMainResultScreenBinding.bind(findChildViewById5);
                                    i = R.id.ship;
                                    View findChildViewById6 = ViewBindings.findChildViewById(view, i);
                                    if (findChildViewById6 != null) {
                                        EventShipScreenBinding bind6 = EventShipScreenBinding.bind(findChildViewById6);
                                        i = R.id.shop;
                                        View findChildViewById7 = ViewBindings.findChildViewById(view, i);
                                        if (findChildViewById7 != null) {
                                            EventShopSceenBinding bind7 = EventShopSceenBinding.bind(findChildViewById7);
                                            i = R.id.task;
                                            View findChildViewById8 = ViewBindings.findChildViewById(view, i);
                                            if (findChildViewById8 != null) {
                                                EventTaskScreenBinding bind8 = EventTaskScreenBinding.bind(findChildViewById8);
                                                i = R.id.top_elements;
                                                View findChildViewById9 = ViewBindings.findChildViewById(view, i);
                                                if (findChildViewById9 != null) {
                                                    EventTopbarBinding bind9 = EventTopbarBinding.bind(findChildViewById9);
                                                    i = R.id.traders;
                                                    View findChildViewById10 = ViewBindings.findChildViewById(view, i);
                                                    if (findChildViewById10 != null) {
                                                        EventTradersScreenBinding bind10 = EventTradersScreenBinding.bind(findChildViewById10);
                                                        i = R.id.video;
                                                        View findChildViewById11 = ViewBindings.findChildViewById(view, i);
                                                        if (findChildViewById11 != null) {
                                                            return new EventScreenBinding(constraintLayout, bind, linearLayout, constraintLayout, bind2, textView, frameLayout, bind3, bind4, bind5, bind6, bind7, bind8, bind9, bind10, EventVideoScreenBinding.bind(findChildViewById11));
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
