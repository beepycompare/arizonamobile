package com.arkivanov.decompose.backhandler;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
class ChildBackHandlerKt$child$3 extends FunctionReferenceImpl implements Function0<Unit> {
    ChildBackHandlerKt$child$3(Object obj) {
        super(0, obj, ChildBackHandler.class, "stop", "stop()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((ChildBackHandler) this.receiver).stop();
    }
}
