package kotlinx.coroutines.flow;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class FlowKt__CollectionKt$associateTo$2<T> implements FlowCollector {
    final Map $destination;
    final Function2<T, Continuation<? super Pair<? extends K, ? extends V>>, Object> $transform;

    public FlowKt__CollectionKt$associateTo$2(Map map, Function2 function2) {
        this.$destination = map;
        this.$transform = function2;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2$emit$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2$emit$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$1
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Map r7 = r5.$destination
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends K, ? extends V>>, java.lang.Object> r5 = r5.$transform
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r2
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r5 = r5.invoke(r6, r0)
            if (r5 != r1) goto L50
            return r1
        L50:
            r4 = r7
            r7 = r5
            r5 = r4
        L53:
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r6 = r7.getFirst()
            java.lang.Object r7 = r7.getSecond()
            r5.put(r6, r7)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CollectionKt$associateTo$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object emit$$forInline(T t, Continuation<? super Unit> continuation) {
        new FlowKt__CollectionKt$associateTo$2$emit$1(this, continuation);
        Map map = this.$destination;
        Pair pair = (Pair) this.$transform.invoke(t, continuation);
        map.put(pair.getFirst(), pair.getSecond());
        return Unit.INSTANCE;
    }
}
