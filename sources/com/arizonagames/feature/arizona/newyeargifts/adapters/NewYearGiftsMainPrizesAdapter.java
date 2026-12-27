package com.arizonagames.feature.arizona.newyeargifts.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftPrize;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsMainPrizeItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0010\u0011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "ViewHolder", "DiffCallback", "Companion", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsMainPrizesAdapter extends ListAdapter<NewYearGiftPrize, ViewHolder> {
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int ROW_BACKGROUND_ALPHA = 179;
    @Deprecated
    public static final int ROW_BORDER_ALPHA = 153;

    public NewYearGiftsMainPrizesAdapter() {
        super(DiffCallback.INSTANCE);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMainPrizeItemBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMainPrizeItemBinding;)V", "getBinding", "()Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsMainPrizeItemBinding;", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final NewYearGiftsMainPrizeItemBinding binding;

        public ViewHolder(NewYearGiftsMainPrizeItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final NewYearGiftsMainPrizeItemBinding getBinding() {
            return this.binding;
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        NewYearGiftsMainPrizeItemBinding inflate = NewYearGiftsMainPrizeItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        NewYearGiftsMainPrizeItemBinding binding = holder.getBinding();
        NewYearGiftPrize item = getItem(i);
        int color = item.getRarity().getColor();
        CustomCardView card = binding.card;
        Intrinsics.checkNotNullExpressionValue(card, "card");
        int alphaComponent = ColorUtils.setAlphaComponent(color, 179);
        i2 = NewYearGiftsMainPrizesAdapterKt.ROW_BACKGROUND_END;
        CustomCardView.setBackground$default(card, alphaComponent, i2, null, null, 12, null);
        binding.card.setBorder(ColorUtils.setAlphaComponent(color, 153));
        binding.tvRarity.setText(item.getRarity().getLabel());
        binding.tvName.setText(NewYearGiftsUiKt.newYearItemName(item.getItemId()));
        ImageView ivPrize = binding.ivPrize;
        Intrinsics.checkNotNullExpressionValue(ivPrize, "ivPrize");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivPrize, item.getItemId());
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsMainPrizesAdapter$Companion;", "", "<init>", "()V", "ROW_BACKGROUND_ALPHA", "", "ROW_BORDER_ALPHA", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
