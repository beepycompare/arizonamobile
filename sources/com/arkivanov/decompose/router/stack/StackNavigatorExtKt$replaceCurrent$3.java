package com.arkivanov.decompose.router.stack;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class StackNavigatorExtKt$replaceCurrent$3<C> implements Function2<List<? extends C>, List<? extends C>, Unit> {
    final Function0<Unit> $onComplete;

    public StackNavigatorExtKt$replaceCurrent$3(Function0<Unit> function0) {
        this.$onComplete = function0;
    }

    @Override
    public Unit invoke(Object obj, Object obj2) {
        invoke((List) ((List) obj), (List) ((List) obj2));
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends C> list, List<? extends C> list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        this.$onComplete.invoke();
    }
}
