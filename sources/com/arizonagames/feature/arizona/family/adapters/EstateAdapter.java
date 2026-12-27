package com.arizonagames.feature.arizona.family.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.arizona.launcher.UpdateServiceContract;
import com.arizonagames.feature.arizona.family.R;
import com.arizonagames.feature.arizona.family.data.FamilyEstateData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import ru.mrlargha.commonui.utils.emoji.ChatEmoji;
import ru.mrlargha.commonui.utils.ui.money.MoneyFormatter;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0016\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000eJ\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/arizonagames/feature/arizona/family/adapters/EstateAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/arizonagames/feature/arizona/family/adapters/EstateItemViewHolder;", "onClick", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "isEstate", "", "estateData", "Lcom/arizonagames/feature/arizona/family/data/FamilyEstateData;", "flagTitle", "", "items", "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "estateColor", "descColor", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "setInfo", "info", "hasEstate", "setFlagTitle", "flag", "moneyRange", "", UpdateServiceContract.BundleKey.CURRENT, UpdateServiceContract.BundleKey.TOTAL, "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EstateAdapter extends RecyclerView.Adapter<EstateItemViewHolder> {
    private final int descColor;
    private final int estateColor;
    private FamilyEstateData estateData;
    private String flagTitle;
    private boolean isEstate;
    private List<Integer> items;
    private final Function1<Integer, Unit> onClick;

    public EstateAdapter(Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.isEstate = true;
        this.estateData = new FamilyEstateData(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, CollectionsKt.emptyList());
        this.flagTitle = "Отсутствует";
        this.items = CollectionsKt.toMutableList(new IntRange(0, 16));
        this.estateColor = Color.parseColor("#E0CA4C");
        this.descColor = Color.parseColor("#ABABAB");
    }

    public final List<Integer> getItems() {
        return this.items;
    }

    public final void setItems(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @Override
    public EstateItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.family_estate_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new EstateItemViewHolder(inflate);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(com.arizonagames.feature.arizona.family.adapters.EstateItemViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.family.adapters.EstateAdapter.onBindViewHolder(com.arizonagames.feature.arizona.family.adapters.EstateItemViewHolder, int):void");
    }

    public static final void onBindViewHolder$lambda$0$0(int i, EstateAdapter estateAdapter, View view) {
        if (i >= 4) {
            estateAdapter.onClick.invoke(Integer.valueOf(i - 4));
        }
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    public final void setInfo(FamilyEstateData info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.estateData = info;
        List<Integer> mutableList = CollectionsKt.toMutableList(new IntRange(0, 3));
        List<Integer> menuIds = info.getMenuIds();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(menuIds, 10));
        for (Number number : menuIds) {
            arrayList.add(Integer.valueOf(number.intValue() + 4));
        }
        mutableList.addAll(arrayList);
        this.items = mutableList;
        this.isEstate = i == 2;
        notifyDataSetChanged();
    }

    public final void setFlagTitle(String flag) {
        String str;
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (flag.length() == 0) {
            str = "Отсутствует";
        } else {
            str = flag.toString();
        }
        this.flagTitle = str;
        notifyDataSetChanged();
    }

    private final CharSequence moneyRange(int i, int i2) {
        ChatEmoji chatEmoji = ChatEmoji.INSTANCE;
        String format$default = MoneyFormatter.format$default(MoneyFormatter.INSTANCE, i, false, null, null, 14, null);
        return ChatEmoji.toSpannable$default(chatEmoji, format$default + " / " + MoneyFormatter.INSTANCE.formatPlain(i2), 0.0f, null, 3, null);
    }
}
