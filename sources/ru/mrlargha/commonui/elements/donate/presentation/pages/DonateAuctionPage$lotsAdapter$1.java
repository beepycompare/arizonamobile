package ru.mrlargha.commonui.elements.donate.presentation.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class DonateAuctionPage$lotsAdapter$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    DonateAuctionPage$lotsAdapter$1(Object obj) {
        super(1, obj, DonateAuctionPage.class, "requestInfo", "requestInfo(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((DonateAuctionPage) this.receiver).requestInfo(i);
    }
}
