package ru.mrlargha.feature.arizona.cases.pages;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class CasesMainPage$sameCasesAdapter$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    CasesMainPage$sameCasesAdapter$1(Object obj) {
        super(1, obj, CasesMainPage.class, "onSameCaseClick", "onSameCaseClick(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((CasesMainPage) this.receiver).onSameCaseClick(i);
    }
}
