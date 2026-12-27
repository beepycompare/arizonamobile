package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
public final class Tn extends AdaptedFunctionReference implements Function1 {
    public Tn(Object obj) {
        super(1, obj, Un.class, "insertRecords", "insertRecords(Ljava/util/List;)J", 8);
    }

    @Override
    public final Object invoke(Object obj) {
        ((Un) this.receiver).a((List) obj);
        return Unit.INSTANCE;
    }
}
