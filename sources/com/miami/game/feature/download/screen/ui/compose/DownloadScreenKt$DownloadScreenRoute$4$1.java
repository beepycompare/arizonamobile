package com.miami.game.feature.download.screen.ui.compose;

import com.miami.game.feature.download.screen.ui.DownloadScreenComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class DownloadScreenKt$DownloadScreenRoute$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DownloadScreenKt$DownloadScreenRoute$4$1(Object obj) {
        super(0, obj, DownloadScreenComponent.class, "onSoundClick", "onSoundClick()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((DownloadScreenComponent) this.receiver).onSoundClick();
    }
}
