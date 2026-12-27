package com.arkivanov.decompose.router.stack;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class StackNavigatorExtKt$replaceAll$2<C> implements Function1<List<? extends C>, List<? extends C>> {
    final C[] $configurations;

    public StackNavigatorExtKt$replaceAll$2(C[] cArr) {
        this.$configurations = cArr;
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((List) ((List) obj));
    }

    public final List<C> invoke(List<? extends C> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ArraysKt.toList(this.$configurations);
    }
}
