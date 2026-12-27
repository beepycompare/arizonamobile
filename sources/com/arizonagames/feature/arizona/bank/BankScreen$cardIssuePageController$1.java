package com.arizonagames.feature.arizona.bank;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class BankScreen$cardIssuePageController$1 extends FunctionReferenceImpl implements Function0<Unit> {
    BankScreen$cardIssuePageController$1(Object obj) {
        super(0, obj, BankScreen.class, "openCardIssueForm", "openCardIssueForm()V", 0);
    }

    @Override
    public Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    public final void invoke2() {
        ((BankScreen) this.receiver).openCardIssueForm();
    }
}
