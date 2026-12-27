package com.miami.game.feature.select.server.ui.compose;

import com.miami.game.feature.select.server.ui.SelectServerComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class SelectServerScreenKt$SelectServerRoute$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    SelectServerScreenKt$SelectServerRoute$5$1(Object obj) {
        super(0, obj, SelectServerComponent.class, "onFavoriteList", "onFavoriteList()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((SelectServerComponent) this.receiver).onFavoriteList();
    }
}
