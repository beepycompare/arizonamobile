package ru.mrlargha.commonui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.textview.MaterialTextView;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
public final class ItemTasksBinding implements ViewBinding {
    public final View bg;
    public final Button btnShowClue;
    public final CustomCardView cardIndicatorPlace;
    public final CustomCardView cardItemIcon;
    public final CustomCardView cardTaskHint;
    public final LinearLayout expandedLayout;
    public final AppCompatImageView ivIndicatorClock;
    public final AppCompatImageView ivItemIcon;
    public final AppCompatImageView ivTaskShow;
    public final LinearLayout layoutCounter;
    public final LinearLayout layoutIndicator;
    public final LinearLayout layoutIndicatorSteps;
    public final LinearLayout linearItem;
    public final CustomCardView parentLayout;
    public final ProgressBar progressBar;
    private final CustomCardView rootView;
    public final RecyclerView rvTaskRewards;
    public final MaterialTextView tvIndicatorLabel;
    public final MaterialTextView tvIndicatorPlace;
    public final MaterialTextView tvIndicatorSubValue;
    public final MaterialTextView tvIndicatorValue;
    public final MaterialTextView tvTaskDescription;
    public final MaterialTextView tvTaskHint;
    public final MaterialTextView tvTaskInfo;
    public final MaterialTextView tvTaskReward;
    public final MaterialTextView tvTasksDone;
    public final MaterialTextView tvTasksRemain;
    public final CustomCardView viewIndicatorDot;

    private ItemTasksBinding(CustomCardView rootView, View bg, Button btnShowClue, CustomCardView cardIndicatorPlace, CustomCardView cardItemIcon, CustomCardView cardTaskHint, LinearLayout expandedLayout, AppCompatImageView ivIndicatorClock, AppCompatImageView ivItemIcon, AppCompatImageView ivTaskShow, LinearLayout layoutCounter, LinearLayout layoutIndicator, LinearLayout layoutIndicatorSteps, LinearLayout linearItem, CustomCardView parentLayout, ProgressBar progressBar, RecyclerView rvTaskRewards, MaterialTextView tvIndicatorLabel, MaterialTextView tvIndicatorPlace, MaterialTextView tvIndicatorSubValue, MaterialTextView tvIndicatorValue, MaterialTextView tvTaskDescription, MaterialTextView tvTaskHint, MaterialTextView tvTaskInfo, MaterialTextView tvTaskReward, MaterialTextView tvTasksDone, MaterialTextView tvTasksRemain, CustomCardView viewIndicatorDot) {
        this.rootView = rootView;
        this.bg = bg;
        this.btnShowClue = btnShowClue;
        this.cardIndicatorPlace = cardIndicatorPlace;
        this.cardItemIcon = cardItemIcon;
        this.cardTaskHint = cardTaskHint;
        this.expandedLayout = expandedLayout;
        this.ivIndicatorClock = ivIndicatorClock;
        this.ivItemIcon = ivItemIcon;
        this.ivTaskShow = ivTaskShow;
        this.layoutCounter = layoutCounter;
        this.layoutIndicator = layoutIndicator;
        this.layoutIndicatorSteps = layoutIndicatorSteps;
        this.linearItem = linearItem;
        this.parentLayout = parentLayout;
        this.progressBar = progressBar;
        this.rvTaskRewards = rvTaskRewards;
        this.tvIndicatorLabel = tvIndicatorLabel;
        this.tvIndicatorPlace = tvIndicatorPlace;
        this.tvIndicatorSubValue = tvIndicatorSubValue;
        this.tvIndicatorValue = tvIndicatorValue;
        this.tvTaskDescription = tvTaskDescription;
        this.tvTaskHint = tvTaskHint;
        this.tvTaskInfo = tvTaskInfo;
        this.tvTaskReward = tvTaskReward;
        this.tvTasksDone = tvTasksDone;
        this.tvTasksRemain = tvTasksRemain;
        this.viewIndicatorDot = viewIndicatorDot;
    }

    @Override
    public CustomCardView getRoot() {
        return this.rootView;
    }

    public static ItemTasksBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemTasksBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_tasks, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTasksBinding bind(View rootView) {
        int i = R.id.bg;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.btnShowClue;
            Button button = (Button) ViewBindings.findChildViewById(rootView, i);
            if (button != null) {
                i = R.id.cardIndicatorPlace;
                CustomCardView customCardView = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                if (customCardView != null) {
                    i = R.id.cardItemIcon;
                    CustomCardView customCardView2 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                    if (customCardView2 != null) {
                        i = R.id.cardTaskHint;
                        CustomCardView customCardView3 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                        if (customCardView3 != null) {
                            i = R.id.expandedLayout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.ivIndicatorClock;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatImageView != null) {
                                    i = R.id.ivItemIcon;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (appCompatImageView2 != null) {
                                        i = R.id.ivTaskShow;
                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView3 != null) {
                                            i = R.id.layoutCounter;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.layoutIndicator;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.layoutIndicatorSteps;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.linearItem;
                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                        if (linearLayout5 != null) {
                                                            CustomCardView customCardView4 = (CustomCardView) rootView;
                                                            i = R.id.progressBar;
                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                                            if (progressBar != null) {
                                                                i = R.id.rvTaskRewards;
                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                if (recyclerView != null) {
                                                                    i = R.id.tvIndicatorLabel;
                                                                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (materialTextView != null) {
                                                                        i = R.id.tvIndicatorPlace;
                                                                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (materialTextView2 != null) {
                                                                            i = R.id.tvIndicatorSubValue;
                                                                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (materialTextView3 != null) {
                                                                                i = R.id.tvIndicatorValue;
                                                                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (materialTextView4 != null) {
                                                                                    i = R.id.tvTaskDescription;
                                                                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (materialTextView5 != null) {
                                                                                        i = R.id.tvTaskHint;
                                                                                        MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (materialTextView6 != null) {
                                                                                            i = R.id.tvTaskInfo;
                                                                                            MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (materialTextView7 != null) {
                                                                                                i = R.id.tvTaskReward;
                                                                                                MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (materialTextView8 != null) {
                                                                                                    i = R.id.tvTasksDone;
                                                                                                    MaterialTextView materialTextView9 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (materialTextView9 != null) {
                                                                                                        i = R.id.tvTasksRemain;
                                                                                                        MaterialTextView materialTextView10 = (MaterialTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (materialTextView10 != null) {
                                                                                                            i = R.id.viewIndicatorDot;
                                                                                                            CustomCardView customCardView5 = (CustomCardView) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (customCardView5 != null) {
                                                                                                                return new ItemTasksBinding(customCardView4, findChildViewById, button, customCardView, customCardView2, customCardView3, linearLayout, appCompatImageView, appCompatImageView2, appCompatImageView3, linearLayout2, linearLayout3, linearLayout4, linearLayout5, customCardView4, progressBar, recyclerView, materialTextView, materialTextView2, materialTextView3, materialTextView4, materialTextView5, materialTextView6, materialTextView7, materialTextView8, materialTextView9, materialTextView10, customCardView5);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
