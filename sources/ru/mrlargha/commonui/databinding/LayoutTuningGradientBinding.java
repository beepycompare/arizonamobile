package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class LayoutTuningGradientBinding implements ViewBinding {
    public final LinearLayout body;
    public final LinearLayout btnAddToCart;
    public final LinearLayout content;
    public final ImageView ivCart;
    public final FrameLayout panel;
    public final LinearLayout parentLayout;
    public final LinearLayout priceRow;
    private final LinearLayout rootView;
    public final RecyclerView rvPalette;
    public final ItemTuningGradientTabBinding tabColor1;
    public final ItemTuningGradientTabBinding tabColor2;
    public final TextView tvAddToCart;
    public final TextView tvPrice;
    public final TextView tvTitle;

    private LayoutTuningGradientBinding(LinearLayout rootView, LinearLayout body, LinearLayout btnAddToCart, LinearLayout content, ImageView ivCart, FrameLayout panel, LinearLayout parentLayout, LinearLayout priceRow, RecyclerView rvPalette, ItemTuningGradientTabBinding tabColor1, ItemTuningGradientTabBinding tabColor2, TextView tvAddToCart, TextView tvPrice, TextView tvTitle) {
        this.rootView = rootView;
        this.body = body;
        this.btnAddToCart = btnAddToCart;
        this.content = content;
        this.ivCart = ivCart;
        this.panel = panel;
        this.parentLayout = parentLayout;
        this.priceRow = priceRow;
        this.rvPalette = rvPalette;
        this.tabColor1 = tabColor1;
        this.tabColor2 = tabColor2;
        this.tvAddToCart = tvAddToCart;
        this.tvPrice = tvPrice;
        this.tvTitle = tvTitle;
    }

    @Override
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutTuningGradientBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutTuningGradientBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_tuning_gradient, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutTuningGradientBinding bind(View rootView) {
        View findChildViewById;
        int i = R.id.body;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btnAddToCart;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.content;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.ivCart;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.panel;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            LinearLayout linearLayout4 = (LinearLayout) rootView;
                            i = R.id.priceRow;
                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout5 != null) {
                                i = R.id.rvPalette;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.tabColor1))) != null) {
                                    ItemTuningGradientTabBinding bind = ItemTuningGradientTabBinding.bind(findChildViewById);
                                    i = R.id.tabColor2;
                                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
                                    if (findChildViewById2 != null) {
                                        ItemTuningGradientTabBinding bind2 = ItemTuningGradientTabBinding.bind(findChildViewById2);
                                        i = R.id.tvAddToCart;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvPrice;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvTitle;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    return new LayoutTuningGradientBinding(linearLayout4, linearLayout, linearLayout2, linearLayout3, imageView, frameLayout, linearLayout4, linearLayout5, recyclerView, bind, bind2, textView, textView2, textView3);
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
