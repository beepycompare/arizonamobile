package com.arizonagames.feature.minigames.media;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class MediaScreen$board$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    MediaScreen$board$1(Object obj) {
        super(1, obj, MediaScreen.class, "onCardClick", "onCardClick(I)V", 0);
    }

    @Override
    public Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((MediaScreen) this.receiver).onCardClick(i);
    }
}
