package ru.mrlargha.commonui.elements.craft.presentation.viewHolder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.databinding.ItemMenuBtnBinding;
import ru.mrlargha.commonui.elements.craft.domain.CategoryItem;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lru/mrlargha/commonui/elements/craft/presentation/viewHolder/CraftMenuViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lru/mrlargha/commonui/databinding/ItemMenuBtnBinding;", "onItemClicked", "Lkotlin/Function2;", "", "", "<init>", "(Lru/mrlargha/commonui/databinding/ItemMenuBtnBinding;Lkotlin/jvm/functions/Function2;)V", "bind", FishingGameProtocol.CATCH_TYPE_ITEM, "Lru/mrlargha/commonui/elements/craft/domain/CategoryItem;", "position", "selectedItemPosition", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CraftMenuViewHolder extends RecyclerView.ViewHolder {
    private final ItemMenuBtnBinding binding;
    private final Function2<Integer, Integer, Unit> onItemClicked;

    public CraftMenuViewHolder(ItemMenuBtnBinding binding, Function2<? super Integer, ? super Integer, Unit> onItemClicked) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.binding = binding;
        this.onItemClicked = onItemClicked;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(final ru.mrlargha.commonui.elements.craft.domain.CategoryItem r6, int r7, int r8) {
        /*
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            ru.mrlargha.commonui.databinding.ItemMenuBtnBinding r0 = r5.binding
            android.widget.TextView r1 = r0.tvCraftMenu
            boolean r2 = ru.mrlargha.commonui.utils.UtilsKt.isArizonaType()
            r3 = 0
            if (r2 == 0) goto L4a
            java.lang.String r2 = r6.getName()
            if (r2 == 0) goto L2c
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            r4 = r4 ^ 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L2a
            r3 = r2
        L2a:
            if (r3 != 0) goto L47
        L2c:
            java.util.ArrayList r2 = ru.mrlargha.commonui.elements.craft.domain.CraftResponseKt.getArizonaCraftCategories()
            java.util.List r2 = (java.util.List) r2
            int r3 = r6.getCategory()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r3)
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L47
            int r2 = r6.getCategory()
            java.lang.String r3 = java.lang.String.valueOf(r2)
        L47:
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            goto L85
        L4a:
            java.util.ArrayList r2 = ru.mrlargha.commonui.elements.craft.domain.CraftResponseKt.getRodinaCraftCategories()
            java.util.List r2 = (java.util.List) r2
            int r4 = r6.getCategory()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r4)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L82
            java.lang.String r2 = r6.getName()
            if (r2 == 0) goto L76
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            r4 = r4 ^ 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L76
            r3 = r2
        L76:
            if (r3 != 0) goto L81
            int r2 = r6.getCategory()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L82
        L81:
            r2 = r3
        L82:
            r3 = r2
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
        L85:
            r1.setText(r3)
            if (r7 != r8) goto L99
            androidx.constraintlayout.widget.ConstraintLayout r7 = r0.parentLayout
            int r8 = ru.mrlargha.commonui.R.drawable.paralel_white
            r7.setBackgroundResource(r8)
            android.widget.TextView r7 = r0.tvCraftMenu
            r8 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r7.setTextColor(r8)
            goto La6
        L99:
            androidx.constraintlayout.widget.ConstraintLayout r7 = r0.parentLayout
            int r8 = ru.mrlargha.commonui.R.drawable.paralel_grey
            r7.setBackgroundResource(r8)
            android.widget.TextView r7 = r0.tvCraftMenu
            r8 = -1
            r7.setTextColor(r8)
        La6:
            androidx.constraintlayout.widget.ConstraintLayout r7 = r0.getRoot()
            ru.mrlargha.commonui.elements.craft.presentation.viewHolder.CraftMenuViewHolder$$ExternalSyntheticLambda0 r8 = new ru.mrlargha.commonui.elements.craft.presentation.viewHolder.CraftMenuViewHolder$$ExternalSyntheticLambda0
            r8.<init>()
            r7.setOnClickListener(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mrlargha.commonui.elements.craft.presentation.viewHolder.CraftMenuViewHolder.bind(ru.mrlargha.commonui.elements.craft.domain.CategoryItem, int, int):void");
    }

    public static final void bind$lambda$0$2(CraftMenuViewHolder craftMenuViewHolder, CategoryItem categoryItem, View view) {
        int bindingAdapterPosition = craftMenuViewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1) {
            craftMenuViewHolder.onItemClicked.invoke(Integer.valueOf(categoryItem.getCategory()), Integer.valueOf(bindingAdapterPosition));
        }
    }
}
