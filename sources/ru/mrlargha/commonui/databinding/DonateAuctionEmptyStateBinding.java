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
public final class DonateAuctionEmptyStateBinding implements ViewBinding {
    public final ImageView emptyImage;
    public final TextView emptySubtitle;
    public final TextView emptyTitle;
    private final LinearLayout rootView;

    private DonateAuctionEmptyStateBinding(LinearLayout rootView, ImageView emptyImage, TextView emptySubtitle, TextView emptyTitle) {
        this.rootView = rootView;
        this.emptyImage = emptyImage;
        this.emptySubtitle = emptySubtitle;
        this.emptyTitle = emptyTitle;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DonateAuctionEmptyStateBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionEmptyStateBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_empty_state, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionEmptyStateBinding bind(View rootView) {
        int i = R.id.empty_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.empty_subtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.empty_title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new DonateAuctionEmptyStateBinding((LinearLayout) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
