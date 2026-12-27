package com.arizonagames.feature.minigames.glimmerscanner.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.minigames.glimmerscanner.R;
import com.arizonagames.feature.minigames.glimmerscanner.ui.GlimmerScannerIndicatorView;
public final class GlimmerScannerScreenBinding implements ViewBinding {
    public final FrameLayout glimmerScannerRoot;
    private final FrameLayout rootView;
    public final TextView scannerHint;
    public final GlimmerScannerIndicatorView scannerIndicator;
    public final TextView scannerTitle;
    public final TextView scannerValue;

    private GlimmerScannerScreenBinding(FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, GlimmerScannerIndicatorView glimmerScannerIndicatorView, TextView textView2, TextView textView3) {
        this.rootView = frameLayout;
        this.glimmerScannerRoot = frameLayout2;
        this.scannerHint = textView;
        this.scannerIndicator = glimmerScannerIndicatorView;
        this.scannerTitle = textView2;
        this.scannerValue = textView3;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static GlimmerScannerScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GlimmerScannerScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.glimmer_scanner_screen, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static GlimmerScannerScreenBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.scannerHint;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.scannerIndicator;
            GlimmerScannerIndicatorView glimmerScannerIndicatorView = (GlimmerScannerIndicatorView) ViewBindings.findChildViewById(view, i);
            if (glimmerScannerIndicatorView != null) {
                i = R.id.scannerTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.scannerValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        return new GlimmerScannerScreenBinding(frameLayout, frameLayout, textView, glimmerScannerIndicatorView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
