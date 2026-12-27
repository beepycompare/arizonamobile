package com.miami.game.core.decompose.utils;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.decompose.utils.SharedEventFlow$emit$2", f = "SharedEventFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SharedEventFlow$emit$2 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
    int I$0;
    int label;

    SharedEventFlow$emit$2(Continuation<? super SharedEventFlow$emit$2> continuation) {
        super(2, continuation);
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SharedEventFlow$emit$2 sharedEventFlow$emit$2 = new SharedEventFlow$emit$2(continuation);
        sharedEventFlow$emit$2.I$0 = ((Number) obj).intValue();
        return sharedEventFlow$emit$2;
    }

    public final Object invoke(int i, Continuation<? super Boolean> continuation) {
        return ((SharedEventFlow$emit$2) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    public Object invoke(Integer num, Continuation<? super Boolean> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(i > 0);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
