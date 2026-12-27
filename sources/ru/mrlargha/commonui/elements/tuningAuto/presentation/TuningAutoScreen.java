package ru.mrlargha.commonui.elements.tuningAuto.presentation;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.core.IBackendNotifier;
import ru.mrlargha.commonui.core.SAMPUIElement;
import ru.mrlargha.commonui.core.UIElementAbstractSpawner;
import ru.mrlargha.commonui.core.UIElementID;
import ru.mrlargha.commonui.databinding.LayoutTuningGradientBinding;
import ru.mrlargha.commonui.databinding.LayoutWheelSettingsBinding;
import ru.mrlargha.commonui.databinding.TuningAutoScreenBinding;
import ru.mrlargha.commonui.elements.authorization.presentation.InterfaceController;
import ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents;
import ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryInfo;
import ru.mrlargha.commonui.elements.tuningAuto.domain.ClientData;
import ru.mrlargha.commonui.elements.tuningAuto.domain.DashboardProperties;
import ru.mrlargha.commonui.elements.tuningAuto.domain.GradientSettings;
import ru.mrlargha.commonui.elements.tuningAuto.domain.SelectedColors;
import ru.mrlargha.commonui.elements.tuningAuto.domain.TintedWindows;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateCategory;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateColor;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateComponent;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateDashboard;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateGradient;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateTintedColor;
import ru.mrlargha.commonui.elements.tuningAuto.domain.WheelSettings;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.AutoCharsAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.CategoriesMenuAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.CategoryComponentsAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.SubCategoriesMenuAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.TintedColorAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.TuningSelectColorAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.adapter.UserCartAdapter;
import ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient.TuningGradientPanel;
import ru.mrlargha.commonui.utils.ConstantsKt;
import ru.mrlargha.commonui.utils.GsonStore;
import ru.mrlargha.commonui.utils.MapperKt;
import ru.mrlargha.commonui.utils.StringKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.money.MoneyElementKt;
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0002Z[B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010<\u001a\u00020\u0010H\u0002J\u0018\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u0002062\u0006\u0010?\u001a\u00020\u0006H\u0002J\u0012\u0010@\u001a\u00020\u00102\b\u0010A\u001a\u0004\u0018\u000106H\u0002J\b\u0010B\u001a\u00020\u0012H\u0002J\u0012\u0010C\u001a\u00020\u00102\b\u0010D\u001a\u0004\u0018\u00010EH\u0002J\u0010\u0010F\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u001bH\u0002J\u0016\u0010G\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u0002060-H\u0002J\u0016\u0010I\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u0002060-H\u0002J\u0010\u0010J\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010K\u001a\u00020\u00102\u0006\u0010>\u001a\u000206H\u0002J\u0016\u0010L\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0-H\u0002J\b\u0010M\u001a\u00020\u0010H\u0002J\u0018\u0010N\u001a\u00020\u00102\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0006H\u0016J\b\u0010R\u001a\u00020\u0010H\u0002J\u0010\u0010S\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010T\u001a\u00020\u0010H\u0002J\u0016\u0010U\u001a\u00020\u00102\f\u0010H\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002J\u0016\u0010V\u001a\b\u0012\u0004\u0012\u0002000-2\u0006\u0010W\u001a\u00020\u0006H\u0002J\u0018\u0010X\u001a\u00020\u00102\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0006H\u0002J\b\u0010Y\u001a\u00020\u0010H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u0002040\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u0002060-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u0002000\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/TuningAutoScreen;", "Lru/mrlargha/commonui/core/SAMPUIElement;", "Lru/mrlargha/commonui/elements/authorization/presentation/InterfaceController;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "<init>", "(Landroid/app/Activity;I)V", "screen", "Landroidx/constraintlayout/widget/ConstraintLayout;", "binding", "Lru/mrlargha/commonui/databinding/TuningAutoScreenBinding;", "frontendNotifier", "Lru/mrlargha/commonui/core/IBackendNotifier;", "setVisible", "", "visible", "", "categoriesMenuAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/CategoriesMenuAdapter;", "subCategoriesMenuAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/SubCategoriesMenuAdapter;", "itemComponentsAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/CategoryComponentsAdapter;", "categoryComponentsList", "", "Lru/mrlargha/commonui/elements/tuningAuto/domain/CategoryComponents;", "autoCharsAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/AutoCharsAdapter;", "tintSelectColorAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/TintedColorAdapter;", "selectFirstColorAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/TuningSelectColorAdapter;", "selectSecondColorAdapter", "userCartAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/adapter/UserCartAdapter;", "gradientPanel", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPanel;", "hideLockedTooltip", "Ljava/lang/Runnable;", "currentPageId", "firstSelectedColorIndex", "secondSelectedColorIndex", "wheelSettings", "", "Lru/mrlargha/commonui/elements/tuningAuto/domain/WheelSettings;", "listAllColors", "Lru/mrlargha/commonui/elements/tuningAuto/domain/SelectedColors;", "cartItems", "selectedCategoryComponent", "listTintedWindows", "Lru/mrlargha/commonui/elements/tuningAuto/domain/TintedWindows;", "categoriesList", "Lru/mrlargha/commonui/elements/tuningAuto/domain/CategoryInfo;", "selectedTintColor", "handler", "Landroid/os/Handler;", "selectedSubCategory", "unselectTintColorList", "initAdapters", "onSubCategoryClicked", FishingGameProtocol.CATCH_TYPE_ITEM, "clickedPosition", "updateGradientUi", "category", "isGradientSelected", "showLockedTooltip", "anchor", "Landroid/view/View;", "setTintedWindowInfo", "initMenuCategories", "list", "initSubMenuCategories", "additionalInfoUiVisibility", "showProperUi", "refreshComponentsList", "initAutoColorAdapter", "onBackendMessageHandled", "data", "", "subId", "resetAllValues", "cartUiVisibility", "showCartListUi", "updateWheelSettings", "updateSelectColorIndex", "itemIndex", "sendData", "closeScreen", "Companion", "Spawner", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TuningAutoScreen extends SAMPUIElement implements InterfaceController {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int GRADIENT_SETTINGS = 15;
    @Deprecated
    public static final long LOCKED_TOOLTIP_MS = 3000;
    @Deprecated
    public static final int SEND_GRADIENT = 13;
    @Deprecated
    public static final String TYPE_GRADIENT = "gradient";
    private final AutoCharsAdapter autoCharsAdapter;
    private final TuningAutoScreenBinding binding;
    private List<CategoryComponents> cartItems;
    private List<CategoryInfo> categoriesList;
    private CategoriesMenuAdapter categoriesMenuAdapter;
    private List<CategoryComponents> categoryComponentsList;
    private int currentPageId;
    private int firstSelectedColorIndex;
    private final IBackendNotifier frontendNotifier;
    private final TuningGradientPanel gradientPanel;
    private Handler handler;
    private final Runnable hideLockedTooltip;
    private CategoryComponentsAdapter itemComponentsAdapter;
    private final List<SelectedColors> listAllColors;
    private List<TintedWindows> listTintedWindows;
    private final ConstraintLayout screen;
    private int secondSelectedColorIndex;
    private TuningSelectColorAdapter selectFirstColorAdapter;
    private TuningSelectColorAdapter selectSecondColorAdapter;
    private CategoryComponents selectedCategoryComponent;
    private CategoryInfo selectedSubCategory;
    private int selectedTintColor;
    private SubCategoriesMenuAdapter subCategoriesMenuAdapter;
    private TintedColorAdapter tintSelectColorAdapter;
    private List<SelectedColors> unselectTintColorList;
    private final UserCartAdapter userCartAdapter;
    private List<WheelSettings> wheelSettings;

    static final void _init_$lambda$10(View view) {
    }

    public TuningAutoScreen(final Activity targetActivity, int i) {
        super(targetActivity, i);
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        View inflate = targetActivity.getLayoutInflater().inflate(R.layout.tuning_auto_screen, (ViewGroup) null);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        this.screen = constraintLayout;
        TuningAutoScreenBinding bind = TuningAutoScreenBinding.bind(constraintLayout);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        this.frontendNotifier = (IBackendNotifier) targetActivity;
        this.categoryComponentsList = new ArrayList();
        this.autoCharsAdapter = new AutoCharsAdapter();
        this.userCartAdapter = new UserCartAdapter(new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return TuningAutoScreen.userCartAdapter$lambda$0(TuningAutoScreen.this, (CategoryComponents) obj);
            }
        });
        LayoutTuningGradientBinding gradientLayout = bind.gradientLayout;
        Intrinsics.checkNotNullExpressionValue(gradientLayout, "gradientLayout");
        this.gradientPanel = new TuningGradientPanel(gradientLayout, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return TuningAutoScreen.gradientPanel$lambda$0(TuningAutoScreen.this, (UpdateGradient) obj);
            }
        }, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return TuningAutoScreen.gradientPanel$lambda$1(TuningAutoScreen.this, (CategoryComponents) obj);
            }
        });
        this.hideLockedTooltip = new Runnable() {
            @Override
            public final void run() {
                TuningAutoScreen.hideLockedTooltip$lambda$0(TuningAutoScreen.this);
            }
        };
        this.currentPageId = -1;
        this.firstSelectedColorIndex = -1;
        this.secondSelectedColorIndex = -1;
        this.wheelSettings = CollectionsKt.emptyList();
        this.listAllColors = new ArrayList();
        this.cartItems = new ArrayList();
        this.listTintedWindows = new ArrayList();
        this.categoriesList = CollectionsKt.emptyList();
        this.handler = new Handler();
        this.unselectTintColorList = new ArrayList();
        SAMPUIElement.addViewToConstraintLayout$default(this, constraintLayout, -1, -1, false, 8, null);
        bind.tvClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.sendData(StringKt.toStringJson(""), 11);
            }
        });
        bind.btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.sendData(StringKt.toStringJson(""), 11);
            }
        });
        initAdapters();
        bind.btnAddCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen._init_$lambda$2(TuningAutoScreen.this, view);
            }
        });
        bind.tvCartTotal.setText("0");
        bind.selectColorLayout.btnFirstColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen._init_$lambda$3(targetActivity, this, view);
            }
        });
        bind.selectColorLayout.btnSecondColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen._init_$lambda$4(targetActivity, this, view);
            }
        });
        bind.tintSettingsLayout.btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.binding.tintSettingsLayout.seekBar.incrementProgressBy(-5);
            }
        });
        bind.tintSettingsLayout.btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.binding.tintSettingsLayout.seekBar.incrementProgressBy(5);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        bind.tintSettingsLayout.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                Integer id;
                ?? valueOf = Integer.valueOf(Integer.valueOf(i2 / 5).intValue() * 5);
                TuningAutoScreen.this.binding.tintSettingsLayout.tvMiddle.setText(String.valueOf((Object) valueOf));
                if (Intrinsics.areEqual(objectRef.element, (Object) valueOf)) {
                    return;
                }
                TuningAutoScreen tuningAutoScreen = TuningAutoScreen.this;
                CategoryComponents categoryComponents = TuningAutoScreen.this.selectedCategoryComponent;
                tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateTintedColor((categoryComponents == null || (id = categoryComponents.getId()) == null) ? -1 : id.intValue(), TuningAutoScreen.this.selectedTintColor, valueOf.intValue())), 4);
                objectRef.element = valueOf;
            }
        });
        bind.linearCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.showCartListUi();
            }
        });
        bind.userCartLayout.btnEmptyCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen._init_$lambda$8(TuningAutoScreen.this, view);
            }
        });
        bind.userCartLayout.btnBuyItems.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.sendData(StringKt.toStringJson(""), 9);
            }
        });
        bind.bgUserCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen._init_$lambda$10(view);
            }
        });
        bind.tvBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.this.cartUiVisibility(false);
            }
        });
    }

    @Override
    public void onRemovedFromAuthorizationFlow() {
        super.onRemovedFromAuthorizationFlow();
    }

    @Override
    public void setVisible(boolean z) {
        this.binding.parentLayout.setVisibility(z ? 0 : 8);
    }

    static final Unit userCartAdapter$lambda$0(TuningAutoScreen tuningAutoScreen, CategoryComponents item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Integer id = item.getId();
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent(id != null ? id.intValue() : 0)), 3);
        return Unit.INSTANCE;
    }

    static final Unit gradientPanel$lambda$0(TuningAutoScreen tuningAutoScreen, UpdateGradient it) {
        Intrinsics.checkNotNullParameter(it, "it");
        tuningAutoScreen.sendData(StringKt.toStringJson(it), 13);
        return Unit.INSTANCE;
    }

    static final Unit gradientPanel$lambda$1(TuningAutoScreen tuningAutoScreen, CategoryComponents component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Integer id = component.getId();
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent(id != null ? id.intValue() : 0)), component.getInCart() ? 3 : 2);
        return Unit.INSTANCE;
    }

    static final void hideLockedTooltip$lambda$0(TuningAutoScreen tuningAutoScreen) {
        LinearLayout root = tuningAutoScreen.binding.lockedTooltip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    static final void _init_$lambda$2(TuningAutoScreen tuningAutoScreen, View view) {
        Integer id;
        CategoryComponents categoryComponents = tuningAutoScreen.selectedCategoryComponent;
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent((categoryComponents == null || (id = categoryComponents.getId()) == null) ? 0 : id.intValue())), 2);
    }

    static final void _init_$lambda$3(Activity activity, TuningAutoScreen tuningAutoScreen, View view) {
        view.setBackgroundTintList(ColorStateList.valueOf(activity.getColor(R.color.grey_type2)));
        tuningAutoScreen.binding.selectColorLayout.btnSecondColor.setBackgroundTintList(ColorStateList.valueOf(activity.getColor(R.color.grey_type5)));
        RecyclerView rvFirstColors = tuningAutoScreen.binding.selectColorLayout.rvFirstColors;
        Intrinsics.checkNotNullExpressionValue(rvFirstColors, "rvFirstColors");
        rvFirstColors.setVisibility(0);
        RecyclerView rvSecondColors = tuningAutoScreen.binding.selectColorLayout.rvSecondColors;
        Intrinsics.checkNotNullExpressionValue(rvSecondColors, "rvSecondColors");
        rvSecondColors.setVisibility(8);
        List<SelectedColors> updateSelectColorIndex = tuningAutoScreen.updateSelectColorIndex(tuningAutoScreen.firstSelectedColorIndex);
        TuningSelectColorAdapter tuningSelectColorAdapter = tuningAutoScreen.selectFirstColorAdapter;
        TuningSelectColorAdapter tuningSelectColorAdapter2 = null;
        if (tuningSelectColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
            tuningSelectColorAdapter = null;
        }
        tuningSelectColorAdapter.submitList(updateSelectColorIndex);
        TuningSelectColorAdapter tuningSelectColorAdapter3 = tuningAutoScreen.selectFirstColorAdapter;
        if (tuningSelectColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
        } else {
            tuningSelectColorAdapter2 = tuningSelectColorAdapter3;
        }
        tuningSelectColorAdapter2.notifyDataSetChanged();
    }

    static final void _init_$lambda$4(Activity activity, TuningAutoScreen tuningAutoScreen, View view) {
        view.setBackgroundTintList(ColorStateList.valueOf(activity.getColor(R.color.grey_type2)));
        tuningAutoScreen.binding.selectColorLayout.btnFirstColor.setBackgroundTintList(ColorStateList.valueOf(activity.getColor(R.color.grey_type5)));
        RecyclerView rvFirstColors = tuningAutoScreen.binding.selectColorLayout.rvFirstColors;
        Intrinsics.checkNotNullExpressionValue(rvFirstColors, "rvFirstColors");
        rvFirstColors.setVisibility(8);
        RecyclerView rvSecondColors = tuningAutoScreen.binding.selectColorLayout.rvSecondColors;
        Intrinsics.checkNotNullExpressionValue(rvSecondColors, "rvSecondColors");
        rvSecondColors.setVisibility(0);
        List<SelectedColors> updateSelectColorIndex = tuningAutoScreen.updateSelectColorIndex(tuningAutoScreen.secondSelectedColorIndex);
        TuningSelectColorAdapter tuningSelectColorAdapter = tuningAutoScreen.selectSecondColorAdapter;
        TuningSelectColorAdapter tuningSelectColorAdapter2 = null;
        if (tuningSelectColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
            tuningSelectColorAdapter = null;
        }
        tuningSelectColorAdapter.submitList(updateSelectColorIndex);
        TuningSelectColorAdapter tuningSelectColorAdapter3 = tuningAutoScreen.selectSecondColorAdapter;
        if (tuningSelectColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
        } else {
            tuningSelectColorAdapter2 = tuningSelectColorAdapter3;
        }
        tuningSelectColorAdapter2.notifyDataSetChanged();
    }

    static final void _init_$lambda$8(TuningAutoScreen tuningAutoScreen, View view) {
        tuningAutoScreen.sendData(StringKt.toStringJson(""), 12);
        tuningAutoScreen.cartUiVisibility(false);
        tuningAutoScreen.binding.tvCartTotal.setText(MoneyElementKt.toMoneyFormattedSpannable$default(0L, false, null, null, null, 15, null));
        tuningAutoScreen.binding.tvCartCount.setText("0");
    }

    private final void initAdapters() {
        this.binding.carCharacteristicLayout.rvTuningCharacteristic.setAdapter(this.autoCharsAdapter);
        this.binding.userCartLayout.rvUserCart.setAdapter(this.userCartAdapter);
        this.categoriesMenuAdapter = new CategoriesMenuAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAdapters$lambda$0(TuningAutoScreen.this, (CategoryInfo) obj, ((Integer) obj2).intValue());
            }
        }, getTargetActivity());
        RecyclerView recyclerView = this.binding.rvMenu;
        CategoriesMenuAdapter categoriesMenuAdapter = this.categoriesMenuAdapter;
        TintedColorAdapter tintedColorAdapter = null;
        if (categoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter = null;
        }
        recyclerView.setAdapter(categoriesMenuAdapter);
        this.subCategoriesMenuAdapter = new SubCategoriesMenuAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAdapters$lambda$1(TuningAutoScreen.this, (CategoryInfo) obj, ((Integer) obj2).intValue());
            }
        }, getTargetActivity());
        RecyclerView recyclerView2 = this.binding.rvSubMenu;
        SubCategoriesMenuAdapter subCategoriesMenuAdapter = this.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter = null;
        }
        recyclerView2.setAdapter(subCategoriesMenuAdapter);
        this.itemComponentsAdapter = new CategoryComponentsAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAdapters$lambda$2(TuningAutoScreen.this, (CategoryComponents) obj, ((Integer) obj2).intValue());
            }
        }, getTargetActivity(), new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return TuningAutoScreen.initAdapters$lambda$3(TuningAutoScreen.this, (CategoryComponents) obj);
            }
        });
        RecyclerView recyclerView3 = this.binding.rvCategoryComponents;
        CategoryComponentsAdapter categoryComponentsAdapter = this.itemComponentsAdapter;
        if (categoryComponentsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
            categoryComponentsAdapter = null;
        }
        recyclerView3.setAdapter(categoryComponentsAdapter);
        this.tintSelectColorAdapter = new TintedColorAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAdapters$lambda$4(TuningAutoScreen.this, (SelectedColors) obj, ((Integer) obj2).intValue());
            }
        });
        RecyclerView recyclerView4 = this.binding.tintSettingsLayout.rvColors;
        TintedColorAdapter tintedColorAdapter2 = this.tintSelectColorAdapter;
        if (tintedColorAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
        } else {
            tintedColorAdapter = tintedColorAdapter2;
        }
        recyclerView4.setAdapter(tintedColorAdapter);
    }

    static final Unit initAdapters$lambda$0(TuningAutoScreen tuningAutoScreen, CategoryInfo item, int i) {
        Integer id;
        Intrinsics.checkNotNullParameter(item, "item");
        CategoriesMenuAdapter categoriesMenuAdapter = tuningAutoScreen.categoriesMenuAdapter;
        CategoryComponentsAdapter categoryComponentsAdapter = null;
        if (categoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter = null;
        }
        int selectedItemPosition = categoriesMenuAdapter.getSelectedItemPosition();
        CategoriesMenuAdapter categoriesMenuAdapter2 = tuningAutoScreen.categoriesMenuAdapter;
        if (categoriesMenuAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter2 = null;
        }
        categoriesMenuAdapter2.setSelectedItemPosition(i);
        CategoriesMenuAdapter categoriesMenuAdapter3 = tuningAutoScreen.categoriesMenuAdapter;
        if (categoriesMenuAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter3 = null;
        }
        categoriesMenuAdapter3.notifyItemChanged(selectedItemPosition);
        CategoriesMenuAdapter categoriesMenuAdapter4 = tuningAutoScreen.categoriesMenuAdapter;
        if (categoriesMenuAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter4 = null;
        }
        categoriesMenuAdapter4.notifyItemChanged(i);
        SubCategoriesMenuAdapter subCategoriesMenuAdapter = tuningAutoScreen.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter = null;
        }
        subCategoriesMenuAdapter.setSelectedItemPosition(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : tuningAutoScreen.categoriesList) {
            if (Intrinsics.areEqual(((CategoryInfo) obj).getParentId(), item.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        tuningAutoScreen.initSubMenuCategories(arrayList2);
        CategoryInfo categoryInfo = (CategoryInfo) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
        tuningAutoScreen.currentPageId = (categoryInfo == null || (id = categoryInfo.getId()) == null) ? 0 : id.intValue();
        tuningAutoScreen.selectedSubCategory = (CategoryInfo) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
        CategoryComponentsAdapter categoryComponentsAdapter2 = tuningAutoScreen.itemComponentsAdapter;
        if (categoryComponentsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
        } else {
            categoryComponentsAdapter = categoryComponentsAdapter2;
        }
        categoryComponentsAdapter.setSelectedItemPosition(-1);
        tuningAutoScreen.additionalInfoUiVisibility(false);
        tuningAutoScreen.hideLockedTooltip.run();
        tuningAutoScreen.updateGradientUi(tuningAutoScreen.selectedSubCategory);
        return Unit.INSTANCE;
    }

    static final Unit initAdapters$lambda$1(TuningAutoScreen tuningAutoScreen, CategoryInfo item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (Intrinsics.areEqual((Object) item.getLock(), (Object) true)) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = tuningAutoScreen.binding.rvSubMenu.findViewHolderForAdapterPosition(i);
            tuningAutoScreen.showLockedTooltip(findViewHolderForAdapterPosition != null ? findViewHolderForAdapterPosition.itemView : null);
        } else {
            tuningAutoScreen.onSubCategoryClicked(item, i);
        }
        return Unit.INSTANCE;
    }

    static final Unit initAdapters$lambda$2(TuningAutoScreen tuningAutoScreen, CategoryComponents item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        CategoryComponentsAdapter categoryComponentsAdapter = tuningAutoScreen.itemComponentsAdapter;
        CategoryComponentsAdapter categoryComponentsAdapter2 = null;
        if (categoryComponentsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
            categoryComponentsAdapter = null;
        }
        int selectedItemPosition = categoryComponentsAdapter.getSelectedItemPosition();
        CategoryComponentsAdapter categoryComponentsAdapter3 = tuningAutoScreen.itemComponentsAdapter;
        if (categoryComponentsAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
            categoryComponentsAdapter3 = null;
        }
        categoryComponentsAdapter3.setSelectedItemPosition(i);
        CategoryComponentsAdapter categoryComponentsAdapter4 = tuningAutoScreen.itemComponentsAdapter;
        if (categoryComponentsAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
            categoryComponentsAdapter4 = null;
        }
        categoryComponentsAdapter4.notifyItemChanged(selectedItemPosition);
        CategoryComponentsAdapter categoryComponentsAdapter5 = tuningAutoScreen.itemComponentsAdapter;
        if (categoryComponentsAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
        } else {
            categoryComponentsAdapter2 = categoryComponentsAdapter5;
        }
        categoryComponentsAdapter2.notifyItemChanged(i);
        tuningAutoScreen.selectedCategoryComponent = item;
        Integer id = item.getId();
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent(id != null ? id.intValue() : 0)), 1);
        if (tuningAutoScreen.currentPageId == 18) {
            tuningAutoScreen.setTintedWindowInfo(item);
        }
        CategoryInfo categoryInfo = tuningAutoScreen.selectedSubCategory;
        if (categoryInfo != null) {
            tuningAutoScreen.showProperUi(categoryInfo);
        }
        return Unit.INSTANCE;
    }

    static final Unit initAdapters$lambda$3(TuningAutoScreen tuningAutoScreen, CategoryComponents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getInCart()) {
            Integer id = it.getId();
            tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent(id != null ? id.intValue() : 0)), 3);
        } else {
            Integer id2 = it.getId();
            tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateComponent(id2 != null ? id2.intValue() : 0)), 2);
        }
        return Unit.INSTANCE;
    }

    static final Unit initAdapters$lambda$4(TuningAutoScreen tuningAutoScreen, SelectedColors item, int i) {
        Integer id;
        Intrinsics.checkNotNullParameter(item, "item");
        TintedColorAdapter tintedColorAdapter = tuningAutoScreen.tintSelectColorAdapter;
        TintedColorAdapter tintedColorAdapter2 = null;
        if (tintedColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
            tintedColorAdapter = null;
        }
        List<SelectedColors> currentList = tintedColorAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<SelectedColors> list = currentList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SelectedColors selectedColors = (SelectedColors) obj;
            if (selectedColors.isSelected()) {
                Intrinsics.checkNotNull(selectedColors);
                selectedColors = SelectedColors.copy$default(selectedColors, 0, false, 1, null);
            } else if (i == i2) {
                Intrinsics.checkNotNull(selectedColors);
                selectedColors = SelectedColors.copy$default(selectedColors, 0, true, 1, null);
            }
            arrayList.add(selectedColors);
            i2 = i3;
        }
        ArrayList arrayList2 = arrayList;
        TintedColorAdapter tintedColorAdapter3 = tuningAutoScreen.tintSelectColorAdapter;
        if (tintedColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
            tintedColorAdapter3 = null;
        }
        tintedColorAdapter3.submitList(arrayList2);
        TintedColorAdapter tintedColorAdapter4 = tuningAutoScreen.tintSelectColorAdapter;
        if (tintedColorAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
        } else {
            tintedColorAdapter2 = tintedColorAdapter4;
        }
        tintedColorAdapter2.notifyItemChanged(i);
        tuningAutoScreen.selectedTintColor = i;
        CategoryComponents categoryComponents = tuningAutoScreen.selectedCategoryComponent;
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateTintedColor((categoryComponents == null || (id = categoryComponents.getId()) == null) ? -1 : id.intValue(), tuningAutoScreen.selectedTintColor, tuningAutoScreen.binding.tintSettingsLayout.seekBar.getProgress())), 4);
        return Unit.INSTANCE;
    }

    private final void onSubCategoryClicked(CategoryInfo categoryInfo, int i) {
        this.hideLockedTooltip.run();
        SubCategoriesMenuAdapter subCategoriesMenuAdapter = this.subCategoriesMenuAdapter;
        CategoryComponentsAdapter categoryComponentsAdapter = null;
        if (subCategoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter = null;
        }
        int selectedItemPosition = subCategoriesMenuAdapter.getSelectedItemPosition();
        SubCategoriesMenuAdapter subCategoriesMenuAdapter2 = this.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter2 = null;
        }
        subCategoriesMenuAdapter2.setSelectedItemPosition(i);
        SubCategoriesMenuAdapter subCategoriesMenuAdapter3 = this.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter3 = null;
        }
        subCategoriesMenuAdapter3.notifyItemChanged(selectedItemPosition);
        SubCategoriesMenuAdapter subCategoriesMenuAdapter4 = this.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter4 = null;
        }
        subCategoriesMenuAdapter4.notifyItemChanged(i);
        Integer id = categoryInfo.getId();
        sendData(StringKt.toStringJson(new UpdateCategory(id != null ? id.intValue() : 0)), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.categoryComponentsList) {
            if (Intrinsics.areEqual(((CategoryComponents) obj).getCategoryId(), categoryInfo.getId())) {
                arrayList.add(obj);
            }
        }
        refreshComponentsList(arrayList);
        CategoryComponentsAdapter categoryComponentsAdapter2 = this.itemComponentsAdapter;
        if (categoryComponentsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
        } else {
            categoryComponentsAdapter = categoryComponentsAdapter2;
        }
        categoryComponentsAdapter.setSelectedItemPosition(-1);
        Integer id2 = categoryInfo.getId();
        this.currentPageId = id2 != null ? id2.intValue() : 0;
        this.selectedSubCategory = categoryInfo;
        additionalInfoUiVisibility(false);
        updateGradientUi(categoryInfo);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateGradientUi(ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryInfo r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L8
            java.lang.String r1 = r6.getType()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.String r2 = "gradient"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 0
            if (r1 == 0) goto L22
            java.lang.Boolean r1 = r6.getLock()
            r3 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L22
            goto L23
        L22:
            r3 = r2
        L23:
            ru.mrlargha.commonui.databinding.TuningAutoScreenBinding r1 = r5.binding
            androidx.recyclerview.widget.RecyclerView r1 = r1.rvCategoryComponents
            java.lang.String r4 = "rvCategoryComponents"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.view.View r1 = (android.view.View) r1
            if (r3 != 0) goto L31
            goto L33
        L31:
            r2 = 8
        L33:
            r1.setVisibility(r2)
            if (r3 == 0) goto L6a
            java.util.List<ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents> r1 = r5.categoryComponentsList
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L40:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r1.next()
            r3 = r2
            ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents r3 = (ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents) r3
            java.lang.Integer r3 = r3.getCategoryId()
            if (r6 == 0) goto L58
            java.lang.Integer r4 = r6.getId()
            goto L59
        L58:
            r4 = r0
        L59:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L40
            r0 = r2
        L60:
            ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents r0 = (ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents) r0
            r5.selectedCategoryComponent = r0
            ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient.TuningGradientPanel r5 = r5.gradientPanel
            r5.show(r0)
            return
        L6a:
            ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient.TuningGradientPanel r5 = r5.gradientPanel
            r5.hide()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.tuningAuto.presentation.TuningAutoScreen.updateGradientUi(ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryInfo):void");
    }

    private final boolean isGradientSelected() {
        CategoryInfo categoryInfo = this.selectedSubCategory;
        return Intrinsics.areEqual(categoryInfo != null ? categoryInfo.getType() : null, TYPE_GRADIENT) && this.gradientPanel.isShown();
    }

    private final void showLockedTooltip(final View view) {
        final LinearLayout root = this.binding.lockedTooltip.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        root.post(new Runnable() {
            @Override
            public final void run() {
                TuningAutoScreen.showLockedTooltip$lambda$0(root, view);
            }
        });
        this.handler.removeCallbacks(this.hideLockedTooltip);
        this.handler.postDelayed(this.hideLockedTooltip, 3000L);
    }

    static final void showLockedTooltip$lambda$0(LinearLayout linearLayout, View view) {
        float width;
        ViewParent parent = linearLayout.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return;
        }
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            view2.getLocationInWindow(iArr2);
            width = (iArr[0] - iArr2[0]) + (view.getWidth() / 2.0f);
        } else {
            width = view2.getWidth() / 2.0f;
        }
        linearLayout.setTranslationX(RangesKt.coerceIn(width - (linearLayout.getWidth() / 2.0f), 0.0f, RangesKt.coerceAtLeast(view2.getWidth() - linearLayout.getWidth(), 0)));
    }

    private final void setTintedWindowInfo(CategoryComponents categoryComponents) {
        TintedColorAdapter tintedColorAdapter;
        for (TintedWindows tintedWindows : this.listTintedWindows) {
            if (Intrinsics.areEqual(categoryComponents.getId(), tintedWindows.getId())) {
                List<SelectedColors> list = this.unselectTintColorList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (true) {
                    tintedColorAdapter = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    SelectedColors selectedColors = (SelectedColors) it.next();
                    int color = selectedColors.getColor();
                    Integer color2 = tintedWindows.getColor();
                    if (color2 != null && color == color2.intValue()) {
                        selectedColors = SelectedColors.copy$default(selectedColors, 0, true, 1, null);
                    }
                    arrayList.add(selectedColors);
                }
                ArrayList arrayList2 = arrayList;
                this.binding.tintSettingsLayout.tvMiddle.setText(String.valueOf(tintedWindows.getOpacity()));
                SeekBar seekBar = this.binding.tintSettingsLayout.seekBar;
                Integer opacity = tintedWindows.getOpacity();
                seekBar.setProgress(opacity != null ? opacity.intValue() : 0);
                TintedColorAdapter tintedColorAdapter2 = this.tintSelectColorAdapter;
                if (tintedColorAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
                    tintedColorAdapter2 = null;
                }
                tintedColorAdapter2.submitList(arrayList2);
                TintedColorAdapter tintedColorAdapter3 = this.tintSelectColorAdapter;
                if (tintedColorAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
                } else {
                    tintedColorAdapter = tintedColorAdapter3;
                }
                tintedColorAdapter.notifyDataSetChanged();
            }
        }
    }

    private final void initMenuCategories(List<CategoryInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CategoryInfo) obj).getParentId() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        CategoriesMenuAdapter categoriesMenuAdapter = this.categoriesMenuAdapter;
        CategoriesMenuAdapter categoriesMenuAdapter2 = null;
        if (categoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
            categoriesMenuAdapter = null;
        }
        categoriesMenuAdapter.submitList(arrayList2);
        CategoriesMenuAdapter categoriesMenuAdapter3 = this.categoriesMenuAdapter;
        if (categoriesMenuAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesMenuAdapter");
        } else {
            categoriesMenuAdapter2 = categoriesMenuAdapter3;
        }
        if (categoriesMenuAdapter2.getItemCount() > 0) {
            this.binding.rvMenu.post(new Runnable() {
                @Override
                public final void run() {
                    TuningAutoScreen.initMenuCategories$lambda$1(TuningAutoScreen.this);
                }
            });
        }
    }

    static final void initMenuCategories$lambda$1(TuningAutoScreen tuningAutoScreen) {
        View view;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = tuningAutoScreen.binding.rvMenu.findViewHolderForAdapterPosition(0);
        if (findViewHolderForAdapterPosition == null || (view = findViewHolderForAdapterPosition.itemView) == null) {
            return;
        }
        view.performClick();
    }

    private final void initSubMenuCategories(List<CategoryInfo> list) {
        Integer id;
        Integer id2;
        ArrayList<CategoryInfo> arrayList = new ArrayList();
        for (Object obj : list) {
            CategoryInfo categoryInfo = (CategoryInfo) obj;
            if (!Intrinsics.areEqual(categoryInfo.getType(), TYPE_GRADIENT)) {
                List<CategoryComponents> list2 = this.categoryComponentsList;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (CategoryComponents categoryComponents : list2) {
                        if (Intrinsics.areEqual(categoryComponents.getCategoryId(), categoryInfo.getId())) {
                            break;
                        }
                    }
                }
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        for (CategoryInfo categoryInfo2 : arrayList) {
            mutableList.remove(categoryInfo2);
        }
        SubCategoriesMenuAdapter subCategoriesMenuAdapter = this.subCategoriesMenuAdapter;
        SubCategoriesMenuAdapter subCategoriesMenuAdapter2 = null;
        if (subCategoriesMenuAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
            subCategoriesMenuAdapter = null;
        }
        subCategoriesMenuAdapter.submitList(mutableList);
        SubCategoriesMenuAdapter subCategoriesMenuAdapter3 = this.subCategoriesMenuAdapter;
        if (subCategoriesMenuAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subCategoriesMenuAdapter");
        } else {
            subCategoriesMenuAdapter2 = subCategoriesMenuAdapter3;
        }
        subCategoriesMenuAdapter2.notifyDataSetChanged();
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = this.categoryComponentsList.iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer categoryId = ((CategoryComponents) next).getCategoryId();
                CategoryInfo categoryInfo3 = (CategoryInfo) CollectionsKt.firstOrNull((List<? extends Object>) list);
                if (categoryInfo3 != null && (id2 = categoryInfo3.getId()) != null) {
                    i = id2.intValue();
                }
                if (categoryId != null && categoryId.intValue() == i) {
                    arrayList2.add(next);
                }
            }
            refreshComponentsList(arrayList2);
            CategoryInfo categoryInfo4 = (CategoryInfo) CollectionsKt.firstOrNull((List<? extends Object>) list);
            if (categoryInfo4 != null ? Intrinsics.areEqual((Object) categoryInfo4.getLock(), (Object) true) : false) {
                return;
            }
            CategoryInfo categoryInfo5 = (CategoryInfo) CollectionsKt.firstOrNull((List<? extends Object>) list);
            sendData(StringKt.toStringJson(new UpdateCategory((categoryInfo5 == null || (id = categoryInfo5.getId()) == null) ? 0 : id.intValue())), 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void additionalInfoUiVisibility(boolean z) {
        ConstraintLayout parentLayout = this.binding.carCharacteristicLayout.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(z ? 0 : 8);
        ConstraintLayout parentLayout2 = this.binding.wheelSettingsLayout.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout2, "parentLayout");
        parentLayout2.setVisibility(z ? 0 : 8);
        ConstraintLayout parentLayout3 = this.binding.tintSettingsLayout.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout3, "parentLayout");
        parentLayout3.setVisibility(z ? 0 : 8);
        ConstraintLayout parentLayout4 = this.binding.selectColorLayout.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout4, "parentLayout");
        parentLayout4.setVisibility(z ? 0 : 8);
    }

    private final void showProperUi(CategoryInfo categoryInfo) {
        String type = categoryInfo.getType();
        if (type != null) {
            switch (type.hashCode()) {
                case -183252630:
                    if (type.equals("tintedWindow")) {
                        ConstraintLayout parentLayout = this.binding.carCharacteristicLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
                        parentLayout.setVisibility(8);
                        ConstraintLayout parentLayout2 = this.binding.wheelSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout2, "parentLayout");
                        parentLayout2.setVisibility(8);
                        ConstraintLayout parentLayout3 = this.binding.tintSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout3, "parentLayout");
                        parentLayout3.setVisibility(0);
                        ConstraintLayout parentLayout4 = this.binding.selectColorLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout4, "parentLayout");
                        parentLayout4.setVisibility(8);
                        return;
                    }
                    return;
                case 1105937695:
                    if (type.equals("sliderList")) {
                        ConstraintLayout parentLayout5 = this.binding.carCharacteristicLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout5, "parentLayout");
                        parentLayout5.setVisibility(8);
                        ConstraintLayout parentLayout6 = this.binding.wheelSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout6, "parentLayout");
                        parentLayout6.setVisibility(0);
                        ConstraintLayout parentLayout7 = this.binding.tintSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout7, "parentLayout");
                        parentLayout7.setVisibility(8);
                        ConstraintLayout parentLayout8 = this.binding.selectColorLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout8, "parentLayout");
                        parentLayout8.setVisibility(8);
                        return;
                    }
                    return;
                case 1706195771:
                    if (type.equals("componentList")) {
                        ConstraintLayout parentLayout9 = this.binding.carCharacteristicLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout9, "parentLayout");
                        parentLayout9.setVisibility(0);
                        ConstraintLayout parentLayout10 = this.binding.wheelSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout10, "parentLayout");
                        parentLayout10.setVisibility(8);
                        ConstraintLayout parentLayout11 = this.binding.tintSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout11, "parentLayout");
                        parentLayout11.setVisibility(8);
                        ConstraintLayout parentLayout12 = this.binding.selectColorLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout12, "parentLayout");
                        parentLayout12.setVisibility(8);
                        return;
                    }
                    return;
                case 1980689057:
                    if (type.equals("colorList")) {
                        ConstraintLayout parentLayout13 = this.binding.carCharacteristicLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout13, "parentLayout");
                        parentLayout13.setVisibility(8);
                        ConstraintLayout parentLayout14 = this.binding.wheelSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout14, "parentLayout");
                        parentLayout14.setVisibility(8);
                        ConstraintLayout parentLayout15 = this.binding.tintSettingsLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout15, "parentLayout");
                        parentLayout15.setVisibility(8);
                        ConstraintLayout parentLayout16 = this.binding.selectColorLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout16, "parentLayout");
                        parentLayout16.setVisibility(0);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private final void refreshComponentsList(List<CategoryComponents> list) {
        CategoryComponentsAdapter categoryComponentsAdapter = this.itemComponentsAdapter;
        CategoryComponentsAdapter categoryComponentsAdapter2 = null;
        if (categoryComponentsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
            categoryComponentsAdapter = null;
        }
        categoryComponentsAdapter.submitList(list);
        CategoryComponentsAdapter categoryComponentsAdapter3 = this.itemComponentsAdapter;
        if (categoryComponentsAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
        } else {
            categoryComponentsAdapter2 = categoryComponentsAdapter3;
        }
        categoryComponentsAdapter2.notifyDataSetChanged();
    }

    private final void initAutoColorAdapter() {
        this.selectFirstColorAdapter = new TuningSelectColorAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAutoColorAdapter$lambda$0(TuningAutoScreen.this, (SelectedColors) obj, ((Integer) obj2).intValue());
            }
        });
        RecyclerView recyclerView = this.binding.selectColorLayout.rvFirstColors;
        TuningSelectColorAdapter tuningSelectColorAdapter = this.selectFirstColorAdapter;
        TuningSelectColorAdapter tuningSelectColorAdapter2 = null;
        if (tuningSelectColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
            tuningSelectColorAdapter = null;
        }
        recyclerView.setAdapter(tuningSelectColorAdapter);
        this.selectSecondColorAdapter = new TuningSelectColorAdapter(new Function2() {
            @Override
            public final Object invoke(Object obj, Object obj2) {
                return TuningAutoScreen.initAutoColorAdapter$lambda$1(TuningAutoScreen.this, (SelectedColors) obj, ((Integer) obj2).intValue());
            }
        });
        RecyclerView recyclerView2 = this.binding.selectColorLayout.rvSecondColors;
        TuningSelectColorAdapter tuningSelectColorAdapter3 = this.selectSecondColorAdapter;
        if (tuningSelectColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
        } else {
            tuningSelectColorAdapter2 = tuningSelectColorAdapter3;
        }
        recyclerView2.setAdapter(tuningSelectColorAdapter2);
    }

    static final Unit initAutoColorAdapter$lambda$0(TuningAutoScreen tuningAutoScreen, SelectedColors selectedColors, int i) {
        Intrinsics.checkNotNullParameter(selectedColors, "<unused var>");
        TuningSelectColorAdapter tuningSelectColorAdapter = tuningAutoScreen.selectFirstColorAdapter;
        TuningSelectColorAdapter tuningSelectColorAdapter2 = null;
        if (tuningSelectColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
            tuningSelectColorAdapter = null;
        }
        List<SelectedColors> currentList = tuningSelectColorAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<SelectedColors> list = currentList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SelectedColors selectedColors2 = (SelectedColors) obj;
            if (selectedColors2.isSelected()) {
                Intrinsics.checkNotNull(selectedColors2);
                selectedColors2 = SelectedColors.copy$default(selectedColors2, 0, false, 1, null);
            } else if (i == i2) {
                Intrinsics.checkNotNull(selectedColors2);
                selectedColors2 = SelectedColors.copy$default(selectedColors2, 0, true, 1, null);
            }
            arrayList.add(selectedColors2);
            i2 = i3;
        }
        ArrayList arrayList2 = arrayList;
        TuningSelectColorAdapter tuningSelectColorAdapter3 = tuningAutoScreen.selectFirstColorAdapter;
        if (tuningSelectColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
            tuningSelectColorAdapter3 = null;
        }
        tuningSelectColorAdapter3.submitList(arrayList2);
        TuningSelectColorAdapter tuningSelectColorAdapter4 = tuningAutoScreen.selectFirstColorAdapter;
        if (tuningSelectColorAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
        } else {
            tuningSelectColorAdapter2 = tuningSelectColorAdapter4;
        }
        tuningSelectColorAdapter2.notifyItemChanged(i);
        tuningAutoScreen.firstSelectedColorIndex = i;
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateColor(tuningAutoScreen.firstSelectedColorIndex, tuningAutoScreen.secondSelectedColorIndex)), 5);
        return Unit.INSTANCE;
    }

    static final Unit initAutoColorAdapter$lambda$1(TuningAutoScreen tuningAutoScreen, SelectedColors selectedColors, int i) {
        Intrinsics.checkNotNullParameter(selectedColors, "<unused var>");
        TuningSelectColorAdapter tuningSelectColorAdapter = tuningAutoScreen.selectSecondColorAdapter;
        TuningSelectColorAdapter tuningSelectColorAdapter2 = null;
        if (tuningSelectColorAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
            tuningSelectColorAdapter = null;
        }
        List<SelectedColors> currentList = tuningSelectColorAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        List<SelectedColors> list = currentList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SelectedColors selectedColors2 = (SelectedColors) obj;
            if (selectedColors2.isSelected()) {
                Intrinsics.checkNotNull(selectedColors2);
                selectedColors2 = SelectedColors.copy$default(selectedColors2, 0, false, 1, null);
            } else if (i == i2) {
                Intrinsics.checkNotNull(selectedColors2);
                selectedColors2 = SelectedColors.copy$default(selectedColors2, 0, true, 1, null);
            }
            arrayList.add(selectedColors2);
            i2 = i3;
        }
        ArrayList arrayList2 = arrayList;
        TuningSelectColorAdapter tuningSelectColorAdapter3 = tuningAutoScreen.selectSecondColorAdapter;
        if (tuningSelectColorAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
            tuningSelectColorAdapter3 = null;
        }
        tuningSelectColorAdapter3.submitList(arrayList2);
        TuningSelectColorAdapter tuningSelectColorAdapter4 = tuningAutoScreen.selectSecondColorAdapter;
        if (tuningSelectColorAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectSecondColorAdapter");
        } else {
            tuningSelectColorAdapter2 = tuningSelectColorAdapter4;
        }
        tuningSelectColorAdapter2.notifyItemChanged(i);
        tuningAutoScreen.secondSelectedColorIndex = i;
        tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateColor(tuningAutoScreen.firstSelectedColorIndex, tuningAutoScreen.secondSelectedColorIndex)), 5);
        return Unit.INSTANCE;
    }

    @Override
    public void onBackendMessageHandled(String data, int i) {
        Integer id;
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = 0;
        TuningSelectColorAdapter tuningSelectColorAdapter = null;
        TintedColorAdapter tintedColorAdapter = null;
        switch (i) {
            case 1:
                final List<CategoryInfo> listModel = MapperKt.toListModel(data, CategoryInfo.class);
                this.categoriesList = listModel;
                initMenuCategories(listModel);
                this.handler.postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        TuningAutoScreen.onBackendMessageHandled$lambda$0(TuningAutoScreen.this, listModel);
                    }
                }, 500L);
                return;
            case 2:
                Object fromJson = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) List.class);
                Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
                List list = (List) fromJson;
                initAutoColorAdapter();
                this.firstSelectedColorIndex = ((Number) list.get(0)).intValue();
                this.secondSelectedColorIndex = ((Number) list.get(1)).intValue();
                Button btnSecondColor = this.binding.selectColorLayout.btnSecondColor;
                Intrinsics.checkNotNullExpressionValue(btnSecondColor, "btnSecondColor");
                btnSecondColor.setVisibility((((Number) list.get(2)).intValue() != 1 ? 1 : null) != null ? 0 : 8);
                for (Number number : ConstantsKt.getTuningColorsList()) {
                    this.listAllColors.add(new SelectedColors(number.intValue(), false));
                }
                List<SelectedColors> updateSelectColorIndex = updateSelectColorIndex(this.firstSelectedColorIndex);
                TuningSelectColorAdapter tuningSelectColorAdapter2 = this.selectFirstColorAdapter;
                if (tuningSelectColorAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectFirstColorAdapter");
                } else {
                    tuningSelectColorAdapter = tuningSelectColorAdapter2;
                }
                tuningSelectColorAdapter.submitList(updateSelectColorIndex);
                sendData(StringKt.toStringJson(new UpdateColor(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue())), 5);
                return;
            case 3:
                Object fromJson2 = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) List.class);
                Intrinsics.checkNotNullExpressionValue(fromJson2, "fromJson(...)");
                ArrayList arrayList = new ArrayList();
                for (Number number2 : (List) fromJson2) {
                    arrayList.add(new SelectedColors(number2.intValue(), false));
                }
                this.unselectTintColorList = arrayList;
                TintedColorAdapter tintedColorAdapter2 = this.tintSelectColorAdapter;
                if (tintedColorAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tintSelectColorAdapter");
                } else {
                    tintedColorAdapter = tintedColorAdapter2;
                }
                tintedColorAdapter.submitList(arrayList);
                return;
            case 4:
                List<WheelSettings> listModel2 = MapperKt.toListModel(data, WheelSettings.class);
                this.wheelSettings = listModel2;
                updateWheelSettings(listModel2);
                return;
            case 5:
                this.listTintedWindows = CollectionsKt.toMutableList((Collection) MapperKt.toListModel(data, TintedWindows.class));
                return;
            case 6:
            case 11:
            case 12:
            case 13:
            default:
                return;
            case 7:
                Object fromJson3 = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) ClientData.class);
                Intrinsics.checkNotNullExpressionValue(fromJson3, "fromJson(...)");
                ClientData clientData = (ClientData) fromJson3;
                this.binding.tvTitle.setText(clientData.getCarName());
                this.binding.tvUserMoney.setText(MoneyElementKt.toMoneyFormattedSpannable$default(clientData.getPlayerMoney(), false, null, null, null, 15, null));
                if (UtilsKt.isArizonaType()) {
                    this.binding.tvUserMoney.setCompoundDrawablesRelative(null, null, null, null);
                }
                TextView textView = this.binding.tvCartTotal;
                Long cartCount = clientData.getCartCount();
                textView.setText(cartCount != null ? MoneyElementKt.toMoneyFormattedSpannable$default(cartCount.longValue(), false, null, null, null, 15, null) : null);
                TextView textView2 = this.binding.userCartLayout.tvTotalPrice;
                Long cartCount2 = clientData.getCartCount();
                textView2.setText(cartCount2 != null ? MoneyElementKt.toMoneyFormattedSpannable$default(cartCount2.longValue(), false, null, null, null, 15, null) : null);
                return;
            case 8:
                this.autoCharsAdapter.submitList(MapperKt.toListModel(data, DashboardProperties.class));
                return;
            case 9:
                Object fromJson4 = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) CategoryComponents.class);
                Intrinsics.checkNotNullExpressionValue(fromJson4, "fromJson(...)");
                CategoryComponents categoryComponents = (CategoryComponents) fromJson4;
                Iterator<CategoryComponents> it = this.categoryComponentsList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (!Intrinsics.areEqual(it.next().getId(), categoryComponents.getId())) {
                        i2++;
                    }
                }
                this.categoryComponentsList.set(i2, categoryComponents);
                CategoryComponentsAdapter categoryComponentsAdapter = this.itemComponentsAdapter;
                if (categoryComponentsAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
                    categoryComponentsAdapter = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : this.categoryComponentsList) {
                    Integer categoryId = ((CategoryComponents) obj2).getCategoryId();
                    int i3 = this.currentPageId;
                    if (categoryId != null && categoryId.intValue() == i3) {
                        arrayList2.add(obj2);
                    }
                }
                categoryComponentsAdapter.submitList(arrayList2);
                CategoryComponentsAdapter categoryComponentsAdapter2 = this.itemComponentsAdapter;
                if (categoryComponentsAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemComponentsAdapter");
                    categoryComponentsAdapter2 = null;
                }
                categoryComponentsAdapter2.notifyItemChanged(i2);
                if (isGradientSelected()) {
                    Integer categoryId2 = categoryComponents.getCategoryId();
                    CategoryInfo categoryInfo = this.selectedSubCategory;
                    if (Intrinsics.areEqual(categoryId2, categoryInfo != null ? categoryInfo.getId() : null)) {
                        this.selectedCategoryComponent = categoryComponents;
                        this.gradientPanel.setComponent(categoryComponents);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                List listModel3 = MapperKt.toListModel(data, CategoryComponents.class);
                if (listModel3.size() > 3) {
                    CategoryComponents categoryComponents2 = (CategoryComponents) CollectionsKt.firstOrNull((List<? extends Object>) listModel3);
                    if (((categoryComponents2 == null || (id = categoryComponents2.getId()) == null) ? 0 : id.intValue()) == 0) {
                        resetAllValues();
                        ConstraintLayout parentLayout = this.binding.userCartLayout.parentLayout;
                        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
                        if (parentLayout.getVisibility() == 0) {
                            cartUiVisibility(false);
                        }
                    }
                }
                CollectionsKt.addAll(this.categoryComponentsList, listModel3);
                if (isGradientSelected()) {
                    updateGradientUi(this.selectedSubCategory);
                    return;
                }
                return;
            case 14:
                Object fromJson5 = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) List.class);
                Intrinsics.checkNotNullExpressionValue(fromJson5, "fromJson(...)");
                List<Number> list2 = (List) fromJson5;
                this.cartItems.clear();
                for (Number number3 : list2) {
                    int intValue = number3.intValue();
                    Iterator<T> it2 = this.categoryComponentsList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            Integer id2 = ((CategoryComponents) obj).getId();
                            if (id2 != null && id2.intValue() == intValue) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    CategoryComponents categoryComponents3 = (CategoryComponents) obj;
                    if (categoryComponents3 != null) {
                        this.cartItems.add(categoryComponents3);
                    }
                }
                this.binding.tvCartCount.setText(String.valueOf(list2.size()));
                this.userCartAdapter.submitList(this.cartItems);
                this.userCartAdapter.notifyDataSetChanged();
                return;
            case 15:
                Object fromJson6 = GsonStore.INSTANCE.getGson().fromJson(data, (Class<Object>) GradientSettings.class);
                Intrinsics.checkNotNullExpressionValue(fromJson6, "fromJson(...)");
                this.gradientPanel.applySettings((GradientSettings) fromJson6);
                return;
        }
    }

    static final void onBackendMessageHandled$lambda$0(TuningAutoScreen tuningAutoScreen, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Integer parentId = ((CategoryInfo) obj).getParentId();
            if (parentId != null && parentId.intValue() == 0) {
                arrayList.add(obj);
            }
        }
        tuningAutoScreen.initSubMenuCategories(arrayList);
    }

    private final void resetAllValues() {
        this.categoriesList = CollectionsKt.emptyList();
        this.categoryComponentsList.clear();
        this.currentPageId = 0;
        this.firstSelectedColorIndex = 0;
        this.secondSelectedColorIndex = 0;
        this.wheelSettings = CollectionsKt.emptyList();
        this.listAllColors.clear();
        this.cartItems.clear();
        this.selectedCategoryComponent = null;
        this.listTintedWindows.clear();
        this.categoriesList = CollectionsKt.emptyList();
        this.selectedTintColor = 0;
        this.binding.tvCartCount.setText("0");
        this.gradientPanel.reset();
        RecyclerView rvCategoryComponents = this.binding.rvCategoryComponents;
        Intrinsics.checkNotNullExpressionValue(rvCategoryComponents, "rvCategoryComponents");
        rvCategoryComponents.setVisibility(0);
        this.hideLockedTooltip.run();
    }

    public final void cartUiVisibility(boolean z) {
        View bgUserCart = this.binding.bgUserCart;
        Intrinsics.checkNotNullExpressionValue(bgUserCart, "bgUserCart");
        bgUserCart.setVisibility(z ? 0 : 8);
        ConstraintLayout parentLayout = this.binding.userCartLayout.parentLayout;
        Intrinsics.checkNotNullExpressionValue(parentLayout, "parentLayout");
        parentLayout.setVisibility(z ? 0 : 8);
        TextView tvBack = this.binding.tvBack;
        Intrinsics.checkNotNullExpressionValue(tvBack, "tvBack");
        tvBack.setVisibility(z ? 0 : 8);
    }

    public final void showCartListUi() {
        cartUiVisibility(true);
        this.userCartAdapter.submitList(this.cartItems);
    }

    private final void updateWheelSettings(final List<WheelSettings> list) {
        final int i;
        Iterator<T> it = list.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            WheelSettings wheelSettings = (WheelSettings) it.next();
            LayoutWheelSettingsBinding layoutWheelSettingsBinding = this.binding.wheelSettingsLayout;
            Integer id = wheelSettings.getId();
            if (id != null && id.intValue() == 0) {
                layoutWheelSettingsBinding.tvRearWheels.setText(wheelSettings.getTitle());
                layoutWheelSettingsBinding.tvRearMinus.setText(String.valueOf(wheelSettings.getMin()));
                layoutWheelSettingsBinding.tvRearPlus.setText(String.valueOf(wheelSettings.getMax()));
                layoutWheelSettingsBinding.seekBarRear.setMin((int) (wheelSettings.getMin() * 100.0d));
                layoutWheelSettingsBinding.seekBarRear.setMax((int) (wheelSettings.getMax() * 100.0d));
                layoutWheelSettingsBinding.seekBarRear.setProgress((int) (wheelSettings.getValue() * 100.0d));
                layoutWheelSettingsBinding.tvRearMiddle.setText(String.valueOf(wheelSettings.getValue()));
            } else if (id != null && id.intValue() == 1) {
                layoutWheelSettingsBinding.tvFrontWheels.setText(wheelSettings.getTitle());
                layoutWheelSettingsBinding.tvFrontMinus.setText(String.valueOf(wheelSettings.getMin()));
                layoutWheelSettingsBinding.tvFrontPlus.setText(String.valueOf(wheelSettings.getMax()));
                layoutWheelSettingsBinding.seekBarFront.setMin((int) (wheelSettings.getMin() * 100.0d));
                layoutWheelSettingsBinding.seekBarFront.setMax((int) (wheelSettings.getMax() * 100.0d));
                layoutWheelSettingsBinding.seekBarFront.setProgress((int) (wheelSettings.getValue() * 100.0d));
                layoutWheelSettingsBinding.tvFrontMiddle.setText(String.valueOf(wheelSettings.getValue()));
            }
        }
        final LayoutWheelSettingsBinding layoutWheelSettingsBinding2 = this.binding.wheelSettingsLayout;
        ConstraintLayout layoutFrontWheels = layoutWheelSettingsBinding2.layoutFrontWheels;
        Intrinsics.checkNotNullExpressionValue(layoutFrontWheels, "layoutFrontWheels");
        layoutFrontWheels.setVisibility(0);
        AppCompatTextView tvFrontWheels = layoutWheelSettingsBinding2.tvFrontWheels;
        Intrinsics.checkNotNullExpressionValue(tvFrontWheels, "tvFrontWheels");
        tvFrontWheels.setVisibility(0);
        final int step = (int) (list.get(0).getStep() * 100.0d);
        if (list.size() > 1) {
            i = (int) (list.get(1).getStep() * 100.0d);
        } else {
            ConstraintLayout layoutFrontWheels2 = layoutWheelSettingsBinding2.layoutFrontWheels;
            Intrinsics.checkNotNullExpressionValue(layoutFrontWheels2, "layoutFrontWheels");
            layoutFrontWheels2.setVisibility(8);
            AppCompatTextView tvFrontWheels2 = layoutWheelSettingsBinding2.tvFrontWheels;
            Intrinsics.checkNotNullExpressionValue(tvFrontWheels2, "tvFrontWheels");
            tvFrontWheels2.setVisibility(8);
        }
        layoutWheelSettingsBinding2.btnRearMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.updateWheelSettings$lambda$1$0(LayoutWheelSettingsBinding.this, step, view);
            }
        });
        layoutWheelSettingsBinding2.btnRearPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.updateWheelSettings$lambda$1$1(LayoutWheelSettingsBinding.this, step, view);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        layoutWheelSettingsBinding2.seekBarRear.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                Integer id2;
                int i3 = step;
                double d = ((i2 / i3) * i3) / 100.0d;
                layoutWheelSettingsBinding2.tvRearMiddle.setText(String.valueOf(d));
                if (Intrinsics.areEqual(objectRef.element, d)) {
                    return;
                }
                TuningAutoScreen tuningAutoScreen = this;
                WheelSettings wheelSettings2 = (WheelSettings) CollectionsKt.firstOrNull((List<? extends Object>) list);
                tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateDashboard((wheelSettings2 == null || (id2 = wheelSettings2.getId()) == null) ? 0 : id2.intValue(), d)), 7);
                objectRef.element = Double.valueOf(d);
            }
        });
        layoutWheelSettingsBinding2.btnFrontMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.updateWheelSettings$lambda$1$2(LayoutWheelSettingsBinding.this, i, view);
            }
        });
        layoutWheelSettingsBinding2.btnFrontPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningAutoScreen.updateWheelSettings$lambda$1$3(LayoutWheelSettingsBinding.this, i, view);
            }
        });
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final int i2 = i;
        layoutWheelSettingsBinding2.seekBarFront.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                int i4 = i2;
                double d = ((i3 / i4) * i4) / 100.0d;
                layoutWheelSettingsBinding2.tvFrontMiddle.setText(String.valueOf(d));
                if (list.size() <= 1 || Intrinsics.areEqual(objectRef2.element, d)) {
                    return;
                }
                TuningAutoScreen tuningAutoScreen = this;
                Integer id2 = list.get(1).getId();
                tuningAutoScreen.sendData(StringKt.toStringJson(new UpdateDashboard(id2 != null ? id2.intValue() : 0, d)), 7);
                objectRef2.element = Double.valueOf(d);
            }
        });
    }

    public static final void updateWheelSettings$lambda$1$0(LayoutWheelSettingsBinding layoutWheelSettingsBinding, int i, View view) {
        layoutWheelSettingsBinding.seekBarRear.incrementProgressBy(-i);
    }

    public static final void updateWheelSettings$lambda$1$1(LayoutWheelSettingsBinding layoutWheelSettingsBinding, int i, View view) {
        layoutWheelSettingsBinding.seekBarRear.incrementProgressBy(i);
    }

    public static final void updateWheelSettings$lambda$1$2(LayoutWheelSettingsBinding layoutWheelSettingsBinding, int i, View view) {
        layoutWheelSettingsBinding.seekBarFront.incrementProgressBy(-i);
    }

    public static final void updateWheelSettings$lambda$1$3(LayoutWheelSettingsBinding layoutWheelSettingsBinding, int i, View view) {
        layoutWheelSettingsBinding.seekBarFront.incrementProgressBy(i);
    }

    private final List<SelectedColors> updateSelectColorIndex(int i) {
        List<SelectedColors> list = this.listAllColors;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SelectedColors selectedColors = (SelectedColors) obj;
            if (i2 == i) {
                selectedColors = SelectedColors.copy$default(selectedColors, 0, true, 1, null);
            }
            arrayList.add(selectedColors);
            i2 = i3;
        }
        return arrayList;
    }

    public final void sendData(String str, int i) {
        Log.d("TAG_TUNINGSEND", "subId: " + i + " === sendITEM: " + str);
        IBackendNotifier iBackendNotifier = this.frontendNotifier;
        int id = UIElementID.TUNING_SCREEN.getId();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        iBackendNotifier.clickedWrapper(id, -1, i, bytes);
    }

    private final void closeScreen() {
        this.frontendNotifier.setUIElementVisible(UIElementID.TUNING_SCREEN.getId(), false);
        getNotifier().requestRemoveUIElement(this);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/TuningAutoScreen$Companion;", "", "<init>", "()V", "TYPE_GRADIENT", "", "SEND_GRADIENT", "", "GRADIENT_SETTINGS", "LOCKED_TOOLTIP_MS", "", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/TuningAutoScreen$Spawner;", "Lru/mrlargha/commonui/core/UIElementAbstractSpawner;", "<init>", "()V", "create", "Lru/mrlargha/commonui/core/SAMPUIElement;", "targetActivity", "Landroid/app/Activity;", "backendID", "", "correctIds", "", "Lru/mrlargha/commonui/core/UIElementID;", "getCorrectIds", "()Ljava/util/Set;", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Spawner extends UIElementAbstractSpawner {
        private final Set<UIElementID> correctIds = SetsKt.setOf(UIElementID.TUNING_SCREEN);

        @Override
        public SAMPUIElement create(Activity targetActivity, int i) {
            Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
            return new TuningAutoScreen(targetActivity, i);
        }

        @Override
        public Set<UIElementID> getCorrectIds() {
            return this.correctIds;
        }
    }
}
