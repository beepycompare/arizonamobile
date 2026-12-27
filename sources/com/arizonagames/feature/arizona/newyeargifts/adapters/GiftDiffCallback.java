package com.arizonagames.feature.arizona.newyeargifts.adapters;

import androidx.recyclerview.widget.DiffUtil;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGift;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/GiftDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class GiftDiffCallback extends DiffUtil.ItemCallback<NewYearGift> {
    public static final GiftDiffCallback INSTANCE = new GiftDiffCallback();

    private GiftDiffCallback() {
    }

    @Override
    public boolean areItemsTheSame(NewYearGift oldItem, NewYearGift newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getGiftKind() == newItem.getGiftKind();
    }

    @Override
    public boolean areContentsTheSame(NewYearGift oldItem, NewYearGift newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }
}
