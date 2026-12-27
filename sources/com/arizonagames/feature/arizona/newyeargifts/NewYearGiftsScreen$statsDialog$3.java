package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewYearGiftsScreen$statsDialog$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    NewYearGiftsScreen$statsDialog$3(Object obj) {
        super(1, obj, NewYearGiftsScreen.class, "requestDetails", "requestDetails(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((NewYearGiftsScreen) this.receiver).requestDetails(i);
    }
}
