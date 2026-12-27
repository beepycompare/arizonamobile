package com.miami.game.feature.download.dialog.ui.error.compose;

import com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NoNetworkErrorDialogKt$NoNetworkErrorDialogRoute$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    NoNetworkErrorDialogKt$NoNetworkErrorDialogRoute$2$1(Object obj) {
        super(0, obj, ErrorDialogComponent.class, "onRetryFun", "onRetryFun()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((ErrorDialogComponent) this.receiver).onRetryFun();
    }
}
