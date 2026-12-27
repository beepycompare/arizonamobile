package com.miami.game.feature.download.dialog.ui.error;

import com.miami.game.feature.download.dialog.ui.error.map.ErrorDialogUiAssembler;
import com.miami.game.feature.download.dialog.ui.error.model.ErrorDialogUiState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ErrorDialogComponent$special$$inlined$map$1 implements Flow<ErrorDialogUiState> {
    final Flow $this_unsafeTransform$inlined;
    final ErrorDialogUiAssembler receiver$inlined;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1", f = "ErrorDialogComponent.kt", i = {0, 0, 0}, l = {112}, m = "collect", n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, nl = {115}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ErrorDialogComponent$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements FlowCollector {
        final FlowCollector $this_unsafeFlow;
        final ErrorDialogUiAssembler receiver$inlined;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        @DebugMetadata(c = "com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2", f = "ErrorDialogComponent.kt", i = {0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector, ErrorDialogUiAssembler errorDialogUiAssembler) {
            this.$this_unsafeFlow = flowCollector;
            this.receiver$inlined = errorDialogUiAssembler;
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L14
                r0 = r6
                com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2$1 r0 = (com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r6 = r0.label
                int r6 = r6 - r2
                r0.label = r6
                goto L19
            L14:
                com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2$1 r0 = new com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2$1
                r0.<init>(r6)
            L19:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$2
                java.lang.Object r4 = r0.L$1
                com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2$1 r4 = (com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                java.lang.Object r4 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r6)
                goto L70
            L36:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3e:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r2 = r5
                com.miami.game.feature.download.dialog.ui.common.model.CommonDialogVmState r2 = (com.miami.game.feature.download.dialog.ui.common.model.CommonDialogVmState) r2
                com.miami.game.feature.download.dialog.ui.error.map.ErrorDialogUiAssembler r4 = r4.receiver$inlined
                com.miami.game.feature.download.dialog.ui.error.model.ErrorDialogUiState r4 = r4.assembleUiState(r2)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$2 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r5
                r0.label = r3
                java.lang.Object r4 = r6.emit(r4, r0)
                if (r4 != r1) goto L70
                return r1
            L70:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector<? super com.miami.game.feature.download.dialog.ui.error.model.ErrorDialogUiState> r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$1 r0 = (com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$1 r0 = new com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r4 = r0.L$2
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            java.lang.Object r4 = r0.L$1
            com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$1 r4 = (com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.AnonymousClass1) r4
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L67
        L36:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.Flow r6 = r4.$this_unsafeTransform$inlined
            com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2 r2 = new com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1$2
            com.miami.game.feature.download.dialog.ui.error.map.ErrorDialogUiAssembler r4 = r4.receiver$inlined
            r2.<init>(r5, r4)
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r4
            r0.label = r3
            java.lang.Object r4 = r6.collect(r2, r0)
            if (r4 != r1) goto L67
            return r1
        L67:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.feature.download.dialog.ui.error.ErrorDialogComponent$special$$inlined$map$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ErrorDialogComponent$special$$inlined$map$1(Flow flow, ErrorDialogUiAssembler errorDialogUiAssembler) {
        this.$this_unsafeTransform$inlined = flow;
        this.receiver$inlined = errorDialogUiAssembler;
    }
}
