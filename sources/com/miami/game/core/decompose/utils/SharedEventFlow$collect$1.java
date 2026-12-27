package com.miami.game.core.decompose.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.decompose.utils.SharedEventFlow", f = "SharedEventFlow.kt", i = {0}, l = {22}, m = "collect", n = {"collector"}, nl = {-1}, s = {"L$0"}, v = 2)
final class SharedEventFlow$collect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SharedEventFlow<T> this$0;

    SharedEventFlow$collect$1(SharedEventFlow<T> sharedEventFlow, Continuation<? super SharedEventFlow$collect$1> continuation) {
        super(continuation);
        this.this$0 = sharedEventFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
