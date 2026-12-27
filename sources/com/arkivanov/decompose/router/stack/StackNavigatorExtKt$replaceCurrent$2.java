package com.arkivanov.decompose.router.stack;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class StackNavigatorExtKt$replaceCurrent$2<C> implements Function1<List<? extends C>, List<? extends C>> {
    final C $configuration;

    public StackNavigatorExtKt$replaceCurrent$2(C c) {
        this.$configuration = c;
    }

    @Override
    public Object invoke(Object obj) {
        return invoke((List) ((List) obj));
    }

    public final List<C> invoke(List<? extends C> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.plus((Collection<? extends C>) CollectionsKt.dropLast(it, 1), this.$configuration);
    }
}
