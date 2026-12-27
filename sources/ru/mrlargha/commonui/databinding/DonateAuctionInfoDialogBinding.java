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
public final class DonateAuctionInfoDialogBinding implements ViewBinding {
    public final TextView infoAbout;
    public final TextView infoAboutTitle;
    public final LinearLayout infoBonuses;
    public final TextView infoBonusesTitle;
    public final DonateAuctionDialogCloseBinding infoClose;
    public final DonateAuctionChipBinding infoCounterChip;
    public final ImageView infoImage;
    public final LinearLayout infoSpecs;
    public final TextView infoSpecsTitle;
    public final TextView infoTitle;
    public final TextView infoWarning;
    public final TextView infoWarningTitle;
    private final CustomCardView rootView;

    private DonateAuctionInfoDialogBinding(CustomCardView rootView, TextView infoAbout, TextView infoAboutTitle, LinearLayout infoBonuses, TextView infoBonusesTitle, DonateAuctionDialogCloseBinding infoClose, DonateAuctionChipBinding infoCounterChip, ImageView infoImage, LinearLayout infoSpecs, TextView infoSpecsTitle, TextView infoTitle, TextView infoWarning, TextView infoWarningTitle) {
        this.rootView = rootView;
        this.infoAbout = infoAbout;
        this.infoAboutTitle = infoAboutTitle;
        this.infoBonuses = infoBonuses;
        this.infoBonusesTitle = infoBonusesTitle;
        this.infoClose = infoClose;
        this.infoCounterChip = infoCounterChip;
        this.infoImage = infoImage;
        this.infoSpecs = infoSpecs;
        this.infoSpecsTitle = infoSpecsTitle;
        this.infoTitle = infoTitle;
        this.infoWarning = infoWarning;
        this.infoWarningTitle = infoWarningTitle;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static DonateAuctionInfoDialogBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DonateAuctionInfoDialogBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.donate_auction_info_dialog, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DonateAuctionInfoDialogBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.info_about;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.info_about_title;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.info_bonuses;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.info_bonuses_title;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.info_close))) != null) {
                        DonateAuctionDialogCloseBinding bind = DonateAuctionDialogCloseBinding.bind(findChildViewById);
                        i = R.id.info_counter_chip;
                        View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
                        if (findChildViewById2 != null) {
                            DonateAuctionChipBinding bind2 = DonateAuctionChipBinding.bind(findChildViewById2);
                            i = R.id.info_image;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.info_specs;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.info_specs_title;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.info_title;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.info_warning;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView6 != null) {
                                                i = R.id.info_warning_title;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView7 != null) {
                                                    return new DonateAuctionInfoDialogBinding((CustomCardView) rootView, textView, textView2, linearLayout, textView3, bind, bind2, imageView, linearLayout2, textView4, textView5, textView6, textView7);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
