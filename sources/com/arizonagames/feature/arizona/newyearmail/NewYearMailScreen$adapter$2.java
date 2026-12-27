package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewYearMailScreen$adapter$2 extends FunctionReferenceImpl implements Function1<MailCard, Unit> {
    NewYearMailScreen$adapter$2(Object obj) {
        super(1, obj, NewYearMailScreen.class, "select", "select(Lcom/arizonagames/feature/arizona/newyearmail/MailCard;)V", 0);
    }

    @Override
    public Unit invoke(MailCard mailCard) {
        invoke2(mailCard);
        return Unit.INSTANCE;
    }

    public final void invoke2(MailCard p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NewYearMailScreen) this.receiver).select(p0);
    }
}
