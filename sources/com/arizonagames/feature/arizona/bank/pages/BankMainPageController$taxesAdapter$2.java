package com.arizonagames.feature.arizona.bank.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class BankMainPageController$taxesAdapter$2 extends FunctionReferenceImpl implements Function0<Unit> {
    BankMainPageController$taxesAdapter$2(Object obj) {
        super(0, obj, BankMainPageController.class, "onPayAllTaxesSelected", "onPayAllTaxesSelected()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((BankMainPageController) this.receiver).onPayAllTaxesSelected();
    }
}
