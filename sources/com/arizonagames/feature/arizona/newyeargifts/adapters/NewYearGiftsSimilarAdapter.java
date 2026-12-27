package com.arizonagames.feature.arizona.newyeargifts.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGift;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGiftsUiKt;
import com.arizonagames.feature.arizona.newyeargifts.R;
import com.arizonagames.feature.arizona.newyeargifts.databinding.NewYearGiftsSimilarItemBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.utils.ui.CustomCardView;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\rH\u0016¨\u0006\u0012"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSimilarAdapter;", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSelectableAdapter;", "Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSimilarAdapter$ViewHolder;", "onClick", "Lkotlin/Function1;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NewYearGiftsSimilarAdapter extends NewYearGiftsSelectableAdapter<ViewHolder> {
    public NewYearGiftsSimilarAdapter(Function1<? super NewYearGift, Unit> onClick) {
        super(onClick);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSimilarAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsSimilarItemBinding;", "<init>", "(Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsSimilarItemBinding;)V", "getBinding", "()Lcom/arizonagames/feature/arizona/newyeargifts/databinding/NewYearGiftsSimilarItemBinding;", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final NewYearGiftsSimilarItemBinding binding;

        public ViewHolder(NewYearGiftsSimilarItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final NewYearGiftsSimilarItemBinding getBinding() {
            return this.binding;
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        NewYearGiftsSimilarItemBinding inflate = NewYearGiftsSimilarItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        NewYearGiftsSimilarItemBinding binding = holder.getBinding();
        NewYearGift item = getItem(i);
        ImageView ivGift = binding.ivGift;
        Intrinsics.checkNotNullExpressionValue(ivGift, "ivGift");
        NewYearGiftsUiKt.loadNewYearItemIcon(ivGift, item.getItemId());
        ImageView ivName = binding.ivName;
        Intrinsics.checkNotNullExpressionValue(ivName, "ivName");
        TextView tvName = binding.tvName;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        NewYearGiftsUiKt.bindGiftName(ivName, tvName, item);
        binding.tvCount.setText(binding.getRoot().getContext().getString(R.string.new_year_gifts_count_badge, NewYearGiftsUiKt.formatDecimal(item.getCount())));
        CustomCardView card = binding.card;
        Intrinsics.checkNotNullExpressionValue(card, "card");
        int giftKind = item.getGiftKind();
        Integer selectedKind = getSelectedKind();
        NewYearGiftsSimilarAdapterKt.setGiftSelected(card, selectedKind != null && giftKind == selectedKind.intValue());
        Intrinsics.checkNotNull(item);
        bindClick(holder, item);
    }
}
