package ru.mrlargha.feature.battlepassWinter2025.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.mrlargha.feature.battlepassWinter2025.R;
public final class WildNightTasksPageBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final WinterBattlepassTasksLayoutBinding wildNightTasksLegacy;
    public final FrameLayout wildNightTasksPageRoot;

    private WildNightTasksPageBinding(FrameLayout frameLayout, WinterBattlepassTasksLayoutBinding winterBattlepassTasksLayoutBinding, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.wildNightTasksLegacy = winterBattlepassTasksLayoutBinding;
        this.wildNightTasksPageRoot = frameLayout2;
    }

    @Override
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static WildNightTasksPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WildNightTasksPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wild_night_tasks_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WildNightTasksPageBinding bind(View view) {
        int i = R.id.wild_night_tasks_legacy;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            return new WildNightTasksPageBinding(frameLayout, WinterBattlepassTasksLayoutBinding.bind(findChildViewById), frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
