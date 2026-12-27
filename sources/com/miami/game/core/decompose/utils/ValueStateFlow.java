package com.miami.game.core.decompose.utils;

import androidx.exifinterface.media.ExifInterface;
import com.arkivanov.decompose.value.Value;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096@¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/miami/game/core/decompose/utils/ValueStateFlow;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/flow/StateFlow;", "store", "Lcom/arkivanov/decompose/value/Value;", "<init>", "(Lcom/arkivanov/decompose/value/Value;)V", "value", "getValue", "()Ljava/lang/Object;", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decompose-utils"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class ValueStateFlow<T> implements StateFlow<T> {
    private final Value<T> store;

    public ValueStateFlow(Value<? extends T> store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
    }

    @Override
    public T getValue() {
        return this.store.getValue();
    }

    @Override
    public List<T> getReplayCache() {
        return CollectionsKt.listOf(this.store.getValue());
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector<? super T> r6, kotlin.coroutines.Continuation<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.miami.game.core.decompose.utils.ValueStateFlow$collect$1
            if (r0 == 0) goto L14
            r0 = r7
            com.miami.game.core.decompose.utils.ValueStateFlow$collect$1 r0 = (com.miami.game.core.decompose.utils.ValueStateFlow$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.miami.game.core.decompose.utils.ValueStateFlow$collect$1 r0 = new com.miami.game.core.decompose.utils.ValueStateFlow$collect$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            java.lang.Object r5 = r0.L$3
            com.arkivanov.decompose.Cancellation r5 = (com.arkivanov.decompose.Cancellation) r5
            java.lang.Object r6 = r0.L$2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r6 = (kotlinx.coroutines.flow.MutableStateFlow) r6
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L7d
            goto L77
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            com.arkivanov.decompose.value.Value<T> r7 = r5.store
            java.lang.Object r7 = r7.getValue()
            kotlinx.coroutines.flow.MutableStateFlow r7 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(r7)
            com.miami.game.core.decompose.utils.ValueStateFlow$$ExternalSyntheticLambda0 r2 = new com.miami.game.core.decompose.utils.ValueStateFlow$$ExternalSyntheticLambda0
            r2.<init>()
            com.arkivanov.decompose.value.Value<T> r5 = r5.store
            com.arkivanov.decompose.Cancellation r5 = r5.subscribe(r2)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L7d
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L7d
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> L7d
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L7d
            r0.L$3 = r5     // Catch: java.lang.Throwable -> L7d
            r0.label = r3     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r6 = r7.collect(r6, r0)     // Catch: java.lang.Throwable -> L7d
            if (r6 != r1) goto L77
            return r1
        L77:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L7d
            r6.<init>()     // Catch: java.lang.Throwable -> L7d
            throw r6     // Catch: java.lang.Throwable -> L7d
        L7d:
            r6 = move-exception
            r5.cancel()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.decompose.utils.ValueStateFlow.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit collect$lambda$0(MutableStateFlow mutableStateFlow, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableStateFlow.setValue(it);
        return Unit.INSTANCE;
    }
}
