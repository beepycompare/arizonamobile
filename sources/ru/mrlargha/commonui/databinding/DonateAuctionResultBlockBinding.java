package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionResultBlockBinding implements ViewBinding {
    public final CustomCardView resultBlockCard;
    public final TextView resultNextTimer;
    public final ImageView resultPrimaryIcon;
    public final TextView resultPrimaryLabel;
    public final TextView resultPrimaryNote;
    public final TextView resultPrimaryValue;
    public final LinearLayout resultSecondary;
    public final TextView resultSecondaryValue;
    private final CustomCardView rootView;

    private DonateAuctionResultBlockBinding(CustomCardView rootView, CustomCardView resultBlockCard, TextView resultNextTimer, ImageView resultPrimaryIcon, TextView resultPrimaryLabel, TextView resultPrimaryNote, TextView resultPrimaryValue, LinearLayout resultSecondary, TextView resultSecondaryValue) {
        this.rootView = rootView;
        this.resultBlockCard = resultBlockCard;
        this.resultNextTimer = resultNextTimer;
        this.resultPrimaryIcon = resultPrimaryIcon;
        this.resultPrimaryLabel = resultPrimaryLabel;
        this.resultPrimaryNote = resultPrimaryNote;
        this.resultPrimaryValue = resultPrimaryValue;
        this.resultSecondary = resultSecondary;
        this.resultSecondaryValue = resultSecondaryValue;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionResultBlockBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionResultBlockBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_result_block, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionResultBlockBinding bind(View rootView) {
        CustomCardView customCardView = (CustomCardView) rootView;
        int i = R.id.result_next_timer;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.result_primary_icon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.result_primary_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.result_primary_note;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.result_primary_value;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.result_secondary;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.result_secondary_value;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    return new DonateAuctionResultBlockBinding(customCardView, customCardView, textView, imageView, textView2, textView3, textView4, linearLayout, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
