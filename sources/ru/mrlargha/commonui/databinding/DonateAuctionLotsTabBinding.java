package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionLotsTabBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final TextView tabCount;
    public final CustomCardView tabCountBg;
    public final TextView tabTitle;

    private DonateAuctionLotsTabBinding(CustomCardView rootView, TextView tabCount, CustomCardView tabCountBg, TextView tabTitle) {
        this.rootView = rootView;
        this.tabCount = tabCount;
        this.tabCountBg = tabCountBg;
        this.tabTitle = tabTitle;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLotsTabBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLotsTabBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_lots_tab, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLotsTabBinding bind(View rootView) {
        int i = R.id.tab_count;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tab_count_bg;
            CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
            if (customCardView != null) {
                i = R.id.tab_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new DonateAuctionLotsTabBinding((CustomCardView) rootView, textView, customCardView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
