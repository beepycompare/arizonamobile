package com.arizona.launcher;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizona.launcher.updater.archive.model.ArchiveManifest;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateSessionState;
import com.arizona.launcher.updater.archive.orchestrator.EngineResourceCleanupRequest;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckDecision;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService$prepareGameUpdateCheck$2", f = "UpdateService.kt", i = {1, 2, 2}, l = {684, 694, TypedValues.TransitionType.TYPE_AUTO_TRANSITION}, m = "invokeSuspend", n = {"baseAudit", "baseAudit", "viceAudit"}, nl = {681, TypedValues.TransitionType.TYPE_DURATION, 746}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class UpdateService$prepareGameUpdateCheck$2 extends SuspendLambda implements Function1<Continuation<? super ArchiveUpdateCheckDecision>, Object> {
    final boolean $generationIncomplete;
    final UpdateOperationKind $kind;
    final boolean $migrationPending;
    final long $operationToken;
    final String $response;
    final String $server;
    final boolean $viceEnabled;
    final String $viceResponse;
    Object L$0;
    Object L$1;
    int label;
    final UpdateService this$0;

    UpdateService$prepareGameUpdateCheck$2(boolean z, UpdateService updateService, boolean z2, String str, UpdateOperationKind updateOperationKind, long j, String str2, String str3, boolean z3, Continuation<? super UpdateService$prepareGameUpdateCheck$2> continuation) {
        super(1, continuation);
        this.$migrationPending = z;
        this.this$0 = updateService;
        this.$viceEnabled = z2;
        this.$viceResponse = str;
        this.$kind = updateOperationKind;
        this.$operationToken = j;
        this.$server = str2;
        this.$response = str3;
        this.$generationIncomplete = z3;
    }

    @Override
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UpdateService$prepareGameUpdateCheck$2(this.$migrationPending, this.this$0, this.$viceEnabled, this.$viceResponse, this.$kind, this.$operationToken, this.$server, this.$response, this.$generationIncomplete, continuation);
    }

    @Override
    public final Object invoke(Continuation<? super ArchiveUpdateCheckDecision> continuation) {
        return ((UpdateService$prepareGameUpdateCheck$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.UpdateService$prepareGameUpdateCheck$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final EngineResourceCleanupRequest invokeSuspend$lambda$2(UpdateService updateService, ArchiveManifest archiveManifest, ArchiveManifest archiveManifest2) {
        EngineResourceCleanupRequest resourceCleanupRequest;
        resourceCleanupRequest = updateService.resourceCleanupRequest(archiveManifest, archiveManifest2);
        if (resourceCleanupRequest != null) {
            return resourceCleanupRequest;
        }
        throw new IOException("Archive storage roots are unavailable for resource generation");
    }

    static final Unit invokeSuspend$lambda$3(UpdateService updateService) {
        ArchiveUpdateSessionState archiveUpdateSessionState;
        ArchiveUpdateSessionState archiveUpdateSessionState2;
        archiveUpdateSessionState = updateService.archiveSession;
        archiveUpdateSessionState.invalidateForManifestRefresh();
        archiveUpdateSessionState2 = updateService.viceArchiveSession;
        archiveUpdateSessionState2.invalidateForManifestRefresh();
        return Unit.INSTANCE;
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    static final class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Boolean> {
        AnonymousClass5(Object obj) {
            super(0, obj, UpdateService.class, "resourceLanesReady", "resourceLanesReady()Z", 0);
        }

        @Override
        public final Boolean invoke() {
            boolean resourceLanesReady;
            resourceLanesReady = ((UpdateService) this.receiver).resourceLanesReady();
            return Boolean.valueOf(resourceLanesReady);
        }
    }
}
