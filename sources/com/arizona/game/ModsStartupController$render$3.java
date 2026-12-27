package com.arizona.game;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class ModsStartupController$render$3 extends FunctionReferenceImpl implements Function0<Unit> {
    ModsStartupController$render$3(Object obj) {
        super(0, obj, ModsStartup.class, "withoutMods", "withoutMods()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((ModsStartup) this.receiver).withoutMods();
    }
}
