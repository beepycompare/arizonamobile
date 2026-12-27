package com.arizonagames.feature.arizona.newyeargifts.adapters;

import android.view.View;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.arizonagames.feature.arizona.newyeargifts.NewYearGift;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0004H\u0004¢\u0006\u0002\u0010\u001aR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/arizonagames/feature/arizona/newyeargifts/adapters/NewYearGiftsSelectableAdapter;", "VH", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;", "onClick", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "", "selectedKind", "getSelectedKind", "()Ljava/lang/Integer;", "setSelectedKind", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isEnabled", "", "()Z", "setEnabled", "(Z)V", "bindClick", "holder", "gift", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGift;)V", "new-year-gifts"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class NewYearGiftsSelectableAdapter<VH extends RecyclerView.ViewHolder> extends ListAdapter<NewYearGift, VH> {
    private boolean isEnabled;
    private final Function1<NewYearGift, Unit> onClick;
    private Integer selectedKind;

    public NewYearGiftsSelectableAdapter(Function1<? super NewYearGift, Unit> onClick) {
        super(GiftDiffCallback.INSTANCE);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.isEnabled = true;
    }

    public final Integer getSelectedKind() {
        return this.selectedKind;
    }

    public final void setSelectedKind(Integer num) {
        if (Intrinsics.areEqual(this.selectedKind, num)) {
            return;
        }
        this.selectedKind = num;
        notifyItemRangeChanged(0, getItemCount());
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    static final void bindClick$lambda$0(NewYearGiftsSelectableAdapter newYearGiftsSelectableAdapter, NewYearGift newYearGift, View view) {
        if (newYearGiftsSelectableAdapter.isEnabled) {
            newYearGiftsSelectableAdapter.onClick.invoke(newYearGift);
        }
    }

    protected final void bindClick(VH holder, final NewYearGift gift) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(gift, "gift");
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NewYearGiftsSelectableAdapter.bindClick$lambda$0(NewYearGiftsSelectableAdapter.this, gift, view);
            }
        });
    }
}
