package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainEntrench$onCreate$8$1$1$4$1 extends FunctionReferenceImpl implements Function1<Function1<? super Boolean, ? extends Unit>, Unit> {
    MainEntrench$onCreate$8$1$1$4$1(Object obj) {
        super(1, obj, MainEntrench.class, "deleteViceCityContent", "deleteViceCityContent(Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override
    public Unit invoke(Function1<? super Boolean, ? extends Unit> function1) {
        invoke2((Function1<? super Boolean, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke2(Function1<? super Boolean, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainEntrench) this.receiver).deleteViceCityContent(p0);
    }
}
