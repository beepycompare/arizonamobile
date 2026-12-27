package com.arizona.launcher;

import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1", f = "ArchiveUpdateServiceFlow.kt", i = {1}, l = {284, 298}, m = "invokeSuspend", n = {"result"}, nl = {297, 299}, s = {"L$0"}, v = 2)
final class ArchiveUpdateServiceFlow$startArchiveUpdate$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $operationToken;
    final ArchiveUpdatePlan $plan;
    final Map<String, Long> $plannedArchiveDownloadBytesByPackage;
    final String $server;
    Object L$0;
    int label;
    final ArchiveUpdateServiceFlow this$0;

    ArchiveUpdateServiceFlow$startArchiveUpdate$job$1(ArchiveUpdateServiceFlow archiveUpdateServiceFlow, long j, ArchiveUpdatePlan archiveUpdatePlan, String str, Map<String, Long> map, Continuation<? super ArchiveUpdateServiceFlow$startArchiveUpdate$job$1> continuation) {
        super(2, continuation);
        this.this$0 = archiveUpdateServiceFlow;
        this.$operationToken = j;
        this.$plan = archiveUpdatePlan;
        this.$server = str;
        this.$plannedArchiveDownloadBytesByPackage = map;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArchiveUpdateServiceFlow$startArchiveUpdate$job$1(this.this$0, this.$operationToken, this.$plan, this.$server, this.$plannedArchiveDownloadBytesByPackage, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ArchiveUpdateServiceFlow$startArchiveUpdate$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r12 = r12.L$0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r12 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L74
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1e:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4b
        L22:
            kotlin.ResultKt.throwOnFailure(r13)
            com.arizona.launcher.ArchiveUpdateServiceFlow r13 = r12.this$0
            kotlinx.coroutines.CoroutineDispatcher r13 = com.arizona.launcher.ArchiveUpdateServiceFlow.access$getExecutionDispatcher$p(r13)
            kotlin.coroutines.CoroutineContext r13 = (kotlin.coroutines.CoroutineContext) r13
            com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1 r4 = new com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1
            com.arizona.launcher.ArchiveUpdateServiceFlow r5 = r12.this$0
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r6 = r12.$plan
            java.lang.String r7 = r12.$server
            long r8 = r12.$operationToken
            java.util.Map<java.lang.String, java.lang.Long> r10 = r12.$plannedArchiveDownloadBytesByPackage
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r10, r11)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r1 = r12
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r12.label = r3
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r4, r1)
            if (r13 != r0) goto L4b
            goto L66
        L4b:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r13 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r13
            boolean r1 = r13 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Success
            if (r1 == 0) goto L67
            com.arizona.launcher.ArchiveUpdateServiceFlow r1 = r12.this$0
            long r3 = r12.$operationToken
            r5 = r12
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r12.L$0 = r13
            r12.label = r2
            java.lang.Object r12 = com.arizona.launcher.ArchiveUpdateServiceFlow.access$completeSuccessfully(r1, r3, r5)
            if (r12 != r0) goto L74
        L66:
            return r0
        L67:
            boolean r0 = r13 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure
            if (r0 == 0) goto L77
            com.arizona.launcher.ArchiveUpdateServiceFlow r0 = r12.this$0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure r13 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure) r13
            long r1 = r12.$operationToken
            com.arizona.launcher.ArchiveUpdateServiceFlow.access$completeWithFailure(r0, r13, r1)
        L74:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L77:
            kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
