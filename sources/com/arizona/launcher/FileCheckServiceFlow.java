package com.arizona.launcher;

import com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012,\b\u0002\u0010\n\u001a&\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0010\u001a\u00020\u000bJ$\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0082@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR2\u0010\n\u001a&\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/arizona/launcher/FileCheckServiceFlow;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "host", "Lcom/arizona/launcher/FileCheckServiceHost;", "audit", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePayloadAuditResult;", "launchOverride", "", "Lkotlinx/coroutines/Job;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/arizona/launcher/FileCheckServiceHost;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "requestFullCheck", "performFullCheck", "operationToken", "", "releaseOperation", "Lkotlin/Function0;", "", "(JLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FileCheckServiceFlow {
    public static final int $stable = 0;
    private final Function1<Continuation<? super ArchivePayloadAuditResult>, Object> audit;
    private final FileCheckServiceHost host;
    private final Function1<Function1<? super Continuation<? super Unit>, ? extends Object>, Job> launchOverride;
    private final CoroutineScope scope;

    public FileCheckServiceFlow(CoroutineScope scope, FileCheckServiceHost host, Function1<? super Continuation<? super ArchivePayloadAuditResult>, ? extends Object> audit, Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? extends Job> function1) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(audit, "audit");
        this.scope = scope;
        this.host = host;
        this.audit = audit;
        this.launchOverride = function1;
    }

    public FileCheckServiceFlow(CoroutineScope coroutineScope, FileCheckServiceHost fileCheckServiceHost, Function1 function1, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, fileCheckServiceHost, function1, (i & 8) != 0 ? null : function12);
    }

    public final void requestFullCheck() {
        final Function0 function0;
        Job launch$default;
        Long beginFileCheckOperation = this.host.beginFileCheckOperation();
        if (beginFileCheckOperation == null) {
            return;
        }
        final long longValue = beginFileCheckOperation.longValue();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        Function0 function02 = new Function0() {
            @Override
            public final Object invoke() {
                return Boolean.valueOf(FileCheckServiceFlow.requestFullCheck$lambda$0(atomicBoolean, atomicBoolean2, this, longValue));
            }
        };
        try {
            FileCheckServiceFlow$requestFullCheck$task$1 fileCheckServiceFlow$requestFullCheck$task$1 = new FileCheckServiceFlow$requestFullCheck$task$1(this, longValue, function02, null);
            function0 = function02;
            try {
                FileCheckServiceFlow$requestFullCheck$task$1 fileCheckServiceFlow$requestFullCheck$task$12 = fileCheckServiceFlow$requestFullCheck$task$1;
                Function1<Function1<? super Continuation<? super Unit>, ? extends Object>, Job> function1 = this.launchOverride;
                if (function1 == null || (launch$default = function1.invoke(fileCheckServiceFlow$requestFullCheck$task$12)) == null) {
                    launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FileCheckServiceFlow$requestFullCheck$job$1(fileCheckServiceFlow$requestFullCheck$task$12, null), 3, null);
                }
                launch$default.invokeOnCompletion(new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return FileCheckServiceFlow.requestFullCheck$lambda$1(Function0.this, (Throwable) obj);
                    }
                });
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                function0.invoke();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            function0 = function02;
        }
    }

    static final boolean requestFullCheck$lambda$0(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, FileCheckServiceFlow fileCheckServiceFlow, long j) {
        if (atomicBoolean.compareAndSet(false, true)) {
            atomicBoolean2.set(fileCheckServiceFlow.host.finishFileCheckOperation(j));
        }
        return atomicBoolean2.get();
    }

    static final Unit requestFullCheck$lambda$1(Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performFullCheck(long r5, kotlin.jvm.functions.Function0<java.lang.Boolean> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.arizona.launcher.FileCheckServiceFlow$performFullCheck$1
            if (r0 == 0) goto L14
            r0 = r8
            com.arizona.launcher.FileCheckServiceFlow$performFullCheck$1 r0 = (com.arizona.launcher.FileCheckServiceFlow$performFullCheck$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.arizona.launcher.FileCheckServiceFlow$performFullCheck$1 r0 = new com.arizona.launcher.FileCheckServiceFlow$performFullCheck$1
            r0.<init>(r4, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r5 = r0.J$0
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            goto L55
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.arizona.launcher.FileCheckServiceHost r8 = r4.host
            boolean r8 = r8.isCurrentFileCheckOperation(r5)
            if (r8 != 0) goto L46
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L46:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult>, java.lang.Object> r8 = r4.audit     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            r0.L$0 = r7     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            r0.J$0 = r5     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            r0.label = r3     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            if (r8 != r1) goto L55
            return r1
        L55:
            com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult r8 = (com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult) r8     // Catch: java.lang.Exception -> L58 java.util.concurrent.CancellationException -> Lc3
            goto L68
        L58:
            r8 = move-exception
            com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult$Unavailable r1 = new com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult$Unavailable
            com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditUnavailableReason r2 = com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditUnavailableReason.STATE_NOT_LOADED
            r1.<init>(r2)
            com.arizona.launcher.FileCheckServiceHost r2 = r4.host
            r2.onFileCheckAuditFailure(r8, r1)
            r8 = r1
            com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult r8 = (com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult) r8
        L68:
            kotlin.coroutines.CoroutineContext r1 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r1)
            boolean r1 = r8 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult.Valid
            boolean r2 = r8 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult.RepairScheduled
            if (r2 == 0) goto L7c
            com.arizona.launcher.FileCheckServiceHost r2 = r4.host
            com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult$RepairScheduled r8 = (com.arizona.launcher.updater.archive.orchestrator.ArchivePayloadAuditResult.RepairScheduled) r8
            r2.onFileCheckRepairScheduled(r8)
        L7c:
            com.arizona.launcher.FileCheckServiceHost r8 = r4.host
            boolean r8 = r8.isCurrentFileCheckOperation(r5)
            if (r8 != 0) goto L87
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L87:
            if (r1 != 0) goto L93
            com.arizona.launcher.FileCheckServiceHost r8 = r4.host
            r8.markFileCheckRecoveryRequired()
            com.arizona.launcher.FileCheckServiceHost r8 = r4.host
            r8.markGameUpdateRequiredAfterFileCheck()
        L93:
            kotlin.coroutines.CoroutineContext r8 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r8)
            com.arizona.launcher.FileCheckServiceHost r8 = r4.host
            boolean r5 = r8.isCurrentFileCheckOperation(r5)
            if (r5 != 0) goto La5
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        La5:
            java.lang.Object r5 = r7.invoke()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lb4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        Lb4:
            kotlin.coroutines.CoroutineContext r5 = r0.getContext()
            kotlinx.coroutines.JobKt.ensureActive(r5)
            com.arizona.launcher.FileCheckServiceHost r4 = r4.host
            r4.completeFullFileCheck(r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        Lc3:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.FileCheckServiceFlow.performFullCheck(long, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
