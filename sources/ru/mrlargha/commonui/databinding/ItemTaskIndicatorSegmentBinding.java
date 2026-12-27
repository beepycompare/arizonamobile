package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class ItemTaskIndicatorSegmentBinding implements ViewBinding {
    private final CustomCardView rootView;

    private ItemTaskIndicatorSegmentBinding(CustomCardView rootView) {
        this.rootView = rootView;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static ItemTaskIndicatorSegmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTaskIndicatorSegmentBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_task_indicator_segment, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTaskIndicatorSegmentBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new ItemTaskIndicatorSegmentBinding((CustomCardView) rootView);
    }
}
