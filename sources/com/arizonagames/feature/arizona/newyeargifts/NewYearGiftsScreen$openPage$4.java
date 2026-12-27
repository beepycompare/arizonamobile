package com.arizonagames.feature.arizona.newyeargifts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewYearGiftsScreen$openPage$4 extends FunctionReferenceImpl implements Function1<NewYearGiftPrize, Unit> {
    NewYearGiftsScreen$openPage$4(Object obj) {
        super(1, obj, NewYearGiftsScreen.class, "requestPrizeDescription", "requestPrizeDescription(Lcom/arizonagames/feature/arizona/newyeargifts/NewYearGiftPrize;)V", 0);
    }

    @Override
    public Unit invoke(NewYearGiftPrize newYearGiftPrize) {
        invoke2(newYearGiftPrize);
        return Unit.INSTANCE;
    }

    public final void invoke2(NewYearGiftPrize p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NewYearGiftsScreen) this.receiver).requestPrizeDescription(p0);
    }
}
