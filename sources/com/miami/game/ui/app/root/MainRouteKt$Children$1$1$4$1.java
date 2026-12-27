package com.miami.game.ui.app.root;

import com.miami.game.core.app.root.nav.main.MainComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainRouteKt$Children$1$1$4$1 extends FunctionReferenceImpl implements Function2<Function0<? extends Unit>, String, Unit> {
    MainRouteKt$Children$1$1$4$1(Object obj) {
        super(2, obj, MainComponent.class, "navigateToErrorDialog", "navigateToErrorDialog(Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", 0);
    }

    @Override
    public Unit invoke(Function0<? extends Unit> function0, String str) {
        invoke2((Function0<Unit>) function0, str);
        return Unit.INSTANCE;
    }

    public final void invoke2(Function0<Unit> p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((MainComponent) this.receiver).navigateToErrorDialog(p0, p1);
    }
}
