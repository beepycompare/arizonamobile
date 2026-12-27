package com.miami.game.feature.settings.ui.compose;

import com.miami.game.feature.settings.ui.SettingsComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsRoute$16$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SettingsScreenKt$SettingsRoute$16$1(Object obj) {
        super(0, obj, SettingsComponent.class, "onDebugAutoConnectTestServer", "onDebugAutoConnectTestServer()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((SettingsComponent) this.receiver).onDebugAutoConnectTestServer();
    }
}
