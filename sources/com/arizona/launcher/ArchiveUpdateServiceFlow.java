package com.arizona.launcher;

import com.arizona.launcher.ArchiveForegroundPromotion;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveStartupGuard;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveStorageRequirementsSnapshot;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveStorageSpaceCheckResult;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionSnapshot;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveWorkDispatchPolicy;
import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u008a\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012_\b\u0002\u0010\b\u001aY\b\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ \u0010 \u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J:\u0010#\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100%H\u0082@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Rg\u0010\b\u001aY\b\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, d2 = {"Lcom/arizona/launcher/ArchiveUpdateServiceFlow;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sessionState", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionState;", "host", "Lcom/arizona/launcher/ArchiveUpdateServiceHost;", "executeOverride", "Lkotlin/Function4;", "Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;", "Lkotlin/ParameterName;", "name", "plan", "", "server", "", "operationToken", "Lkotlin/coroutines/Continuation;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;", "executionDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionState;Lcom/arizona/launcher/ArchiveUpdateServiceHost;Lkotlin/jvm/functions/Function4;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lkotlin/jvm/functions/Function4;", "archiveUpdateJob", "Lkotlinx/coroutines/Job;", "isDownloadActive", "", "cancel", "", "requestDownload", "startArchiveUpdate", "snapshot", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionSnapshot;", "executeArchiveUpdate", "plannedArchiveDownloadBytesByPackage", "", "(Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;Ljava/lang/String;JLjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeSuccessfully", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeWithFailure", "result", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveUpdateServiceFlow {
    public static final int $stable = 8;
    private volatile Job archiveUpdateJob;
    private final Function4<ArchiveUpdatePlan, String, Long, Continuation<? super ArchiveUpdaterResult>, Object> executeOverride;
    private final CoroutineDispatcher executionDispatcher;
    private final ArchiveUpdateServiceHost host;
    private final CoroutineScope scope;
    private final ArchiveUpdateSessionState sessionState;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ArchiveStartupGuard.values().length];
            try {
                iArr[ArchiveStartupGuard.CORRUPT_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArchiveStartupGuard.RECOVERY_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ArchiveStartupGuard.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ArchiveStorageSpaceCheckResult.values().length];
            try {
                iArr2[ArchiveStorageSpaceCheckResult.ENOUGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ArchiveStorageSpaceCheckResult.INSUFFICIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ArchiveStorageSpaceCheckResult.UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ArchiveUpdateServiceFlow(CoroutineScope scope, ArchiveUpdateSessionState sessionState, ArchiveUpdateServiceHost host, Function4<? super ArchiveUpdatePlan, ? super String, ? super Long, ? super Continuation<? super ArchiveUpdaterResult>, ? extends Object> function4, CoroutineDispatcher executionDispatcher) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(executionDispatcher, "executionDispatcher");
        this.scope = scope;
        this.sessionState = sessionState;
        this.host = host;
        this.executeOverride = function4;
        this.executionDispatcher = executionDispatcher;
    }

    public ArchiveUpdateServiceFlow(CoroutineScope coroutineScope, ArchiveUpdateSessionState archiveUpdateSessionState, ArchiveUpdateServiceHost archiveUpdateServiceHost, Function4 function4, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, archiveUpdateSessionState, archiveUpdateServiceHost, (i & 8) != 0 ? null : function4, (i & 16) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    public final boolean isDownloadActive() {
        Job job = this.archiveUpdateJob;
        return job != null && job.isActive();
    }

    public final void cancel() {
        Job job = this.archiveUpdateJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.archiveUpdateJob = null;
    }

    public final void requestDownload() {
        if (this.host.isArchiveServiceAlive()) {
            boolean isDownloadActive = isDownloadActive();
            ArchiveUpdateServiceHost archiveUpdateServiceHost = this.host;
            if (isDownloadActive) {
                archiveUpdateServiceHost.onArchiveRequestCoalesced(true, UpdateOperationKind.ARCHIVE_UPDATE);
                return;
            }
            UpdateOperationSnapshot activeUpdateOperation = archiveUpdateServiceHost.activeUpdateOperation();
            if (activeUpdateOperation != null) {
                this.host.onArchiveRequestCoalesced(false, activeUpdateOperation.getKind());
                return;
            }
            ArchiveUpdateSessionSnapshot snapshot = this.sessionState.snapshot();
            int i = WhenMappings.$EnumSwitchMapping$0[snapshot.getStartupGuard().ordinal()];
            if (i == 1) {
                this.host.onArchiveStartupCorrupt();
            } else if (i == 2) {
                this.host.requestArchiveManifestRefresh("Archive recovery requires a fresh manifest; starting combined check", false);
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                if (snapshot.getBootstrapPending() != null) {
                    this.host.requestArchiveManifestRefresh("Clean archive bootstrap requires a complete manifest; starting combined check", false);
                    return;
                }
                boolean hasPendingWork = snapshot.getHasPendingWork();
                ArchiveUpdateServiceHost archiveUpdateServiceHost2 = this.host;
                if (!hasPendingWork) {
                    archiveUpdateServiceHost2.setArchiveBenchmarkMode("none");
                    this.host.onArchiveNoWork();
                    return;
                }
                archiveUpdateServiceHost2.onArchiveDownloadSelected();
                ArchiveUpdatePlan plan = snapshot.getPlan();
                if (plan == null || !ArchiveWorkDispatchPolicy.INSTANCE.hasPendingWork(plan.getType(), snapshot.getRequiresFinalization())) {
                    this.host.setArchiveBenchmarkMode("archive_manifest_refresh");
                    this.sessionState.markRecoveryRequired();
                    this.host.requestArchiveManifestRefresh("Archive-only update has no prepared plan; refreshing manifest", true);
                    return;
                }
                this.host.setArchiveBenchmarkMode("archive");
                Long beginArchiveOperation = this.host.beginArchiveOperation();
                if (beginArchiveOperation != null) {
                    startArchiveUpdate(plan, snapshot, beginArchiveOperation.longValue());
                }
            }
        }
    }

    private final void startArchiveUpdate(ArchiveUpdatePlan archiveUpdatePlan, ArchiveUpdateSessionSnapshot archiveUpdateSessionSnapshot, final long j) {
        final Job job;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Function0 function0 = new Function0() {
            @Override
            public final Object invoke() {
                return ArchiveUpdateServiceFlow.startArchiveUpdate$lambda$0(atomicBoolean, this, j);
            }
        };
        try {
            String server = archiveUpdateSessionSnapshot.getServer();
            if (server == null) {
                server = "";
            }
            if (StringsKt.isBlank(server)) {
                function0.invoke();
                this.host.completeArchiveFailure(new ArchiveServiceFailure("archive server is empty", null, null, null, null, 30, null));
                return;
            }
            boolean isFinalizationOnly = ArchiveWorkDispatchPolicy.INSTANCE.isFinalizationOnly(archiveUpdatePlan.getType(), archiveUpdateSessionSnapshot.getRequiresFinalization());
            ArchiveStorageRequirementsSnapshot storageRequirements = archiveUpdateSessionSnapshot.getStorageRequirements();
            if (!isFinalizationOnly) {
                int i = WhenMappings.$EnumSwitchMapping$1[this.host.checkArchiveStorageSpace(storageRequirements).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        function0.invoke();
                        this.host.completeArchiveFailure(new ArchiveServiceFailure("unable to inspect archive storage for archive install", ArchiveServiceFailureKind.STORAGE_UNAVAILABLE, new DownloadFailureDetails("STORAGE_INSPECTION_FAILED", null, null, 6, null), null, null, 24, null));
                        return;
                    }
                    function0.invoke();
                    this.host.completeArchiveFailure(new ArchiveServiceFailure("not enough free space for archive install; required=" + storageRequirements.getRequiredFreeSpaceBytes() + " plus reserve", ArchiveServiceFailureKind.INSUFFICIENT_STORAGE, null, Long.valueOf(storageRequirements.getRequiredFreeSpaceBytes()), null, 20, null));
                    return;
                }
            }
            ArchiveForegroundPromotion promoteArchiveForeground = this.host.promoteArchiveForeground();
            if (!Intrinsics.areEqual(promoteArchiveForeground, ArchiveForegroundPromotion.Ready.INSTANCE)) {
                if (!(promoteArchiveForeground instanceof ArchiveForegroundPromotion.Rejected)) {
                    throw new NoWhenBranchMatchedException();
                }
                function0.invoke();
                this.host.completeArchiveFailure(new ArchiveServiceFailure("foreground promotion rejected: " + ((ArchiveForegroundPromotion.Rejected) promoteArchiveForeground).getDetail(), ArchiveServiceFailureKind.FOREGROUND_UNAVAILABLE, null, null, null, 28, null));
                return;
            }
            this.host.beginArchiveProgress(storageRequirements.getDownloadBytes(), isFinalizationOnly);
            job = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new ArchiveUpdateServiceFlow$startArchiveUpdate$job$1(this, j, archiveUpdatePlan, server, archiveUpdateSessionSnapshot.getPlannedArchiveDownloadBytesByPackage(), null), 1, null);
            try {
                this.archiveUpdateJob = job;
                job.invokeOnCompletion(new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return ArchiveUpdateServiceFlow.startArchiveUpdate$lambda$1(Function0.this, this, job, (Throwable) obj);
                    }
                });
                job.start();
            } catch (Throwable th) {
                th = th;
                if (job != null) {
                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (this.archiveUpdateJob == job) {
                    this.archiveUpdateJob = null;
                }
                function0.invoke();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            job = null;
        }
    }

    static final Unit startArchiveUpdate$lambda$0(AtomicBoolean atomicBoolean, ArchiveUpdateServiceFlow archiveUpdateServiceFlow, long j) {
        if (atomicBoolean.compareAndSet(false, true)) {
            archiveUpdateServiceFlow.host.finishArchiveOperation(j);
        }
        return Unit.INSTANCE;
    }

    static final Unit startArchiveUpdate$lambda$1(Function0 function0, ArchiveUpdateServiceFlow archiveUpdateServiceFlow, Job job, Throwable th) {
        function0.invoke();
        if (archiveUpdateServiceFlow.archiveUpdateJob == job) {
            archiveUpdateServiceFlow.archiveUpdateJob = null;
        }
        return Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeArchiveUpdate(com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r20, java.lang.String r21, long r22, java.util.Map<java.lang.String, java.lang.Long> r24, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult> r25) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r22
            r4 = r25
            boolean r5 = r4 instanceof com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$1
            if (r5 == 0) goto L1c
            r5 = r4
            com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$1 r5 = (com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$1) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 & r7
            if (r6 == 0) goto L1c
            int r4 = r5.label
            int r4 = r4 - r7
            r5.label = r4
            goto L21
        L1c:
            com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$1 r5 = new com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$1
            r5.<init>(r1, r4)
        L21:
            java.lang.Object r4 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r7 = r5.label
            r8 = 1
            if (r7 == 0) goto L4c
            if (r7 != r8) goto L44
            long r2 = r5.J$0
            java.lang.Object r0 = r5.L$3
            com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater r0 = (com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater) r0
            java.lang.Object r0 = r5.L$2
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r5.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r5.L$0
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r0 = (com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan) r0
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            goto La1
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4c:
            kotlin.ResultKt.throwOnFailure(r4)
            com.arizona.launcher.ArchiveUpdateServiceHost r4 = r1.host     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater r4 = r4.createArchivePackageUpdater()     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            if (r4 != 0) goto L6c
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure r9 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterErrorCode r10 = com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterErrorCode.INVALID_ENVIRONMENT     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r17 = 126(0x7e, float:1.77E-43)
            r18 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r9 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r9     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            return r9
        L6c:
            com.arizona.launcher.ArchiveUpdateServiceHost r7 = r1.host     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator r7 = r7.createArchiveMirrorCoordinator(r2)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$2 r9 = new com.arizona.launcher.ArchiveUpdateServiceFlow$executeArchiveUpdate$2     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r10 = 0
            r11 = r24
            r9.<init>(r4, r0, r11, r10)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.L$0 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r21)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.L$1 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.L$2 = r10     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.L$3 = r4     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.J$0 = r2     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r5.label = r8     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            r2 = r21
            java.lang.Object r4 = r7.execute(r0, r2, r9, r5)     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            if (r4 != r6) goto La1
            return r6
        La1:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r4 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r4     // Catch: java.lang.Exception -> La4 java.util.concurrent.CancellationException -> Lc0
            return r4
        La4:
            r0 = move-exception
            com.arizona.launcher.ArchiveUpdateServiceHost r1 = r1.host
            r1.recordArchiveExecutionException(r0)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure r2 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterErrorCode r3 = com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterErrorCode.INSTALL_NOT_READY
            java.lang.String r5 = r0.getMessage()
            r10 = 122(0x7a, float:1.71E-43)
            r11 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult r2 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult) r2
            return r2
        Lc0:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.ArchiveUpdateServiceFlow.executeArchiveUpdate(com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan, java.lang.String, long, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object completeSuccessfully(long r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.ArchiveUpdateServiceFlow.completeSuccessfully(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void completeWithFailure(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure r11, long r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.ArchiveUpdateServiceFlow.completeWithFailure(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure, long):void");
    }
}
