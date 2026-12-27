package com.miami.game.feature.select.server.ui.compose;

import com.miami.game.core.server.model.ServerModel;
import com.miami.game.feature.select.server.ui.SelectServerComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SelectServerScreenKt$SelectServerRoute$3$1 extends FunctionReferenceImpl implements Function1<ServerModel, Unit> {
    SelectServerScreenKt$SelectServerRoute$3$1(Object obj) {
        super(1, obj, SelectServerComponent.class, "onFavorite", "onFavorite(Lcom/miami/game/core/server/model/ServerModel;)V", 0);
    }

    @Override
    public Unit invoke(ServerModel serverModel) {
        invoke2(serverModel);
        return Unit.INSTANCE;
    }

    public final void invoke2(ServerModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SelectServerComponent) this.receiver).onFavorite(p0);
    }
}
