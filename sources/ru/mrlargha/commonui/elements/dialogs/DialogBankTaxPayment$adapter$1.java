package ru.mrlargha.commonui.elements.dialogs;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class DialogBankTaxPayment$adapter$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    DialogBankTaxPayment$adapter$1(Object obj) {
        super(1, obj, DialogBankTaxPayment.class, "toggleTax", "toggleTax(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((DialogBankTaxPayment) this.receiver).toggleTax(i);
    }
}
