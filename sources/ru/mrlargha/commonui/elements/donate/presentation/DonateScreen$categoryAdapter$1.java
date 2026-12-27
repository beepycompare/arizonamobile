package ru.mrlargha.commonui.elements.donate.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.mrlargha.commonui.elements.donate.presentation.models.DonateCategoryModelUi;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class DonateScreen$categoryAdapter$1 extends FunctionReferenceImpl implements Function1<DonateCategoryModelUi, Unit> {
    DonateScreen$categoryAdapter$1(Object obj) {
        super(1, obj, DonateScreen.class, "onCategoryClick", "onCategoryClick(Lru/mrlargha/commonui/elements/donate/presentation/models/DonateCategoryModelUi;)V", 0);
    }

    @Override
    public Unit invoke(DonateCategoryModelUi donateCategoryModelUi) {
        invoke2(donateCategoryModelUi);
        return Unit.INSTANCE;
    }

    public final void invoke2(DonateCategoryModelUi p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((DonateScreen) this.receiver).onCategoryClick(p0);
    }
}
