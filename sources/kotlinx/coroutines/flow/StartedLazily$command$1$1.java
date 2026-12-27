package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class StartedLazily$command$1$1<T> implements FlowCollector {
    final Ref.BooleanRef $started;
    final FlowCollector<SharingCommand> $this_unsafeFlow;

    StartedLazily$command$1$1(Ref.BooleanRef booleanRef, FlowCollector<? super SharingCommand> flowCollector) {
        this.$started = booleanRef;
        this.$this_unsafeFlow = flowCollector;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1 r0 = (kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1 r0 = new kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            if (r5 <= 0) goto L55
            kotlin.jvm.internal.Ref$BooleanRef r6 = r4.$started
            boolean r6 = r6.element
            if (r6 != 0) goto L55
            kotlin.jvm.internal.Ref$BooleanRef r6 = r4.$started
            r6.element = r3
            kotlinx.coroutines.flow.FlowCollector<kotlinx.coroutines.flow.SharingCommand> r4 = r4.$this_unsafeFlow
            kotlinx.coroutines.flow.SharingCommand r6 = kotlinx.coroutines.flow.SharingCommand.START
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.emit(r6, r0)
            if (r4 != r1) goto L52
            return r1
        L52:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L55:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedLazily$command$1$1.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override
    public Object emit(Object obj, Continuation continuation) {
        return emit(((Number) obj).intValue(), continuation);
    }
}
