package com.miami.game.feature.settings.ui.compose;

import com.miami.game.feature.download.dialog.ui.connection.ConnectionData;
import com.miami.game.feature.settings.ui.SettingsComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SettingsScreenKt$SettingsRoute$26$1 extends FunctionReferenceImpl implements Function1<ConnectionData, Unit> {
    SettingsScreenKt$SettingsRoute$26$1(Object obj) {
        super(1, obj, SettingsComponent.class, "onConnectGame", "onConnectGame(Lcom/miami/game/feature/download/dialog/ui/connection/ConnectionData;)V", 0);
    }

    @Override
    public Unit invoke(ConnectionData connectionData) {
        invoke2(connectionData);
        return Unit.INSTANCE;
    }

    public final void invoke2(ConnectionData p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SettingsComponent) this.receiver).onConnectGame(p0);
    }
}
