package com.arizonagames.feature.arizona.newyeargifts.adapters;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftPrize;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.adapters.NewYearGiftsPrizesAdapter;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsPrizeItemBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.R;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B=\u0012\u000e\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005:\u0002\b\u0006\u0012\f\b\u0001\u0010\u0007\u001a\u00020\u0005:\u0002\b\u0006\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u0092\u0002\u0002\b\u0006¢\u0006\u0004\n\u0002\u0010\rR\u0015\u0010\u0007\u001a\u00020\u00058\u0002X\u0083\u0004\u0092\u0002\u0002\b\u0006¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter$PrizeViewHolder;", "widthRes", "", "Landroidx/annotation/DimenRes;", "heightRes", "onPrizeClick", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/Integer;ILkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "PrizeViewHolder", "DiffCallback", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsPrizesAdapter extends ListAdapter<NewYearGiftPrize, PrizeViewHolder> {
    private final int heightRes;
    private final Function1<NewYearGiftPrize, Unit> onPrizeClick;
    private final Integer widthRes;

    public NewYearGiftsPrizesAdapter(Integer num, int i, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, i, (i2 & 4) != 0 ? null : function1);
    }

    public NewYearGiftsPrizesAdapter(Integer num, int i, Function1<? super NewYearGiftPrize, Unit> function1) {
        super(DiffCallback.INSTANCE);
        this.widthRes = num;
        this.heightRes = i;
        this.onPrizeClick = function1;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter$PrizeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsPrizeItemBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsPrizeItemBinding;)V", "getBinding", "()Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsPrizeItemBinding;", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class PrizeViewHolder extends RecyclerView.ViewHolder {
        private final NewYearGiftsPrizeItemBinding binding;

        public final NewYearGiftsPrizeItemBinding getBinding() {
            return this.binding;
        }

        public PrizeViewHolder(NewYearGiftsPrizeItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }
    }

    @Override
    public PrizeViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        NewYearGiftsPrizeItemBinding inflate = NewYearGiftsPrizeItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        Resources resources = parent.getResources();
        CustomCardView root = inflate.getRoot();
        ViewGroup.LayoutParams layoutParams = inflate.getRoot().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Integer num = this.widthRes;
        if (num != null) {
            Intrinsics.checkNotNull(resources);
            i2 = Integer.valueOf(resources.getDimensionPixelSize(num.intValue())).intValue();
        } else {
            i2 = -1;
        }
        marginLayoutParams.width = i2;
        marginLayoutParams.height = resources.getDimensionPixelSize(this.heightRes);
        if (this.widthRes == null) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._2sdp);
            marginLayoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
        root.setLayoutParams(marginLayoutParams);
        final PrizeViewHolder prizeViewHolder = new PrizeViewHolder(inflate);
        final Function1<NewYearGiftPrize, Unit> function1 = this.onPrizeClick;
        if (function1 != null) {
            inflate.getRoot().setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    NewYearGiftsPrizesAdapter.onCreateViewHolder$lambda$1$0$0(NewYearGiftsPrizesAdapter.PrizeViewHolder.this, function1, this, view);
                }
            });
        }
        return prizeViewHolder;
    }

    public static final void onCreateViewHolder$lambda$1$0$0(PrizeViewHolder prizeViewHolder, Function1 function1, NewYearGiftsPrizesAdapter newYearGiftsPrizesAdapter, View view) {
        int bindingAdapterPosition = prizeViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1) {
            NewYearGiftPrize item = newYearGiftsPrizesAdapter.getItem(bindingAdapterPosition);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            function1.invoke(item);
        }
    }

    @Override
    public void onBindViewHolder(PrizeViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        NewYearGiftsPrizeItemBinding binding = holder.getBinding();
        NewYearGiftPrize item = getItem(i);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        NewYearGiftsUiKt.bindPrize(binding, item, false);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsPrizesAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class DiffCallback extends DiffUtil.ItemCallback<NewYearGiftPrize> {
        public static final DiffCallback INSTANCE = new DiffCallback();

        private DiffCallback() {
        }

        @Override
        public boolean areItemsTheSame(NewYearGiftPrize oldItem, NewYearGiftPrize newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getItemId(), newItem.getItemId()) && oldItem.getRarity().getIndex() == newItem.getRarity().getIndex();
        }

        @Override
        public boolean areContentsTheSame(NewYearGiftPrize oldItem, NewYearGiftPrize newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
