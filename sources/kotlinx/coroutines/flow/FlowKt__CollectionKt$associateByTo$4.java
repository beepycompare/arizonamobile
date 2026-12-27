package kotlinx.coroutines.flow;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class FlowKt__CollectionKt$associateByTo$4<T> implements FlowCollector {
    final Map $destination;
    final Function2<T, Continuation<? super K>, Object> $keySelector;
    final Function2<T, Continuation<? super V>, Object> $valueTransform;

    public FlowKt__CollectionKt$associateByTo$4(Map map, Function2 function2, Function2 function22) {
        this.$destination = map;
        this.$keySelector = function2;
        this.$valueTransform = function22;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4$emit$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4$emit$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r6 = r0.L$2
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r0 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Map r8 = r6.$destination
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super K>, java.lang.Object> r2 = r6.$keySelector
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r2.invoke(r7, r0)
            if (r2 != r1) goto L5b
            goto L73
        L5b:
            r5 = r2
            r2 = r7
            r7 = r8
            r8 = r5
        L5f:
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super V>, java.lang.Object> r6 = r6.$valueTransform
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r4
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r2, r0)
            if (r6 != r1) goto L74
        L73:
            return r1
        L74:
            r5 = r8
            r8 = r6
            r6 = r5
        L77:
            r7.put(r6, r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CollectionKt$associateByTo$4.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object emit$$forInline(T t, Continuation<? super Unit> continuation) {
        new FlowKt__CollectionKt$associateByTo$4$emit$1(this, continuation);
        this.$destination.put(this.$keySelector.invoke(t, continuation), this.$valueTransform.invoke(t, continuation));
        return Unit.INSTANCE;
    }
}
