package com.miami.game.core.decompose.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.decompose.utils.ValueStateFlow", f = "ValueStateFlow.kt", i = {0, 0, 0, 0}, l = {21}, m = "collect", n = {"collector", "flow", "observer", "cancellation"}, nl = {23}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
final class ValueStateFlow$collect$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final ValueStateFlow<T> this$0;

    ValueStateFlow$collect$1(ValueStateFlow<T> valueStateFlow, Continuation<? super ValueStateFlow$collect$1> continuation) {
        super(continuation);
        this.this$0 = valueStateFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
