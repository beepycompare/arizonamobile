package com.arizonagames.feature.minigames.fishing;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.arizona.common.utils.EasyAnimation;
import com.arizonagames.feature.minigames.fishing.FishingScreen;
import com.arizonagames.feature.minigames.fishing.databinding.FishingItemBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\u0014\u0010\u001b\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001dJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\nJ\u001c\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\n2\f\b\u0001\u0010\f\u001a\u00020\r:\u0002\b\u000eR\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\u00020\r8\u0002@\u0002X\u0083\u000e\u0092\u0002\u0002\b\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/arizonagames/feature/minigames/fishing/FishingAdapter$ViewHolder;", "<init>", "()V", "fishInfoList", "Ljava/util/ArrayList;", "Lcom/arizonagames/feature/minigames/fishing/FishingScreen$Companion$FishInfo;", "Lkotlin/collections/ArrayList;", "isComputerFolderMode", "", "isHideMode", "coverImageRes", "", "Landroidx/annotation/DrawableRes;", "onItemClickListener", "Lcom/arizonagames/feature/minigames/fishing/FishingAdapter$OnItemClickListener;", "setOnItemClickListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "addItems", "infoList", "", "setComputerFolderMode", "enabled", "setHideMode", "OnItemClickListener", "ViewHolder", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingAdapter extends RecyclerView.Adapter<ViewHolder> {
    private int coverImageRes;
    private final ArrayList<FishingScreen.Companion.FishInfo> fishInfoList = new ArrayList<>();
    private boolean isComputerFolderMode;
    private boolean isHideMode;
    private OnItemClickListener onItemClickListener;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingAdapter$OnItemClickListener;", "", "callback", "", TtmlNode.ATTR_ID, "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "isPressed", "", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface OnItemClickListener {
        void callback(int i, String str, boolean z);
    }

    public final void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.onItemClickListener = onItemClickListener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.fishing_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FishingScreen.Companion.FishInfo fishInfo = this.fishInfoList.get(i);
        Intrinsics.checkNotNullExpressionValue(fishInfo, "get(...)");
        final FishingScreen.Companion.FishInfo fishInfo2 = fishInfo;
        final FishingItemBinding binding = holder.getBinding();
        if (this.isHideMode && !fishInfo2.isPressed()) {
            binding.itemImg.setImageResource(this.coverImageRes);
        } else if (!Intrinsics.areEqual(fishInfo2.getType(), "empty")) {
            binding.itemImg.setImageResource(fishInfo2.getImg());
        } else {
            binding.itemImg.setImageDrawable(null);
        }
        if (!this.isComputerFolderMode && Intrinsics.areEqual(fishInfo2.getType(), "fish") && fishInfo2.isPressed()) {
            binding.acceptMask.setVisibility(0);
        } else {
            binding.acceptMask.setVisibility(8);
        }
        EasyAnimation easyAnimation = EasyAnimation.INSTANCE;
        ConstraintLayout fishingItem = binding.fishingItem;
        Intrinsics.checkNotNullExpressionValue(fishingItem, "fishingItem");
        EasyAnimation.animateClick$default(easyAnimation, fishingItem, 0L, new Function0() {
            @Override
            public final Object invoke() {
                Unit onBindViewHolder$lambda$0$0;
                onBindViewHolder$lambda$0$0 = FishingAdapter.onBindViewHolder$lambda$0$0(FishingAdapter.this, fishInfo2, binding);
                return onBindViewHolder$lambda$0$0;
            }
        }, null, 5, null);
    }

    public static final Unit onBindViewHolder$lambda$0$0(FishingAdapter fishingAdapter, FishingScreen.Companion.FishInfo fishInfo, FishingItemBinding fishingItemBinding) {
        if ((fishingAdapter.isComputerFolderMode || fishingAdapter.isHideMode) && fishInfo.isPressed()) {
            return Unit.INSTANCE;
        }
        fishInfo.setPressed(true);
        OnItemClickListener onItemClickListener = null;
        if (fishingAdapter.isComputerFolderMode) {
            fishingItemBinding.acceptMask.setVisibility(8);
            if (Intrinsics.areEqual(fishInfo.getType(), "fish")) {
                fishInfo.setImg(R.drawable.fishing_computer_element_one);
            } else {
                fishInfo.setImg(R.drawable.fishing_computer_trash_element);
                fishInfo.setType("bomb");
            }
        } else if (fishingAdapter.isHideMode) {
            if (Intrinsics.areEqual(fishInfo.getType(), "fish")) {
                fishingItemBinding.itemImg.setImageResource(fishInfo.getImg());
                fishingItemBinding.acceptMask.setVisibility(0);
            } else if (Intrinsics.areEqual(fishInfo.getType(), "trash") || Intrinsics.areEqual(fishInfo.getType(), "bomb")) {
                fishingItemBinding.itemImg.setImageResource(fishInfo.getImg());
                fishingItemBinding.acceptMask.setVisibility(8);
            } else {
                fishInfo.setType("empty");
                fishingItemBinding.itemImg.setImageDrawable(null);
                fishingItemBinding.acceptMask.setVisibility(8);
            }
        } else if (Intrinsics.areEqual(fishInfo.getType(), "fish")) {
            fishingItemBinding.acceptMask.setVisibility(0);
        } else if (Intrinsics.areEqual(fishInfo.getType(), "trash") || Intrinsics.areEqual(fishInfo.getType(), "bomb")) {
            fishInfo.setImg(R.drawable.fishing_bomb);
            fishInfo.setType("bomb");
            fishingItemBinding.acceptMask.setVisibility(8);
        } else {
            fishInfo.setType("empty");
            fishingItemBinding.acceptMask.setVisibility(8);
        }
        OnItemClickListener onItemClickListener2 = fishingAdapter.onItemClickListener;
        if (onItemClickListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        } else {
            onItemClickListener = onItemClickListener2;
        }
        onItemClickListener.callback(fishInfo.getId(), fishInfo.getType(), true);
        fishingAdapter.notifyItemChanged(fishingAdapter.fishInfoList.indexOf(fishInfo));
        return Unit.INSTANCE;
    }

    @Override
    public int getItemCount() {
        return this.fishInfoList.size();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/fishing/FishingAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "binding", "Lcom/arizonagames/feature/minigames/fishing/databinding/FishingItemBinding;", "getBinding", "()Lcom/arizonagames/feature/minigames/fishing/databinding/FishingItemBinding;", "fishing"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final FishingItemBinding binding;

        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            FishingItemBinding bind = FishingItemBinding.bind(view);
            Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
            this.binding = bind;
        }

        public final FishingItemBinding getBinding() {
            return this.binding;
        }
    }

    public final void addItems(List<FishingScreen.Companion.FishInfo> infoList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        this.fishInfoList.clear();
        this.fishInfoList.addAll(infoList);
        notifyDataSetChanged();
    }

    public final void setComputerFolderMode(boolean z) {
        this.isComputerFolderMode = z;
    }

    public final void setHideMode(boolean z, int i) {
        this.isHideMode = z;
        this.coverImageRes = i;
    }
}
