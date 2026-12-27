package com.miami.game.feature.download.dialog.ui.download;

import com.miami.game.feature.download.dialog.ui.common.CommonDialogComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewVersionAvailableDialogKt$NewVersionAvailableDialogRoute$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    NewVersionAvailableDialogKt$NewVersionAvailableDialogRoute$2$1(Object obj) {
        super(0, obj, CommonDialogComponent.class, "onConfirm", "onConfirm()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((CommonDialogComponent) this.receiver).onConfirm();
    }
}
