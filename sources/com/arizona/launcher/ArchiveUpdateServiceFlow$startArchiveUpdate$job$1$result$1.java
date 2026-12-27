package com.arizona.launcher;

import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult;
import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1", f = "ArchiveUpdateServiceFlow.kt", i = {}, l = {286, 288}, m = "invokeSuspend", n = {}, nl = {288, 294}, s = {}, v = 2)
final class ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArchiveUpdaterResult>, Object> {
    final long $operationToken;
    final ArchiveUpdatePlan $plan;
    final Map<String, Long> $plannedArchiveDownloadBytesByPackage;
    final String $server;
    int label;
    final ArchiveUpdateServiceFlow this$0;

    ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1(ArchiveUpdateServiceFlow archiveUpdateServiceFlow, ArchiveUpdatePlan archiveUpdatePlan, String str, long j, Map<String, Long> map, Continuation<? super ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = archiveUpdateServiceFlow;
        this.$plan = archiveUpdatePlan;
        this.$server = str;
        this.$operationToken = j;
        this.$plannedArchiveDownloadBytesByPackage = map;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1(this.this$0, this.$plan, this.$server, this.$operationToken, this.$plannedArchiveDownloadBytesByPackage, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArchiveUpdaterResult> continuation) {
        return ((ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r12)
            goto L59
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L42
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            com.arizona.launcher.ArchiveUpdateServiceFlow r12 = r11.this$0
            kotlin.jvm.functions.Function4 r12 = com.arizona.launcher.ArchiveUpdateServiceFlow.access$getExecuteOverride$p(r12)
            com.arizona.launcher.ArchiveUpdateServiceFlow r4 = r11.this$0
            if (r12 == 0) goto L45
            kotlin.jvm.functions.Function4 r12 = com.arizona.launcher.ArchiveUpdateServiceFlow.access$getExecuteOverride$p(r4)
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r1 = r11.$plan
            java.lang.String r2 = r11.$server
            long r4 = r11.$operationToken
            java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            r11.label = r3
            java.lang.Object r12 = r12.invoke(r1, r2, r4, r11)
            if (r12 != r0) goto L42
            goto L58
        L42:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r12 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r12
            return r12
        L45:
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r5 = r11.$plan
            java.lang.String r6 = r11.$server
            long r7 = r11.$operationToken
            java.util.Map<java.lang.String, java.lang.Long> r9 = r11.$plannedArchiveDownloadBytesByPackage
            r10 = r11
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r11.label = r2
            java.lang.Object r12 = com.arizona.launcher.ArchiveUpdateServiceFlow.access$executeArchiveUpdate(r4, r5, r6, r7, r9, r10)
            if (r12 != r0) goto L59
        L58:
            return r0
        L59:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r12 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.ArchiveUpdateServiceFlow$startArchiveUpdate$job$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
