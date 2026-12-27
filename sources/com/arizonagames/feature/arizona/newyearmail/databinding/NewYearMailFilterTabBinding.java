package com.arizonagames.feature.arizona.newyearmail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.arizonagames.feature.arizona.newyearmail.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class NewYearMailFilterTabBinding implements ViewBinding {
    public final CustomCardView cardCount;
    private final CustomCardView rootView;
    public final TextView tvCount;
    public final TextView tvLabel;

    private NewYearMailFilterTabBinding(CustomCardView customCardView, CustomCardView customCardView2, TextView textView, TextView textView2) {
        this.rootView = customCardView;
        this.cardCount = customCardView2;
        this.tvCount = textView;
        this.tvLabel = textView2;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static NewYearMailFilterTabBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewYearMailFilterTabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.new_year_mail_filter_tab, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NewYearMailFilterTabBinding bind(View view) {
        int i = R.id.card_count;
        CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(view, i);
        if (customCardView != null) {
            i = R.id.tv_count;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tv_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new NewYearMailFilterTabBinding((CustomCardView) view, customCardView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
