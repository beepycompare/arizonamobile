package ru.mrlargha.commonui.elements.employmentNote.presentation;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.databinding.EmploymentTasksScreenBinding;
import ru.mrlargha.commonui.databinding.LayoutEmploymentInfoBinding;
import ru.mrlargha.commonui.elements.authorization.presentation.InterfaceController;
import ru.mrlargha.commonui.elements.employmentNote.domain.FractionTasks;
import ru.mrlargha.commonui.elements.employmentNote.domain.TaskInfo;
import ru.mrlargha.commonui.elements.employmentNote.domain.TaskListResponse;
import ru.mrlargha.commonui.elements.employmentNote.domain.TaskStats;
import ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.EmploymentHistoryAdapter;
import ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter;
import ru.mrlargha.commonui.utils.StringKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.ArizonaRetrofit;
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000256B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u001fH\u0002J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u0014H\u0002J\u0010\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014H\u0002J\u0018\u00103\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0002J\b\u00104\u001a\u00020\u001fH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/presentation/EmploymentTaskScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "Lru/mrlargha/commonui/elements/authorization/presentation/InterfaceController;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroidx/constraintlayout/widget/ConstraintLayout;", "binding", "Lru/mrlargha/commonui/databinding/EmploymentTasksScreenBinding;", "frontendNotifier", "Lru/mrlargha/commonui/core/IBackendNotifier;", "taskAdapter", "Lru/mrlargha/commonui/elements/employmentNote/presentation/adapter/TaskAdapter;", "employmentHistoryAdapter", "Lru/mrlargha/commonui/elements/employmentNote/presentation/adapter/EmploymentHistoryAdapter;", "isEmptyTasks", "", "isEmptyHistory", "currentMemberName", "", "client", "Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "getClient", "()Lru/mrlargha/commonui/utils/ui/ArizonaRetrofit;", "api", "Lru/mrlargha/commonui/elements/employmentNote/presentation/TaskApi;", "setVisible", "", "visible", "initRetrofit", "initAdapters", "screenButtonStatus", "btnType", "showDefaultEmptyFractionView", "onBackendMessageHandled", "data", "subId", "showTaskStats", "Lru/mrlargha/commonui/databinding/LayoutEmploymentInfoBinding;", "taskStats", "Lru/mrlargha/commonui/elements/employmentNote/domain/TaskStats;", "blockClickable", "isBlock", "showTasksUi", "response", "Lru/mrlargha/commonui/elements/employmentNote/domain/TaskListResponse;", "isVisibleHistoryLayout", "sendData", "closeScreen", "Spawner", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EmploymentTaskScreen extends SAMPUIElement implements InterfaceController {
    public static final Companion Companion = new Companion(null);
    private static List<FractionTasks> fractionTasks = CollectionsKt.emptyList();
    private final TaskApi api;
    private final EmploymentTasksScreenBinding binding;
    private final ArizonaRetrofit client;
    private String currentMemberName;
    private final EmploymentHistoryAdapter employmentHistoryAdapter;
    private final IBackendNotifier frontendNotifier;
    private boolean isEmptyHistory;
    private boolean isEmptyTasks;
    private final ConstraintLayout screen;
    private TaskAdapter taskAdapter;

    public EmploymentTaskScreen(final Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.employment_tasks_screen, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.screen = constraintLayout;
        EmploymentTasksScreenBinding bind = EmploymentTasksScreenBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.frontendNotifier = (IBackendNotifier) targetActivity;
        this.employmentHistoryAdapter = new EmploymentHistoryAdapter();
        this.currentMemberName = "";
        ArizonaRetrofit arizonaRetrofit = new ArizonaRetrofit(targetActivity, i);
        this.client = arizonaRetrofit;
        this.api = (TaskApi) ArizonaRetrofit.create$default(arizonaRetrofit, TaskApi.class, false, null, null, 14, null);
        initRetrofit();
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        UtilsKt.checkItemsName$default(targetActivity, UtilsKt.isArizonaType(), null, 4, null);
        initAdapters();
        bind.btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen._init_$lambda$0(EmploymentTaskScreen.this, targetActivity, view);
            }
        });
        bind.btnHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen._init_$lambda$1(EmploymentTaskScreen.this, targetActivity, view);
            }
        });
        bind.btnStats.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen._init_$lambda$2(EmploymentTaskScreen.this, view);
            }
        });
        bind.btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.closeScreen();
            }
        });
        bind.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(""), 2);
            }
        });
        bind.itemTaskInfo.itemInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(0)), 4);
            }
        });
        bind.itemTaskInfo.itemRespect.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(1)), 4);
            }
        });
        bind.itemTaskInfo.itemLevelInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(2)), 4);
            }
        });
        bind.itemTaskInfo.itemBonus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(3)), 4);
            }
        });
        bind.itemTaskInfo.itemBlacklist.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(4)), 4);
            }
        });
        bind.itemTaskInfo.itemPension.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                EmploymentTaskScreen.this.sendData(StringKt.toStringJson(new DataRequest(5)), 4);
            }
        });
    }

    @Override
    public void onRemovedFromAuthorizationFlow() {
        super.onRemovedFromAuthorizationFlow();
    }

    public final ArizonaRetrofit getClient() {
        return this.client;
    }

    @Override
    public void setVisible(boolean z) {
        this.binding.parentLayout.setVisibility(z ? 0 : 8);
    }

    static final void _init_$lambda$0(EmploymentTaskScreen employmentTaskScreen, Activity activity, View view) {
        employmentTaskScreen.screenButtonStatus(0);
        employmentTaskScreen.isVisibleHistoryLayout(false);
        ConstraintLayout parentLayout = employmentTaskScreen.binding.itemTaskInfo.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(8);
        employmentTaskScreen.binding.tvTitleTable.setText(activity.getResources().getString(R.string.task_for_upgrade));
        LinearLayout linearTaskStatus = employmentTaskScreen.binding.linearTaskStatus;
        Intrinsics.checkNotNullExpressionValue(linearTaskStatus, "linearTaskStatus");
        linearTaskStatus.setVisibility(!employmentTaskScreen.isEmptyTasks ? 0 : 8);
        if (employmentTaskScreen.isEmptyTasks) {
            ShapeableImageView ivNoFraction = employmentTaskScreen.binding.ivNoFraction;
            Intrinsics.checkNotNullExpressionValue(ivNoFraction, "ivNoFraction");
            ivNoFraction.setVisibility(0);
            MaterialTextView tvNoFraction = employmentTaskScreen.binding.tvNoFraction;
            Intrinsics.checkNotNullExpressionValue(tvNoFraction, "tvNoFraction");
            tvNoFraction.setVisibility(0);
            TextView tvTitleTable = employmentTaskScreen.binding.tvTitleTable;
            Intrinsics.checkNotNullExpressionValue(tvTitleTable, "tvTitleTable");
            tvTitleTable.setVisibility(8);
            TextView tvTitleRankName = employmentTaskScreen.binding.tvTitleRankName;
            Intrinsics.checkNotNullExpressionValue(tvTitleRankName, "tvTitleRankName");
            tvTitleRankName.setVisibility(8);
            employmentTaskScreen.binding.tvNoFraction.setText(activity.getString(R.string.not_in_fraction));
            return;
        }
        ShapeableImageView ivNoFraction2 = employmentTaskScreen.binding.ivNoFraction;
        Intrinsics.checkNotNullExpressionValue(ivNoFraction2, "ivNoFraction");
        ivNoFraction2.setVisibility(8);
        MaterialTextView tvNoFraction2 = employmentTaskScreen.binding.tvNoFraction;
        Intrinsics.checkNotNullExpressionValue(tvNoFraction2, "tvNoFraction");
        tvNoFraction2.setVisibility(8);
        TextView tvTitleTable2 = employmentTaskScreen.binding.tvTitleTable;
        Intrinsics.checkNotNullExpressionValue(tvTitleTable2, "tvTitleTable");
        tvTitleTable2.setVisibility(0);
        TextView tvTitleRankName2 = employmentTaskScreen.binding.tvTitleRankName;
        Intrinsics.checkNotNullExpressionValue(tvTitleRankName2, "tvTitleRankName");
        tvTitleRankName2.setVisibility(0);
    }

    static final void _init_$lambda$1(EmploymentTaskScreen employmentTaskScreen, Activity activity, View view) {
        ConstraintLayout parentLayout = employmentTaskScreen.binding.itemTaskInfo.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(8);
        employmentTaskScreen.screenButtonStatus(1);
        employmentTaskScreen.isVisibleHistoryLayout(true);
        employmentTaskScreen.binding.tvTitleTable.setText(activity.getResources().getString(R.string.history));
        employmentTaskScreen.sendData(StringKt.toStringJson(""), 0);
        ProgressBar progressBarAllTasks = employmentTaskScreen.binding.progressBarAllTasks;
        Intrinsics.checkNotNullExpressionValue(progressBarAllTasks, "progressBarAllTasks");
        progressBarAllTasks.setVisibility(0);
        TextView tvTitleTable = employmentTaskScreen.binding.tvTitleTable;
        Intrinsics.checkNotNullExpressionValue(tvTitleTable, "tvTitleTable");
        tvTitleTable.setVisibility(0);
        if (!employmentTaskScreen.isEmptyHistory) {
            ShapeableImageView ivNoFraction = employmentTaskScreen.binding.ivNoFraction;
            Intrinsics.checkNotNullExpressionValue(ivNoFraction, "ivNoFraction");
            ivNoFraction.setVisibility(8);
            MaterialTextView tvNoFraction = employmentTaskScreen.binding.tvNoFraction;
            Intrinsics.checkNotNullExpressionValue(tvNoFraction, "tvNoFraction");
            tvNoFraction.setVisibility(8);
        }
        employmentTaskScreen.binding.tvTitleTable.setText("История");
    }

    static final void _init_$lambda$2(EmploymentTaskScreen employmentTaskScreen, View view) {
        employmentTaskScreen.sendData(StringKt.toStringJson(""), 3);
        employmentTaskScreen.screenButtonStatus(2);
    }

    private final void initRetrofit() {
        BuildersKt__Builders_commonKt.launch$default(this.client.getScope(), Dispatchers.getIO(), null, new EmploymentTaskScreen$initRetrofit$1(this, null), 2, null);
    }

    private final void initAdapters() {
        this.binding.rvEmploymentHistory.setAdapter(this.employmentHistoryAdapter);
        this.taskAdapter = new TaskAdapter(getTargetActivity(), new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return EmploymentTaskScreen.initAdapters$lambda$0(EmploymentTaskScreen.this, (TaskInfo) obj, ((Integer) obj2).intValue());
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return EmploymentTaskScreen.initAdapters$lambda$1(EmploymentTaskScreen.this, (FractionTasks) obj);
            }
        });
        RecyclerView recyclerView = this.binding.rvEmploymentTasks;
        TaskAdapter taskAdapter = this.taskAdapter;
        if (taskAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            taskAdapter = null;
        }
        recyclerView.setAdapter(taskAdapter);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final kotlin.Unit initAdapters$lambda$0(ru.mrlargha.commonui.elements.employmentNote.presentation.EmploymentTaskScreen r4, ru.mrlargha.commonui.elements.employmentNote.domain.TaskInfo r5, int r6) {
        /*
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r5 = r4.taskAdapter
            r0 = 0
            java.lang.String r1 = "taskAdapter"
            if (r5 != 0) goto L10
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r5 = r0
        L10:
            int r5 = r5.getSelectedItemPosition()
            r2 = 0
            if (r6 != r5) goto L31
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r3 = r4.taskAdapter
            if (r3 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r3 = r0
        L1f:
            boolean r3 = r3.getExpandedViewVisible()
            if (r3 == 0) goto L31
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r3 = r4.taskAdapter
            if (r3 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r3 = r0
        L2d:
            r3.setExpandedViewVisible(r2)
            goto L3f
        L31:
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r3 = r4.taskAdapter
            if (r3 != 0) goto L39
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r3 = r0
        L39:
            if (r6 != r5) goto L3c
            r2 = 1
        L3c:
            r3.setExpandedViewVisible(r2)
        L3f:
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r2 = r4.taskAdapter
            if (r2 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r2 = r0
        L47:
            r2.notifyDataSetChanged()
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r2 = r4.taskAdapter
            if (r2 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r2 = r0
        L52:
            r2.setSelectedItemPosition(r6)
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r2 = r4.taskAdapter
            if (r2 != 0) goto L5d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r2 = r0
        L5d:
            r2.notifyItemChanged(r5)
            ru.mrlargha.commonui.elements.employmentNote.presentation.adapter.TaskAdapter r4 = r4.taskAdapter
            if (r4 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L69
        L68:
            r0 = r4
        L69:
            r0.notifyItemChanged(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.employmentNote.presentation.EmploymentTaskScreen.initAdapters$lambda$0(ru.mrlargha.commonui.elements.employmentNote.presentation.EmploymentTaskScreen, ru.mrlargha.commonui.elements.employmentNote.domain.TaskInfo, int):kotlin.Unit");
    }

    static final Unit initAdapters$lambda$1(EmploymentTaskScreen employmentTaskScreen, FractionTasks it) {
        Intrinsics.checkNotNullParameter(it, "it");
        employmentTaskScreen.sendData(StringKt.toStringJson(String.valueOf(it.getId())), 1);
        return Unit.INSTANCE;
    }

    private final void screenButtonStatus(int i) {
        if (i == 0) {
            this.binding.btnMenu.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_menu_white));
            this.binding.btnHistory.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_history_black));
            this.binding.btnStats.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_note_black));
        } else if (i == 1) {
            this.binding.btnMenu.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_menu_black));
            this.binding.btnHistory.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_history_white));
            this.binding.btnStats.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_note_black));
        } else if (i != 2) {
        } else {
            this.binding.btnMenu.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_menu_black));
            this.binding.btnHistory.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_history_black));
            this.binding.btnStats.setBackground(getTargetActivity().getResources().getDrawable(R.drawable.btn_note_white));
        }
    }

    private final void showDefaultEmptyFractionView() {
        RecyclerView rvEmploymentTasks = this.binding.rvEmploymentTasks;
        Intrinsics.checkNotNullExpressionValue(rvEmploymentTasks, "rvEmploymentTasks");
        rvEmploymentTasks.setVisibility(8);
        RecyclerView rvEmploymentHistory = this.binding.rvEmploymentHistory;
        Intrinsics.checkNotNullExpressionValue(rvEmploymentHistory, "rvEmploymentHistory");
        rvEmploymentHistory.setVisibility(8);
        ConstraintLayout parentLayout = this.binding.itemTopTable.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(8);
        TextView tvTitleTable = this.binding.tvTitleTable;
        Intrinsics.checkNotNullExpressionValue(tvTitleTable, "tvTitleTable");
        tvTitleTable.setVisibility(8);
        TextView tvTitleRankName = this.binding.tvTitleRankName;
        Intrinsics.checkNotNullExpressionValue(tvTitleRankName, "tvTitleRankName");
        tvTitleRankName.setVisibility(8);
        AppCompatButton btnUpdate = this.binding.btnUpdate;
        Intrinsics.checkNotNullExpressionValue(btnUpdate, "btnUpdate");
        btnUpdate.setVisibility(8);
        LinearLayout linearTaskStatus = this.binding.linearTaskStatus;
        Intrinsics.checkNotNullExpressionValue(linearTaskStatus, "linearTaskStatus");
        linearTaskStatus.setVisibility(8);
        MaterialTextView tvNoFraction = this.binding.tvNoFraction;
        Intrinsics.checkNotNullExpressionValue(tvNoFraction, "tvNoFraction");
        tvNoFraction.setVisibility(0);
        ShapeableImageView ivNoFraction = this.binding.ivNoFraction;
        Intrinsics.checkNotNullExpressionValue(ivNoFraction, "ivNoFraction");
        ivNoFraction.setVisibility(0);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBackendMessageHandled(java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.employmentNote.presentation.EmploymentTaskScreen.onBackendMessageHandled(java.lang.String, int):void");
    }

    private final LayoutEmploymentInfoBinding showTaskStats(TaskStats taskStats) {
        LayoutEmploymentInfoBinding layoutEmploymentInfoBinding;
        EmploymentTasksScreenBinding employmentTasksScreenBinding = this.binding;
        showDefaultEmptyFractionView();
        MaterialTextView tvNoFraction = employmentTasksScreenBinding.tvNoFraction;
        Intrinsics.checkNotNullExpressionValue(tvNoFraction, "tvNoFraction");
        tvNoFraction.setVisibility(8);
        ShapeableImageView ivNoFraction = employmentTasksScreenBinding.ivNoFraction;
        Intrinsics.checkNotNullExpressionValue(ivNoFraction, "ivNoFraction");
        ivNoFraction.setVisibility(8);
        TextView tvTitle = employmentTasksScreenBinding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setVisibility(0);
        if (this.currentMemberName.length() == 0) {
            employmentTasksScreenBinding.tvFractionName.setText("Нет данных");
            LinearLayout linearTaskStatus = employmentTasksScreenBinding.linearTaskStatus;
            Intrinsics.checkNotNullExpressionValue(linearTaskStatus, "linearTaskStatus");
            linearTaskStatus.setVisibility(8);
        } else {
            employmentTasksScreenBinding.tvFractionName.setText(this.currentMemberName);
            LinearLayout linearTaskStatus2 = employmentTasksScreenBinding.linearTaskStatus;
            Intrinsics.checkNotNullExpressionValue(linearTaskStatus2, "linearTaskStatus");
            linearTaskStatus2.setVisibility(0);
        }
        TextView tvFractionName = employmentTasksScreenBinding.tvFractionName;
        Intrinsics.checkNotNullExpressionValue(tvFractionName, "tvFractionName");
        tvFractionName.setVisibility(0);
        ConstraintLayout parentLayout = employmentTasksScreenBinding.itemTaskInfo.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(0);
        employmentTasksScreenBinding.itemTaskInfo.tvTitleItem.setText(taskStats.getUserName());
        employmentTasksScreenBinding.itemTaskInfo.tvHours.setText(String.valueOf(taskStats.getHoursPlayed()));
        employmentTasksScreenBinding.itemTaskInfo.tvRespectCount.setText(String.valueOf(taskStats.getRespectsCount()));
        employmentTasksScreenBinding.itemTaskInfo.tvLevel.setText(String.valueOf(taskStats.getPrivilegesLevel()));
        employmentTasksScreenBinding.itemTaskInfo.tvLevelMax.setText("/ " + taskStats.getMaxPrivilegesLevel());
        if (taskStats.getPrivilegeStatusMax() != null && taskStats.getPrivilegeStatusCurrent() != null) {
            employmentTasksScreenBinding.itemTaskInfo.progressBar.setMax(taskStats.getBenefitLevelProgressMax());
            employmentTasksScreenBinding.itemTaskInfo.progressBar.setProgress(taskStats.getBenefitLevelProgress());
        } else {
            employmentTasksScreenBinding.itemTaskInfo.progressBar.setMax(taskStats.getMaxPrivilegesLevel());
            employmentTasksScreenBinding.itemTaskInfo.progressBar.setProgress(taskStats.getPrivilegesLevel());
        }
        employmentTasksScreenBinding.itemTaskInfo.progressBar.setVisibility(0);
        if (taskStats.getPrivilegeStatusMax() != null && taskStats.getPrivilegeStatusCurrent() != null) {
            layoutEmploymentInfoBinding = employmentTasksScreenBinding.itemTaskInfo;
            layoutEmploymentInfoBinding.progressThunderContainer.setVisibility(0);
            layoutEmploymentInfoBinding.progressBarThunder.setMax(taskStats.getPrivilegeStatusMax().intValue());
            layoutEmploymentInfoBinding.progressBarThunder.setProgress(taskStats.getPrivilegeStatusCurrent().intValue());
            layoutEmploymentInfoBinding.progressBarThunder.setVisibility(0);
            layoutEmploymentInfoBinding.tvLevelThunder.setText(String.valueOf(taskStats.getPrivilegeStatusCurrent().intValue()));
            layoutEmploymentInfoBinding.tvLevelMaxThunder.setText("/ " + taskStats.getPrivilegeStatusMax());
            layoutEmploymentInfoBinding.tvThunderDescription.setText("Состояние моей льготы");
            layoutEmploymentInfoBinding.ivEllipseThunder.setVisibility(8);
            layoutEmploymentInfoBinding.progressBarThunder.setVisibility(0);
        } else {
            layoutEmploymentInfoBinding = employmentTasksScreenBinding.itemTaskInfo;
            layoutEmploymentInfoBinding.ivEllipseThunder.setVisibility(0);
            layoutEmploymentInfoBinding.progressThunderContainer.setVisibility(8);
            layoutEmploymentInfoBinding.progressBarThunder.setVisibility(8);
            layoutEmploymentInfoBinding.tvThunderDescription.setText("Бонусы за нахождение в организации");
        }
        Intrinsics.checkNotNullExpressionValue(layoutEmploymentInfoBinding, "with(...)");
        return layoutEmploymentInfoBinding;
    }

    private final void blockClickable(boolean z) {
        EmploymentTasksScreenBinding employmentTasksScreenBinding = this.binding;
        View viewLockedItemInfo = employmentTasksScreenBinding.itemTaskInfo.viewLockedItemInfo;
        Intrinsics.checkNotNullExpressionValue(viewLockedItemInfo, "viewLockedItemInfo");
        viewLockedItemInfo.setVisibility(z ? 0 : 8);
        ImageView ivLockItemInfo = employmentTasksScreenBinding.itemTaskInfo.ivLockItemInfo;
        Intrinsics.checkNotNullExpressionValue(ivLockItemInfo, "ivLockItemInfo");
        ivLockItemInfo.setVisibility(z ? 0 : 8);
        employmentTasksScreenBinding.itemTaskInfo.itemInfo.setClickable(!z);
        View viewLockedRespect = employmentTasksScreenBinding.itemTaskInfo.viewLockedRespect;
        Intrinsics.checkNotNullExpressionValue(viewLockedRespect, "viewLockedRespect");
        viewLockedRespect.setVisibility(z ? 0 : 8);
        ImageView ivLockRespect = employmentTasksScreenBinding.itemTaskInfo.ivLockRespect;
        Intrinsics.checkNotNullExpressionValue(ivLockRespect, "ivLockRespect");
        ivLockRespect.setVisibility(z ? 0 : 8);
        employmentTasksScreenBinding.itemTaskInfo.itemRespect.setClickable(!z);
        View viewLockedBonus = employmentTasksScreenBinding.itemTaskInfo.viewLockedBonus;
        Intrinsics.checkNotNullExpressionValue(viewLockedBonus, "viewLockedBonus");
        viewLockedBonus.setVisibility(z ? 0 : 8);
        ImageView ivLockItemBonus = employmentTasksScreenBinding.itemTaskInfo.ivLockItemBonus;
        Intrinsics.checkNotNullExpressionValue(ivLockItemBonus, "ivLockItemBonus");
        ivLockItemBonus.setVisibility(z ? 0 : 8);
        employmentTasksScreenBinding.itemTaskInfo.itemBonus.setClickable(!z);
        View viewLockedLevelInfo = employmentTasksScreenBinding.itemTaskInfo.viewLockedLevelInfo;
        Intrinsics.checkNotNullExpressionValue(viewLockedLevelInfo, "viewLockedLevelInfo");
        viewLockedLevelInfo.setVisibility(z ? 0 : 8);
        ImageView ivLockLevelInfo = employmentTasksScreenBinding.itemTaskInfo.ivLockLevelInfo;
        Intrinsics.checkNotNullExpressionValue(ivLockLevelInfo, "ivLockLevelInfo");
        ivLockLevelInfo.setVisibility(z ? 0 : 8);
        employmentTasksScreenBinding.itemTaskInfo.itemLevelInfo.setClickable(!z);
        View viewLockedPension = employmentTasksScreenBinding.itemTaskInfo.viewLockedPension;
        Intrinsics.checkNotNullExpressionValue(viewLockedPension, "viewLockedPension");
        viewLockedPension.setVisibility(z ? 0 : 8);
        ImageView ivLockItemPension = employmentTasksScreenBinding.itemTaskInfo.ivLockItemPension;
        Intrinsics.checkNotNullExpressionValue(ivLockItemPension, "ivLockItemPension");
        ivLockItemPension.setVisibility(z ? 0 : 8);
        employmentTasksScreenBinding.itemTaskInfo.itemPension.setClickable(!z);
    }

    private final void showTasksUi(TaskListResponse taskListResponse) {
        this.currentMemberName = String.valueOf(taskListResponse.getMemberName());
        this.binding.tvFractionName.setText(this.currentMemberName);
        this.binding.tvTitleRankName.setText(taskListResponse.getRankName());
        AppCompatButton btnUpdate = this.binding.btnUpdate;
        Intrinsics.checkNotNullExpressionValue(btnUpdate, "btnUpdate");
        AppCompatButton appCompatButton = btnUpdate;
        Integer isUpgrade = taskListResponse.isUpgrade();
        appCompatButton.setVisibility(isUpgrade == null || isUpgrade.intValue() != 0 ? 0 : 8);
        TaskAdapter taskAdapter = this.taskAdapter;
        if (taskAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskAdapter");
            taskAdapter = null;
        }
        taskAdapter.submitList(taskListResponse.getTasks());
    }

    private final void isVisibleHistoryLayout(boolean z) {
        RecyclerView rvEmploymentTasks = this.binding.rvEmploymentTasks;
        Intrinsics.checkNotNullExpressionValue(rvEmploymentTasks, "rvEmploymentTasks");
        rvEmploymentTasks.setVisibility(!z ? 0 : 8);
        ConstraintLayout parentLayout = this.binding.itemTopTable.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(z ? 0 : 8);
        RecyclerView rvEmploymentHistory = this.binding.rvEmploymentHistory;
        Intrinsics.checkNotNullExpressionValue(rvEmploymentHistory, "rvEmploymentHistory");
        rvEmploymentHistory.setVisibility(z ? 0 : 8);
        LinearLayout linearTaskStatus = this.binding.linearTaskStatus;
        Intrinsics.checkNotNullExpressionValue(linearTaskStatus, "linearTaskStatus");
        linearTaskStatus.setVisibility(!z ? 0 : 8);
        TextView tvTitleRankName = this.binding.tvTitleRankName;
        Intrinsics.checkNotNullExpressionValue(tvTitleRankName, "tvTitleRankName");
        tvTitleRankName.setVisibility(!z ? 0 : 8);
        TextView tvTitleTable = this.binding.tvTitleTable;
        Intrinsics.checkNotNullExpressionValue(tvTitleTable, "tvTitleTable");
        tvTitleTable.setVisibility(!z ? 0 : 8);
        TextView tvTitle = this.binding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setVisibility(!z ? 0 : 8);
        TextView tvFractionName = this.binding.tvFractionName;
        Intrinsics.checkNotNullExpressionValue(tvFractionName, "tvFractionName");
        tvFractionName.setVisibility(z ? 8 : 0);
    }

    public final void sendData(String str, int i) {
        IBackendNotifier iBackendNotifier = this.frontendNotifier;
        int id = UIElementID.EMPLOYMENT_TASK.getId();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        iBackendNotifier.clickedWrapper(id, -1, i, bytes);
    }

    public final void closeScreen() {
        this.frontendNotifier.setUIElementVisible(UIElementID.EMPLOYMENT_TASK.getId(), false);
        getNotifier().requestRemoveUIElement(this);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/presentation/EmploymentTaskScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.EMPLOYMENT_TASK);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new EmploymentTaskScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lru/mrlargha/commonui/elements/employmentNote/presentation/EmploymentTaskScreen$Companion;", "", "<init>", "()V", "fractionTasks", "", "Lru/mrlargha/commonui/elements/employmentNote/domain/FractionTasks;", "getFractionTasks", "()Ljava/util/List;", "setFractionTasks", "(Ljava/util/List;)V", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<FractionTasks> getFractionTasks() {
            return EmploymentTaskScreen.fractionTasks;
        }

        public final void setFractionTasks(List<FractionTasks> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            EmploymentTaskScreen.fractionTasks = list;
        }
    }
}
