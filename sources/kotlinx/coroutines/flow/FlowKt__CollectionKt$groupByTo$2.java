package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class FlowKt__CollectionKt$groupByTo$2<T> implements FlowCollector {
    final Map $destination;
    final Function2<T, Continuation<? super K>, Object> $keySelector;

    public FlowKt__CollectionKt$groupByTo$2(Function2 function2, Map map) {
        this.$keySelector = function2;
        this.$destination = map;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2$emit$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2$emit$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super K>, java.lang.Object> r6 = r4.$keySelector
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.util.Map r4 = r4.$destination
            java.lang.Object r0 = r4.get(r6)
            if (r0 != 0) goto L56
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r4.put(r6, r0)
        L56:
            java.util.List r0 = (java.util.List) r0
            r0.add(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object emit$$forInline(T t, Continuation<? super Unit> continuation) {
        new FlowKt__CollectionKt$groupByTo$2$emit$1(this, continuation);
        Object invoke = this.$keySelector.invoke(t, continuation);
        Map map = this.$destination;
        Object obj = map.get(invoke);
        if (obj == null) {
            obj = (List) new ArrayList();
            map.put(invoke, obj);
        }
        ((List) obj).add(t);
        return Unit.INSTANCE;
    }
}
