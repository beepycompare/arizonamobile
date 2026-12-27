package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
final class NewYearMailScreen$adapter$1 extends FunctionReferenceImpl implements Function0<Long> {
    NewYearMailScreen$adapter$1(Object obj) {
        super(0, obj, NewYearMailScreen.class, "now", "now()J", 0);
    }

    @Override
    public final Long invoke() {
        long now;
        now = ((NewYearMailScreen) this.receiver).now();
        return Long.valueOf(now);
    }
}
