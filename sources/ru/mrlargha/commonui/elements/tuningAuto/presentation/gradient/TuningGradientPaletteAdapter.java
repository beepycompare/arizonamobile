package ru.mrlargha.commonui.elements.tuningAuto.presentation.gradient;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.databinding.ItemTuningGradientColorBinding;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u001c\u0010\u0013\u001a\u00020\b2\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0018"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPaletteAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPaletteAdapter$ColorViewHolder;", "colors", "", "", "onColorClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "selectedColor", "Ljava/lang/Integer;", "setSelectedColor", "color", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "ColorViewHolder", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TuningGradientPaletteAdapter extends RecyclerView.Adapter<ColorViewHolder> {
    private final List<Integer> colors;
    private final Function1<Integer, Unit> onColorClick;
    private Integer selectedColor;

    public TuningGradientPaletteAdapter(List<Integer> colors, Function1<? super Integer, Unit> onColorClick) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(onColorClick, "onColorClick");
        this.colors = colors;
        this.onColorClick = onColorClick;
    }

    public final void setSelectedColor(int i) {
        Integer num = this.selectedColor;
        if (num != null && num.intValue() == i) {
            return;
        }
        Integer num2 = this.selectedColor;
        int indexOf = num2 != null ? this.colors.indexOf(Integer.valueOf(num2.intValue())) : -1;
        this.selectedColor = Integer.valueOf(i);
        if (indexOf >= 0) {
            notifyItemChanged(indexOf);
        }
        Integer valueOf = Integer.valueOf(this.colors.indexOf(Integer.valueOf(i)));
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            notifyItemChanged(valueOf.intValue());
        }
    }

    @Override
    public ColorViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemTuningGradientColorBinding inflate = ItemTuningGradientColorBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ColorViewHolder(this, inflate);
    }

    @Override
    public void onBindViewHolder(ColorViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.colors.get(i).intValue());
    }

    @Override
    public int getItemCount() {
        return this.colors.size();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPaletteAdapter$ColorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/ItemTuningGradientColorBinding;", "<init>", "(Lru/mrlargha/commonui/elements/tuningAuto/presentation/gradient/TuningGradientPaletteAdapter;Lru/mrlargha/commonui/databinding/ItemTuningGradientColorBinding;)V", "strokeWidth", "", "bind", "", "color", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class ColorViewHolder extends RecyclerView.ViewHolder {
        private final ItemTuningGradientColorBinding binding;
        private final int strokeWidth;
        final TuningGradientPaletteAdapter this$0;

        public ColorViewHolder(TuningGradientPaletteAdapter tuningGradientPaletteAdapter, ItemTuningGradientColorBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = tuningGradientPaletteAdapter;
            this.binding = binding;
            this.strokeWidth = binding.getRoot().getResources().getDimensionPixelSize(R.dimen._1sdp);
        }

        public final void bind(final int i) {
            View view = this.binding.viewColor;
            GradientDrawable gradientDrawable = new GradientDrawable();
            TuningGradientPaletteAdapter tuningGradientPaletteAdapter = this.this$0;
            gradientDrawable.setColor(i);
            Integer num = tuningGradientPaletteAdapter.selectedColor;
            if (num != null && i == num.intValue()) {
                gradientDrawable.setStroke(this.strokeWidth, -1);
            }
            view.setBackground(gradientDrawable);
            FrameLayout root = this.binding.getRoot();
            final TuningGradientPaletteAdapter tuningGradientPaletteAdapter2 = this.this$0;
            root.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    TuningGradientPaletteAdapter.this.onColorClick.invoke(Integer.valueOf(i));
                }
            });
        }
    }
}
