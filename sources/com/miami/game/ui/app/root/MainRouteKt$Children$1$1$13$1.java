package com.miami.game.ui.app.root;

import com.miami.game.core.app.root.nav.main.MainComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainRouteKt$Children$1$1$13$1 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    MainRouteKt$Children$1$1$13$1(Object obj) {
        super(1, obj, MainComponent.class, "navigateToRepairGameDialog", "navigateToRepairGameDialog(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override
    public Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke2(Function0<Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainComponent) this.receiver).navigateToRepairGameDialog(p0);
    }
}
