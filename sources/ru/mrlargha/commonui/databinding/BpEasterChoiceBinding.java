package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.R;
public final class BpEasterChoiceBinding implements ViewBinding {
    public final ImageView backButton;
    public final TextView bpChoiceCaption1;
    public final TextView bpChoiceCaption2;
    public final LinearLayout bpChoiceCaptions;
    public final ConstraintLayout bpEventChoice;
    public final LinearLayout container;
    public final ImageView item1;
    public final ImageView item2;
    private final ConstraintLayout rootView;

    private BpEasterChoiceBinding(ConstraintLayout rootView, ImageView backButton, TextView bpChoiceCaption1, TextView bpChoiceCaption2, LinearLayout bpChoiceCaptions, ConstraintLayout bpEventChoice, LinearLayout container, ImageView item1, ImageView item2) {
        this.rootView = rootView;
        this.backButton = backButton;
        this.bpChoiceCaption1 = bpChoiceCaption1;
        this.bpChoiceCaption2 = bpChoiceCaption2;
        this.bpChoiceCaptions = bpChoiceCaptions;
        this.bpEventChoice = bpEventChoice;
        this.container = container;
        this.item1 = item1;
        this.item2 = item2;
    }

    @Override
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static BpEasterChoiceBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BpEasterChoiceBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.bp_easter_choice, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static BpEasterChoiceBinding bind(View rootView) {
        int i = R.id.back_button;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.bp_choice_caption1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.bp_choice_caption2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.bp_choice_captions;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                        i = R.id.container;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.item1;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView2 != null) {
                                i = R.id.item2;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView3 != null) {
                                    return new BpEasterChoiceBinding(constraintLayout, imageView, textView, textView2, linearLayout, constraintLayout, linearLayout2, imageView2, imageView3);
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
