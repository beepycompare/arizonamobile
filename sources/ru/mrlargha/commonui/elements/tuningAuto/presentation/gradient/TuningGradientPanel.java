package ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.ItemTuningGradientTabBinding;
import ru.mrlargha.commonui.databinding.LayoutTuningGradientBinding;
import ru.mrlargha.commonui.elements.tuningAuto.domain.CategoryComponents;
import ru.mrlargha.commonui.elements.tuningAuto.domain.GradientSettings;
import ru.mrlargha.commonui.elements.tuningAuto.domain.UpdateGradient;
import ru.mrlargha.commonui.utils.ConstantsKt;
import ru.mrlargha.commonui.utils.UtilsKt;
import ru.mrlargha.commonui.utils.ui.money.MoneyElementKt;
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0019\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u001a\u001a\u00020\u0007J\u0010\u0010\u001b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u0007J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0010H\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0010H\u0002J\b\u0010$\u001a\u00020\u0007H\u0002J\u0018\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0017H\u0002J\b\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0010H\u0002J\u0019\u0010-\u001a\u0004\u0018\u00010\u00102\b\u0010.\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0002\u00100J\f\u00101\u001a\u00020/*\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018¨\u00063"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPanel;", "", "binding", "Lru/mrlargha/commonui/databinding/LayoutTuningGradientBinding;", "onColorsChanged", "Lkotlin/Function1;", "Lru/mrlargha/commonui/elements/tuningAuto/domain/UpdateGradient;", "", "onCartClicked", "Lru/mrlargha/commonui/elements/tuningAuto/domain/CategoryComponents;", "<init>", "(Lru/mrlargha/commonui/databinding/LayoutTuningGradientBinding;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "color1", "", "color2", "selectedTab", "component", "paletteAdapter", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPaletteAdapter;", "isShown", "", "()Z", "show", "hide", "setComponent", "applySettings", "settings", "Lru/mrlargha/commonui/elements/tuningAuto/domain/GradientSettings;", "reset", "selectTab", FirebaseAnalytics.Param.INDEX, "pickColor", "color", "render", "renderTab", "tab", "Lru/mrlargha/commonui/databinding/ItemTuningGradientTabBinding;", "selected", "renderCart", "designPx", "", "px", "parseColor", "value", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toHex", "Companion", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TuningGradientPanel {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int DEFAULT_COLOR_1 = -1300084;
    @Deprecated
    public static final int DEFAULT_COLOR_2 = -14040340;
    @Deprecated
    public static final float DESIGN_PX_PER_10SDP = 36.0f;
    @Deprecated
    public static final int OPAQUE = -16777216;
    @Deprecated
    public static final int PALETTE_COLUMNS = 5;
    @Deprecated
    public static final int UNDERLINE_PX = 5;
    private final LayoutTuningGradientBinding binding;
    private int color1;
    private int color2;
    private CategoryComponents component;
    private final Context context;
    private final Function1<CategoryComponents, Unit> onCartClicked;
    private final Function1<UpdateGradient, Unit> onColorsChanged;
    private final TuningGradientPaletteAdapter paletteAdapter;
    private int selectedTab;

    public TuningGradientPanel(LayoutTuningGradientBinding binding, Function1<? super UpdateGradient, Unit> onColorsChanged, Function1<? super CategoryComponents, Unit> onCartClicked) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onColorsChanged, "onColorsChanged");
        Intrinsics.checkNotNullParameter(onCartClicked, "onCartClicked");
        this.binding = binding;
        this.onColorsChanged = onColorsChanged;
        this.onCartClicked = onCartClicked;
        this.context = binding.getRoot().getContext();
        this.color1 = DEFAULT_COLOR_1;
        this.color2 = DEFAULT_COLOR_2;
        List<Integer> tuningColorsList = ConstantsKt.getTuningColorsList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tuningColorsList, 10));
        for (Number number : tuningColorsList) {
            arrayList.add(Integer.valueOf(UtilsKt.getColorTint(number.intValue()) | (-16777216)));
        }
        TuningGradientPaletteAdapter tuningGradientPaletteAdapter = new TuningGradientPaletteAdapter(arrayList, new TuningGradientPanel$paletteAdapter$2(this));
        this.paletteAdapter = tuningGradientPaletteAdapter;
        this.binding.rvPalette.setLayoutManager(new GridLayoutManager(this.context, 5));
        this.binding.rvPalette.setAdapter(tuningGradientPaletteAdapter);
        RecyclerView recyclerView = this.binding.rvPalette;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        recyclerView.addItemDecoration(new TuningGradientScrollbarDecoration(context));
        this.binding.rvPalette.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                recyclerView2.invalidate();
            }
        });
        int designPx = (int) designPx(5);
        for (ItemTuningGradientTabBinding itemTuningGradientTabBinding : CollectionsKt.listOf((Object[]) new ItemTuningGradientTabBinding[]{this.binding.tabColor1, this.binding.tabColor2})) {
            View viewUnderline = itemTuningGradientTabBinding.viewUnderline;
            Intrinsics.checkNotNullExpressionValue(viewUnderline, "viewUnderline");
            ViewGroup.LayoutParams layoutParams = viewUnderline.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = designPx;
                viewUnderline.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        this.binding.tabColor1.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningGradientPanel.this.selectTab(0);
            }
        });
        this.binding.tabColor2.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningGradientPanel.this.selectTab(1);
            }
        });
        this.binding.tabColor1.tvName.setText(R.string.tuning_gradient_color_1);
        this.binding.tabColor2.tvName.setText(R.string.tuning_gradient_color_2);
        this.binding.btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TuningGradientPanel._init_$lambda$3(TuningGradientPanel.this, view);
            }
        });
        render();
    }

    static final void _init_$lambda$3(TuningGradientPanel tuningGradientPanel, View view) {
        CategoryComponents categoryComponents = tuningGradientPanel.component;
        if (categoryComponents != null) {
            tuningGradientPanel.onCartClicked.invoke(categoryComponents);
        }
    }

    public final boolean isShown() {
        LinearLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root.getVisibility() == 0;
    }

    public final void show(CategoryComponents categoryComponents) {
        LinearLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        setComponent(categoryComponents);
    }

    public final void hide() {
        LinearLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
    }

    public final void setComponent(CategoryComponents categoryComponents) {
        this.component = categoryComponents;
        renderCart();
    }

    public final void applySettings(GradientSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Integer parseColor = parseColor(settings.getColor1());
        this.color1 = parseColor != null ? parseColor.intValue() : this.color1;
        Integer parseColor2 = parseColor(settings.getColor2());
        this.color2 = parseColor2 != null ? parseColor2.intValue() : this.color2;
        render();
    }

    public final void reset() {
        this.color1 = DEFAULT_COLOR_1;
        this.color2 = DEFAULT_COLOR_2;
        this.selectedTab = 0;
        this.component = null;
        render();
        hide();
    }

    public final void selectTab(int i) {
        if (this.selectedTab == i) {
            return;
        }
        this.selectedTab = i;
        render();
    }

    public final void pickColor(int i) {
        int i2 = this.selectedTab;
        if (i == (i2 == 0 ? this.color1 : this.color2)) {
            return;
        }
        if (i2 == 0) {
            this.color1 = i;
        } else {
            this.color2 = i;
        }
        render();
        this.onColorsChanged.invoke(new UpdateGradient(toHex(this.color1), toHex(this.color2)));
    }

    private final void render() {
        ItemTuningGradientTabBinding tabColor1 = this.binding.tabColor1;
        Intrinsics.checkNotNullExpressionValue(tabColor1, "tabColor1");
        renderTab(tabColor1, this.selectedTab == 0);
        ItemTuningGradientTabBinding tabColor2 = this.binding.tabColor2;
        Intrinsics.checkNotNullExpressionValue(tabColor2, "tabColor2");
        renderTab(tabColor2, this.selectedTab == 1);
        this.paletteAdapter.setSelectedColor(this.selectedTab == 0 ? this.color1 : this.color2);
        renderCart();
    }

    private final void renderTab(ItemTuningGradientTabBinding itemTuningGradientTabBinding, boolean z) {
        itemTuningGradientTabBinding.getRoot().setBackground(z ? new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, this.context.getColor(R.color.tuning_gradient_tab_selected)}) : null);
        itemTuningGradientTabBinding.tvName.setTextColor(this.context.getColor(z ? R.color.white : R.color.tuning_gradient_white_25));
        itemTuningGradientTabBinding.viewUnderline.setBackgroundColor(this.context.getColor(z ? R.color.tuning_gradient_tab_line : R.color.tuning_gradient_tab_line_off));
    }

    private final void renderCart() {
        int i;
        CategoryComponents categoryComponents = this.component;
        LinearLayout priceRow = this.binding.priceRow;
        Intrinsics.checkNotNullExpressionValue(priceRow, "priceRow");
        boolean z = true;
        priceRow.setVisibility(categoryComponents != null ? 0 : 8);
        this.binding.tvPrice.setText((categoryComponents == null || (r4 = MoneyElementKt.toMoneyFormattedSpannable$default(categoryComponents.getPrice(), false, null, null, null, 15, null)) == null) ? "" : "");
        LinearLayout btnAddToCart = this.binding.btnAddToCart;
        Intrinsics.checkNotNullExpressionValue(btnAddToCart, "btnAddToCart");
        btnAddToCart.setVisibility(categoryComponents != null && categoryComponents.getInstalled() ? 8 : 0);
        boolean z2 = categoryComponents != null && categoryComponents.getAvailable();
        btnAddToCart.setEnabled(z2);
        if (!z2 || categoryComponents == null || !categoryComponents.getInCart()) {
            z = false;
        }
        if (!z2) {
            i = R.color.tuning_gradient_disabled;
        } else if (z) {
            i = R.color.tuning_gradient_white_25;
        } else {
            i = R.color.tuning_gradient_green;
        }
        int color = this.context.getColor(z ? R.color.white : R.color.tuning_gradient_dark);
        btnAddToCart.setBackgroundColor(this.context.getColor(i));
        this.binding.tvAddToCart.setText(z ? R.string.tuning_gradient_remove_from_cart : R.string.add_to_cart);
        this.binding.tvAddToCart.setTextColor(color);
        this.binding.ivCart.setImageTintList(ColorStateList.valueOf(color));
    }

    private final float designPx(int i) {
        return (this.context.getResources().getDimension(R.dimen._10sdp) * i) / 36.0f;
    }

    private final Integer parseColor(String str) {
        Object m9987constructorimpl;
        if (str != null) {
            try {
                Result.Companion companion = Result.Companion;
                TuningGradientPanel tuningGradientPanel = this;
                m9987constructorimpl = Result.m9987constructorimpl(Integer.valueOf(Color.parseColor(StringsKt.trim((CharSequence) str).toString())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                m9987constructorimpl = Result.m9987constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9993isFailureimpl(m9987constructorimpl)) {
                m9987constructorimpl = null;
            }
            Integer num = (Integer) m9987constructorimpl;
            if (num != null) {
                return Integer.valueOf(num.intValue() | (-16777216));
            }
            return null;
        }
        return null;
    }

    private final String toHex(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & i)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPanel$Companion;", "", "<init>", "()V", "DEFAULT_COLOR_1", "", "DEFAULT_COLOR_2", "PALETTE_COLUMNS", "UNDERLINE_PX", "DESIGN_PX_PER_10SDP", "", "OPAQUE", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
