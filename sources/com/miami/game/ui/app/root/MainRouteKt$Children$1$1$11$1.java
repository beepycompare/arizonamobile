package com.miami.game.ui.app.root;

import com.miami.game.core.app.root.nav.main.MainComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainRouteKt$Children$1$1$11$1 extends FunctionReferenceImpl implements Function0<Unit> {
    MainRouteKt$Children$1$1$11$1(Object obj) {
        super(0, obj, MainComponent.class, "navigateToRepairGameSuccessDialog", "navigateToRepairGameSuccessDialog()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((MainComponent) this.receiver).navigateToRepairGameSuccessDialog();
    }
}
