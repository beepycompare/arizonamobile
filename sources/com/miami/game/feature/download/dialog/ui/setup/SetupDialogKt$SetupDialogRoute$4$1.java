package com.miami.game.feature.download.dialog.ui.setup;

import com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SetupDialogKt$SetupDialogRoute$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SetupDialogKt$SetupDialogRoute$4$1(Object obj) {
        super(0, obj, CommonDialogComponent.class, "openPolicy", "openPolicy()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((CommonDialogComponent) this.receiver).openPolicy();
    }
}
