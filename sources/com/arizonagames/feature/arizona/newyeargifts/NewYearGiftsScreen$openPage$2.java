package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewYearGiftsScreen$openPage$2 extends FunctionReferenceImpl implements Function0<Unit> {
    NewYearGiftsScreen$openPage$2(Object obj) {
        super(0, obj, NewYearGiftsScreen.class, "startOpenAll", "startOpenAll()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((NewYearGiftsScreen) this.receiver).startOpenAll();
    }
}
