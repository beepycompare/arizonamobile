package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MainEntrench$onCreate$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    MainEntrench$onCreate$2$1(Object obj) {
        super(0, obj, MainEntrench.class, "connectToTestServer", "connectToTestServer()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((MainEntrench) this.receiver).connectToTestServer();
    }
}
