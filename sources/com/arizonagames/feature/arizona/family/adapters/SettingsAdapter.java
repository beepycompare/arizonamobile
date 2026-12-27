package com.arizonagames.feature.arizona.family.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.arizonagames.feature.arizona.family.R;
import com.arizonagames.feature.arizona.family.data.FamilySettingsData;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0016\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0014R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/arizonagames/feature/arizona/family/adapters/SettingsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/arizonagames/feature/arizona/family/adapters/SettingsItemViewHolder;", "onClick", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "estate", "settingsData", "Lcom/arizonagames/feature/arizona/family/data/FamilySettingsData;", "onlineCount", "items", "", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "allianceName", "", "estateColor", "descColor", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "setInfo", "haveEstate", "setAllianceTitle", "title", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SettingsAdapter extends RecyclerView.Adapter<SettingsItemViewHolder> {
    private String allianceName;
    private final int descColor;
    private int estate;
    private final int estateColor;
    private List<Integer> items;
    private final Function1<Integer, Unit> onClick;
    private int onlineCount;
    private FamilySettingsData settingsData;

    public SettingsAdapter(Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.settingsData = new FamilySettingsData(-1L, -1L, 0);
        this.onlineCount = 40;
        this.items = CollectionsKt.toMutableList(new IntRange(0, 18));
        this.allianceName = "Создать альянс";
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
    public SettingsItemViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.family_settings_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SettingsItemViewHolder(inflate);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindViewHolder(com.arizonagames.feature.arizona.family.adapters.SettingsItemViewHolder r13, int r14) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizonagames.feature.arizona.family.adapters.SettingsAdapter.onBindViewHolder(com.arizonagames.feature.arizona.family.adapters.SettingsItemViewHolder, int):void");
    }

    public static final void onBindViewHolder$lambda$0$0(SettingsAdapter settingsAdapter, int i, View view) {
        settingsAdapter.onClick.invoke(Integer.valueOf(i));
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    public final void setInfo(int i, FamilySettingsData settingsData) {
        Intrinsics.checkNotNullParameter(settingsData, "settingsData");
        List<Integer> mutableList = CollectionsKt.toMutableList(new IntRange(0, 17));
        this.items = mutableList;
        if (i == 0) {
            final Function1 function1 = new Function1() {
                @Override
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SettingsAdapter.setInfo$lambda$0((Integer) obj));
                }
            };
            mutableList.removeIf(new Predicate() {
                @Override
                public final boolean test(Object obj) {
                    boolean booleanValue;
                    booleanValue = ((Boolean) Function1.this.invoke(obj)).booleanValue();
                    return booleanValue;
                }
            });
        }
        this.estate = i;
        this.settingsData = settingsData;
        notifyDataSetChanged();
    }

    static final boolean setInfo$lambda$0(Integer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.intValue() == 17;
    }

    public final void setAllianceTitle(String title) {
        String str;
        Intrinsics.checkNotNullParameter(title, "title");
        if (title.length() == 0) {
            str = "Создать альянс";
        } else {
            str = title.toString();
        }
        this.allianceName = str;
        notifyDataSetChanged();
    }
}
