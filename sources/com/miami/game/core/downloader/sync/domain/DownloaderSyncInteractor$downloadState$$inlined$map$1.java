package com.miami.game.core.downloader.sync.domain;

import com.miami.game.core.downloader.sync.domain.model.BytesAndSpeedState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DownloaderSyncInteractor$downloadState$$inlined$map$1 implements Flow<BytesAndSpeedState> {
    final Flow $this_unsafeTransform$inlined;
    final DownloaderSyncInteractor this$0;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1", f = "DownloaderSyncInteractor.kt", i = {0, 0, 0}, l = {112}, m = "collect", n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, nl = {115}, s = {"L$0", "L$1", "L$2"}, v = 2)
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
            return DownloaderSyncInteractor$downloadState$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements FlowCollector {
        final FlowCollector $this_unsafeFlow;
        final DownloaderSyncInteractor this$0;

        @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
        @DebugMetadata(c = "com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2", f = "DownloaderSyncInteractor.kt", i = {0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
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

        public AnonymousClass2(FlowCollector flowCollector, DownloaderSyncInteractor downloaderSyncInteractor) {
            this.$this_unsafeFlow = flowCollector;
            this.this$0 = downloaderSyncInteractor;
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                boolean r0 = r12 instanceof com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L14
                r0 = r12
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2$1 r0 = (com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r12 = r0.label
                int r12 = r12 - r2
                r0.label = r12
                goto L19
            L14:
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2$1 r0 = new com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2$1
                r0.<init>(r12)
            L19:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r10 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r0.L$2
                java.lang.Object r10 = r0.L$1
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2$1 r10 = (com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass2.AnonymousClass1) r10
                java.lang.Object r10 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r12)
                goto L94
            L36:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3e:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r12 = r10.$this_unsafeFlow
                r2 = r0
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                r2 = r11
                java.lang.Number r2 = (java.lang.Number) r2
                long r4 = r2.longValue()
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor r2 = r10.this$0
                long r6 = java.lang.System.currentTimeMillis()
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor.access$set_currentTime$p(r2, r6)
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor r2 = r10.this$0
                long r6 = com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor.access$get_currentTime$p(r2)
                com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor r10 = r10.this$0
                long r8 = com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor.access$get_lastTime$p(r10)
                long r6 = r6 - r8
                r8 = 0
                int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r10 <= 0) goto L6e
                long r6 = r4 / r6
                r8 = 1000(0x3e8, double:4.94E-321)
                long r8 = r8 * r6
            L6e:
                com.miami.game.core.downloader.sync.domain.model.BytesAndSpeedState r10 = new com.miami.game.core.downloader.sync.domain.model.BytesAndSpeedState
                r10.<init>(r4, r8)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$2 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$3 = r11
                r0.label = r3
                java.lang.Object r10 = r12.emit(r10, r0)
                if (r10 != r1) goto L94
                return r1
            L94:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector<? super com.miami.game.core.downloader.sync.domain.model.BytesAndSpeedState> r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r6
            com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$1 r0 = (com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$1 r0 = new com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$1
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
            com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$1 r4 = (com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.AnonymousClass1) r4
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
            com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2 r2 = new com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1$2
            com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor r4 = r4.this$0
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
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor$downloadState$$inlined$map$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public DownloaderSyncInteractor$downloadState$$inlined$map$1(Flow flow, DownloaderSyncInteractor downloaderSyncInteractor) {
        this.$this_unsafeTransform$inlined = flow;
        this.this$0 = downloaderSyncInteractor;
    }
}
