package ru.mrlargha.commonui.elements.donate.presentation.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class DonateMainPage$mainItemsAdapter$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    DonateMainPage$mainItemsAdapter$2(Object obj) {
        super(1, obj, DonateMainPage.class, "onClick", "onClick(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((DonateMainPage) this.receiver).onClick(i);
    }
}
