package com.miami.game.core.decompose.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.decompose.utils.SharedEventFlow", f = "SharedEventFlow.kt", i = {0, 1}, l = {17, 18}, m = "emit", n = {"value", "value"}, nl = {18, 19}, s = {"L$0", "L$0"}, v = 2)
final class SharedEventFlow$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final SharedEventFlow<T> this$0;

    SharedEventFlow$emit$1(SharedEventFlow<T> sharedEventFlow, Continuation<? super SharedEventFlow$emit$1> continuation) {
        super(continuation);
        this.this$0 = sharedEventFlow;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
