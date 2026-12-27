package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator;
import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import com.arizona.launcher.updater.archive.state.DurableArchiveStateStore;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 72\u00020\u0001:\u00017B\u008e\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\u0004\u0012\u00020\u00100\u000b\u0012>\b\u0002\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010 \u001a\u00020!¢\u0006\u0004\b\"\u0010#Jf\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\f2F\u0010*\u001aB\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(.\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010+H\u0086@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u00102J(\u00103\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020\u001b2\u0006\u00104\u001a\u0002052\u0006\u0010\u000f\u001a\u00020\fH\u0082@¢\u0006\u0002\u00106J\u0010\u0010.\u001a\u00020-2\u0006\u00101\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\u0004\u0012\u00020\u00100\u000bX\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010\u0013\u001a8\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0016\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0000¨\u00068"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCoordinator;", "", "sessionState", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionState;", "mirrorCount", "Lkotlin/Function0;", "", "hasValidatedNetwork", "", "isCurrentOperation", "markCurrentServerUnreachable", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "failedServer", "", "currentServer", "postToMain", "postToMainDelayed", "Lkotlin/Function2;", "", "delayMillis", "block", "callbacks", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCallbacks;", "remainingDownloadBytes", "Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;", "Lkotlin/coroutines/Continuation;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "progressPublication", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveProgressPublicationCoalescer;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCallbacks;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveProgressPublicationCoalescer;)V", "Lkotlin/jvm/functions/Function2;", "nextProgressToken", "execute", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;", "plan", "initialServer", "executeAttempt", "Lkotlin/Function3;", "server", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishTerminalProgress", "progressToken", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareMirrorRetry", FishCuttingProtocol.RESULT_FAILURE, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "(Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveMirrorExecutionCoordinator {
    private final ArchiveMirrorExecutionCallbacks callbacks;
    private final Function0<String> currentServer;
    private final Function0<Boolean> hasValidatedNetwork;
    private final CoroutineDispatcher ioDispatcher;
    private final Function0<Boolean> isCurrentOperation;
    private final CoroutineDispatcher mainDispatcher;
    private final Function1<String, Unit> markCurrentServerUnreachable;
    private final Function0<Integer> mirrorCount;
    private long nextProgressToken;
    private final Function1<Function0<Unit>, Unit> postToMain;
    private final Function2<Long, Function0<Unit>, Unit> postToMainDelayed;
    private final ArchiveProgressPublicationCoalescer progressPublication;
    private final Function2<ArchiveUpdatePlan, Continuation<? super Long>, Object> remainingDownloadBytes;
    private final ArchiveUpdateSessionState sessionState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ArchiveMirrorExecutionCoordinator(ArchiveUpdateSessionState sessionState, Function0<Integer> mirrorCount, Function0<Boolean> hasValidatedNetwork, Function0<Boolean> isCurrentOperation, Function1<? super String, Unit> markCurrentServerUnreachable, Function0<String> currentServer, Function1<? super Function0<Unit>, Unit> postToMain, Function2<? super Long, ? super Function0<Unit>, Unit> postToMainDelayed, ArchiveMirrorExecutionCallbacks callbacks, Function2<? super ArchiveUpdatePlan, ? super Continuation<? super Long>, ? extends Object> remainingDownloadBytes, CoroutineDispatcher ioDispatcher, CoroutineDispatcher mainDispatcher, ArchiveProgressPublicationCoalescer progressPublication) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(mirrorCount, "mirrorCount");
        Intrinsics.checkNotNullParameter(hasValidatedNetwork, "hasValidatedNetwork");
        Intrinsics.checkNotNullParameter(isCurrentOperation, "isCurrentOperation");
        Intrinsics.checkNotNullParameter(markCurrentServerUnreachable, "markCurrentServerUnreachable");
        Intrinsics.checkNotNullParameter(currentServer, "currentServer");
        Intrinsics.checkNotNullParameter(postToMain, "postToMain");
        Intrinsics.checkNotNullParameter(postToMainDelayed, "postToMainDelayed");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(remainingDownloadBytes, "remainingDownloadBytes");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(progressPublication, "progressPublication");
        this.sessionState = sessionState;
        this.mirrorCount = mirrorCount;
        this.hasValidatedNetwork = hasValidatedNetwork;
        this.isCurrentOperation = isCurrentOperation;
        this.markCurrentServerUnreachable = markCurrentServerUnreachable;
        this.currentServer = currentServer;
        this.postToMain = postToMain;
        this.postToMainDelayed = postToMainDelayed;
        this.callbacks = callbacks;
        this.remainingDownloadBytes = remainingDownloadBytes;
        this.ioDispatcher = ioDispatcher;
        this.mainDispatcher = mainDispatcher;
        this.progressPublication = progressPublication;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArchiveMirrorExecutionCoordinator(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState r17, kotlin.jvm.functions.Function0 r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function1 r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function1 r23, kotlin.jvm.functions.Function2 r24, com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCallbacks r25, kotlin.jvm.functions.Function2 r26, kotlinx.coroutines.CoroutineDispatcher r27, kotlinx.coroutines.CoroutineDispatcher r28, com.arizona.launcher.updater.archive.orchestrator.ArchiveProgressPublicationCoalescer r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto Lf
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$$ExternalSyntheticLambda0 r1 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$$ExternalSyntheticLambda0
            r9 = r23
            r1.<init>()
            r10 = r1
            goto L13
        Lf:
            r9 = r23
            r10 = r24
        L13:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1d
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            r13 = r1
            goto L1f
        L1d:
            r13 = r27
        L1f:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2f
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r1 = r1.getImmediate()
            kotlinx.coroutines.CoroutineDispatcher r1 = (kotlinx.coroutines.CoroutineDispatcher) r1
            r14 = r1
            goto L31
        L2f:
            r14 = r28
        L31:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L41
            com.arizona.launcher.updater.archive.orchestrator.ArchiveProgressPublicationCoalescer r1 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveProgressPublicationCoalescer
            r5 = 3
            r6 = 0
            r2 = 0
            r4 = 0
            r1.<init>(r2, r4, r5, r6)
            r15 = r1
            goto L43
        L41:
            r15 = r29
        L43:
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r11 = r25
            r12 = r26
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator.<init>(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCallbacks, kotlin.jvm.functions.Function2, kotlinx.coroutines.CoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher, com.arizona.launcher.updater.archive.orchestrator.ArchiveProgressPublicationCoalescer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    static final Unit _init_$lambda$0(Function1 function1, long j, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        function1.invoke(block);
        return Unit.INSTANCE;
    }

    public final Object execute(ArchiveUpdatePlan archiveUpdatePlan, String str, Function3<? super String, ? super ArchiveUpdaterListener, ? super Continuation<? super ArchiveUpdaterResult>, ? extends Object> function3, Continuation<? super ArchiveUpdaterResult> continuation) {
        return ArchiveUpdateTransactionLock.INSTANCE.withLock(new ArchiveMirrorExecutionCoordinator$execute$2(this, str, function3, archiveUpdatePlan, null), continuation);
    }

    public final Object publishTerminalProgress(long j, Continuation<? super Unit> continuation) {
        Object withContext;
        ArchiveProgressSample finish = this.progressPublication.finish(j);
        return (finish != null && (withContext = BuildersKt.withContext(this.mainDispatcher, new ArchiveMirrorExecutionCoordinator$publishTerminalProgress$2(this, finish, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? withContext : Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prepareMirrorRetry(com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r11, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure r12, java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.String> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1
            if (r0 == 0) goto L14
            r0 = r14
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1 r0 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1 r0 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$1
            r0.<init>(r10, r14)
        L19:
            r14 = r0
            java.lang.Object r0 = r14.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r14.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            long r10 = r14.J$0
            java.lang.Object r10 = r14.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r14.L$1
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure r10 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure) r10
            java.lang.Object r10 = r14.L$0
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r10 = (com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan) r10
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            java.lang.Object r11 = r14.L$2
            r13 = r11
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r11 = r14.L$1
            r12 = r11
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure r12 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult.Failure) r12
            java.lang.Object r11 = r14.L$0
            com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r11 = (com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan) r11
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            goto L6e
        L56:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlin.jvm.functions.Function2<com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan, kotlin.coroutines.Continuation<? super java.lang.Long>, java.lang.Object> r0 = r10.remainingDownloadBytes     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            r14.L$0 = r2     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            r14.L$1 = r12     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            r14.L$2 = r13     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            r14.label = r4     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            java.lang.Object r0 = r0.invoke(r11, r14)     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            if (r0 != r1) goto L6e
            goto Lb8
        L6e:
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            long r4 = r0.longValue()     // Catch: java.lang.Exception -> L75 java.util.concurrent.CancellationException -> Lba
            goto L8d
        L75:
            r0 = move-exception
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCallbacks r2 = r10.callbacks
            java.lang.String r4 = r12.getPackageId()
            r2.onRemainingBytesFallback(r4, r0)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState r0 = r10.sessionState
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionSnapshot r0 = r0.snapshot()
            com.arizona.launcher.updater.archive.orchestrator.ArchiveStorageRequirementsSnapshot r0 = r0.getStorageRequirements()
            long r4 = r0.getDownloadBytes()
        L8d:
            r8 = r13
            r6 = r4
            kotlinx.coroutines.CoroutineDispatcher r13 = r10.mainDispatcher
            kotlin.coroutines.CoroutineContext r13 = (kotlin.coroutines.CoroutineContext) r13
            com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$2 r4 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$prepareMirrorRetry$2
            r9 = 0
            r5 = r10
            r4.<init>(r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r14.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r14.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r14.L$2 = r10
            r14.J$0 = r6
            r14.label = r3
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r13, r4, r14)
            if (r10 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            return r10
        Lba:
            r0 = move-exception
            r10 = r0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator.prepareMirrorRetry(com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult$Failure, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArchiveUpdaterListener listener(long j) {
        return new ArchiveMirrorExecutionCoordinator$listener$1(this, j);
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JÓ\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0018\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b\u0012\u0004\u0012\u00020\u00160\u00112>\b\u0002\u0010\u0019\u001a8\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001c\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00160\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010\u001e\u001a\u00020\u001f¨\u0006 "}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCoordinator$Companion;", "", "<init>", "()V", "create", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCoordinator;", "stateStore", "Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;", "sessionState", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateSessionState;", "mirrorCount", "Lkotlin/Function0;", "", "hasValidatedNetwork", "", "isCurrentOperation", "markCurrentServerUnreachable", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "failedServer", "", "currentServer", "postToMain", "postToMainDelayed", "Lkotlin/Function2;", "", "delayMillis", "block", "callbacks", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveMirrorExecutionCallbacks;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static ArchiveMirrorExecutionCoordinator create$default(Companion companion, DurableArchiveStateStore durableArchiveStateStore, ArchiveUpdateSessionState archiveUpdateSessionState, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function0 function04, Function1 function12, Function2 function2, ArchiveMirrorExecutionCallbacks archiveMirrorExecutionCallbacks, int i, Object obj) {
            final Function1 function13;
            Function2 function22;
            if ((i & 256) != 0) {
                function13 = function12;
                function22 = new Function2() {
                    @Override
                    public final Object invoke(Object obj2, Object obj3) {
                        return ArchiveMirrorExecutionCoordinator.Companion.create$lambda$0(Function1.this, ((Long) obj2).longValue(), (Function0) obj3);
                    }
                };
            } else {
                function13 = function12;
                function22 = function2;
            }
            return companion.create(durableArchiveStateStore, archiveUpdateSessionState, function0, function02, function03, function1, function04, function13, function22, archiveMirrorExecutionCallbacks);
        }

        static final Unit create$lambda$0(Function1 function1, long j, Function0 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            function1.invoke(block);
            return Unit.INSTANCE;
        }

        public final ArchiveMirrorExecutionCoordinator create(DurableArchiveStateStore stateStore, ArchiveUpdateSessionState sessionState, Function0<Integer> mirrorCount, Function0<Boolean> hasValidatedNetwork, Function0<Boolean> isCurrentOperation, Function1<? super String, Unit> markCurrentServerUnreachable, Function0<String> currentServer, Function1<? super Function0<Unit>, Unit> postToMain, Function2<? super Long, ? super Function0<Unit>, Unit> postToMainDelayed, ArchiveMirrorExecutionCallbacks callbacks) {
            Intrinsics.checkNotNullParameter(stateStore, "stateStore");
            Intrinsics.checkNotNullParameter(sessionState, "sessionState");
            Intrinsics.checkNotNullParameter(mirrorCount, "mirrorCount");
            Intrinsics.checkNotNullParameter(hasValidatedNetwork, "hasValidatedNetwork");
            Intrinsics.checkNotNullParameter(isCurrentOperation, "isCurrentOperation");
            Intrinsics.checkNotNullParameter(markCurrentServerUnreachable, "markCurrentServerUnreachable");
            Intrinsics.checkNotNullParameter(currentServer, "currentServer");
            Intrinsics.checkNotNullParameter(postToMain, "postToMain");
            Intrinsics.checkNotNullParameter(postToMainDelayed, "postToMainDelayed");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            return new ArchiveMirrorExecutionCoordinator(sessionState, mirrorCount, hasValidatedNetwork, isCurrentOperation, markCurrentServerUnreachable, currentServer, postToMain, postToMainDelayed, callbacks, new ArchiveMirrorExecutionCoordinator$Companion$create$2(stateStore, sessionState, null), null, null, null, 7168, null);
        }
    }
}
