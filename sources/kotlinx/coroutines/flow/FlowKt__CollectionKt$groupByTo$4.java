package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 176)
public final class FlowKt__CollectionKt$groupByTo$4<T> implements FlowCollector {
    final Map $destination;
    final Function2<T, Continuation<? super K>, Object> $keySelector;
    final Function2<T, Continuation<? super V>, Object> $valueTransform;

    public FlowKt__CollectionKt$groupByTo$4(Function2 function2, Map map, Function2 function22) {
        this.$keySelector = function2;
        this.$destination = map;
        this.$valueTransform = function22;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4$emit$1
            if (r0 == 0) goto L14
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4$emit$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r5 = r0.L$3
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$2
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = r0.L$1
            java.lang.Object r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8c
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            java.lang.Object r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L47:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super K>, java.lang.Object> r7 = r5.$keySelector
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L57
            goto L8a
        L57:
            java.util.Map r2 = r5.$destination
            java.lang.Object r4 = r2.get(r7)
            if (r4 != 0) goto L69
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.List r4 = (java.util.List) r4
            r2.put(r7, r4)
        L69:
            r2 = r4
            java.util.List r2 = (java.util.List) r2
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super V>, java.lang.Object> r5 = r5.$valueTransform
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r7
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r7 = r5.invoke(r6, r0)
            if (r7 != r1) goto L8b
        L8a:
            return r1
        L8b:
            r5 = r2
        L8c:
            r5.add(r7)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__CollectionKt$groupByTo$4.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object emit$$forInline(T t, Continuation<? super Unit> continuation) {
        new FlowKt__CollectionKt$groupByTo$4$emit$1(this, continuation);
        Object invoke = this.$keySelector.invoke(t, continuation);
        Map map = this.$destination;
        Object obj = map.get(invoke);
        if (obj == null) {
            obj = (List) new ArrayList();
            map.put(invoke, obj);
        }
        ((List) obj).add(this.$valueTransform.invoke(t, continuation));
        return Unit.INSTANCE;
    }
}
