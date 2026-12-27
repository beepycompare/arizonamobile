package com.arizonagames.feature.arizona.bank.ui;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"applyVerticalEdgeFade", "", "Landroidx/recyclerview/widget/RecyclerView;", "fadeLengthPx", "", "bank"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BankRecyclerEdgeFadeKt {
    public static final void applyVerticalEdgeFade(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        if (i <= 0) {
            return;
        }
        recyclerView.setLayerType(2, null);
        recyclerView.addItemDecoration(new BankEdgeFadeDecoration(i));
    }
}
