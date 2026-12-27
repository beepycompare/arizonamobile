package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainEntrench$onCreate$8$1$1$5$1 extends FunctionReferenceImpl implements Function2<String, Function1<? super Boolean, ? extends Unit>, Unit> {
    MainEntrench$onCreate$8$1$1$5$1(Object obj) {
        super(2, obj, MainEntrench.class, "selectSeason", "selectSeason(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override
    public Unit invoke(String str, Function1<? super Boolean, ? extends Unit> function1) {
        invoke2(str, (Function1<? super Boolean, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke2(String p0, Function1<? super Boolean, Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((MainEntrench) this.receiver).selectSeason(p0, p1);
    }
}
