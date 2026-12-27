package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackDispatcher;
import com.arkivanov.essenty.backhandler.BackEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class DefaultChildBackHandler$parentCallback$1 extends AdaptedFunctionReference implements Function1<BackEvent, Unit> {
    DefaultChildBackHandler$parentCallback$1(Object obj) {
        super(1, obj, BackDispatcher.class, "startPredictiveBack", "startPredictiveBack(Lcom/arkivanov/essenty/backhandler/BackEvent;)Z", 8);
    }

    @Override
    public Unit invoke(BackEvent backEvent) {
        invoke2(backEvent);
        return Unit.INSTANCE;
    }

    public final void invoke2(BackEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BackDispatcher) this.receiver).startPredictiveBack(p0);
    }
}
