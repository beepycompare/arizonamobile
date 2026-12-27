package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import com.arizonagames.feature.arizona.newyeargifts.pages.NewYearGiftsOpenPage;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import com.miami.game.core.settings.SettingsMenuDefaults;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$execute$2", f = "ArchiveMirrorExecutionCoordinator.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {102}, s = {}, v = 2)
final class ArchiveMirrorExecutionCoordinator$execute$2 extends SuspendLambda implements Function1<Continuation<? super ArchiveUpdaterResult>, Object> {
    final Function3<String, ArchiveUpdaterListener, Continuation<? super ArchiveUpdaterResult>, Object> $executeAttempt;
    final String $initialServer;
    final ArchiveUpdatePlan $plan;
    int label;
    final ArchiveMirrorExecutionCoordinator this$0;

    ArchiveMirrorExecutionCoordinator$execute$2(ArchiveMirrorExecutionCoordinator archiveMirrorExecutionCoordinator, String str, Function3<? super String, ? super ArchiveUpdaterListener, ? super Continuation<? super ArchiveUpdaterResult>, ? extends Object> function3, ArchiveUpdatePlan archiveUpdatePlan, Continuation<? super ArchiveMirrorExecutionCoordinator$execute$2> continuation) {
        super(1, continuation);
        this.this$0 = archiveMirrorExecutionCoordinator;
        this.$initialServer = str;
        this.$executeAttempt = function3;
        this.$plan = archiveUpdatePlan;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ArchiveMirrorExecutionCoordinator$execute$2(this.this$0, this.$initialServer, this.$executeAttempt, this.$plan, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super ArchiveUpdaterResult> continuation) {
        return ((ArchiveMirrorExecutionCoordinator$execute$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
    @DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$execute$2$1", f = "ArchiveMirrorExecutionCoordinator.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {76, 84, 95}, m = "invokeSuspend", n = {"server", "mirrorsRemaining", "progressToken", "server", "result", "mirrorsRemaining", "progressToken", "server", "result", FishCuttingProtocol.RESULT_FAILURE, "mirrorsRemaining", "progressToken", "shouldRotateMirror"}, nl = {NewYearGiftsOpenPage.CLOSED_BACKGROUND_ALPHA, SettingsMenuDefaults.DEFAULT_VIDEO_RENDER_SCALE, 96}, s = {"L$0", "I$0", "J$0", "L$0", "L$1", "I$0", "J$0", "L$0", "L$1", "L$2", "I$0", "J$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArchiveUpdaterResult>, Object> {
        final Function3<String, ArchiveUpdaterListener, Continuation<? super ArchiveUpdaterResult>, Object> $executeAttempt;
        final String $initialServer;
        final ArchiveUpdatePlan $plan;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        final ArchiveMirrorExecutionCoordinator this$0;

        AnonymousClass1(String str, ArchiveMirrorExecutionCoordinator archiveMirrorExecutionCoordinator, Function3<? super String, ? super ArchiveUpdaterListener, ? super Continuation<? super ArchiveUpdaterResult>, ? extends Object> function3, ArchiveUpdatePlan archiveUpdatePlan, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$initialServer = str;
            this.this$0 = archiveMirrorExecutionCoordinator;
            this.$executeAttempt = function3;
            this.$plan = archiveUpdatePlan;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$initialServer, this.this$0, this.$executeAttempt, this.$plan, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArchiveUpdaterResult> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instructions count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveMirrorExecutionCoordinator$execute$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        CoroutineDispatcher coroutineDispatcher;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        coroutineDispatcher = this.this$0.ioDispatcher;
        this.label = 1;
        Object withContext = BuildersKt.withContext(coroutineDispatcher, new AnonymousClass1(this.$initialServer, this.this$0, this.$executeAttempt, this.$plan, null), this);
        return withContext == coroutine_suspended ? coroutine_suspended : withContext;
    }
}
