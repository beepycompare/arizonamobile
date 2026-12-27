package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class DonateAuctionLeaderCardBinding implements ViewBinding {
    public final TextView leaderAmount;
    public final DonateAuctionChipBinding leaderChip;
    public final ImageView leaderCurrency;
    public final DonateAuctionChipBinding leaderMeChip;
    public final TextView leaderName;
    public final TextView leaderTime;
    private final CustomCardView rootView;

    private DonateAuctionLeaderCardBinding(CustomCardView rootView, TextView leaderAmount, DonateAuctionChipBinding leaderChip, ImageView leaderCurrency, DonateAuctionChipBinding leaderMeChip, TextView leaderName, TextView leaderTime) {
        this.rootView = rootView;
        this.leaderAmount = leaderAmount;
        this.leaderChip = leaderChip;
        this.leaderCurrency = leaderCurrency;
        this.leaderMeChip = leaderMeChip;
        this.leaderName = leaderName;
        this.leaderTime = leaderTime;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionLeaderCardBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionLeaderCardBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_leader_card, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionLeaderCardBinding bind(View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.leader_amount;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.leader_chip))) != null) {
            DonateAuctionChipBinding bind = DonateAuctionChipBinding.bind(findChildViewById);
            i = R.id.leader_currency;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.leader_me_chip))) != null) {
                DonateAuctionChipBinding bind2 = DonateAuctionChipBinding.bind(findChildViewById2);
                i = R.id.leader_name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.leader_time;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new DonateAuctionLeaderCardBinding((CustomCardView) rootView, textView, bind, imageView, bind2, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
