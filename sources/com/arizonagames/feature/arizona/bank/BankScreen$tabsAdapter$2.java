package com.arizonagames.feature.arizona.bank;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class BankScreen$tabsAdapter$2 extends FunctionReferenceImpl implements Function1<BankPage, Unit> {
    BankScreen$tabsAdapter$2(Object obj) {
        super(1, obj, BankScreen.class, "onPageTabClick", "onPageTabClick(Lcom/arizonagames/feature/arizona/bank/BankPage;)V", 0);
    }

    @Override
    public Unit invoke(BankPage bankPage) {
        invoke2(bankPage);
        return Unit.INSTANCE;
    }

    public final void invoke2(BankPage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BankScreen) this.receiver).onPageTabClick(p0);
    }
}
