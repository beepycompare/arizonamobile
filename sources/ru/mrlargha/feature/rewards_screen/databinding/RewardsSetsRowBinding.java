package ru.mrlargha.feature.rewards_screen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
import ru.mrlargha.feature.rewards_screen.R;
public final class RewardsSetsRowBinding implements ViewBinding {
    private final CustomCardView rootView;
    public final ImageView rowIcon;
    public final TextView rowName;
    public final TextView rowValue;

    private RewardsSetsRowBinding(CustomCardView customCardView, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.rowIcon = imageView;
        this.rowName = textView;
        this.rowValue = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static RewardsSetsRowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RewardsSetsRowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.rewards_sets_row, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static RewardsSetsRowBinding bind(View view) {
        int i = R.id.row_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.row_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.row_value;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new RewardsSetsRowBinding((CustomCardView) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
