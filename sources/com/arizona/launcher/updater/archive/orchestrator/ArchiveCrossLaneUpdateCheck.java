package com.arizona.launcher.updater.archive.orchestrator;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.arizona.launcher.updater.archive.model.ArchiveManifest;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision;
import com.arizona.launcher.updater.archive.state.ArchiveStateLoadResult;
import com.arizona.launcher.updater.archive.state.ArchiveUpdaterState;
import com.arizona.launcher.updater.archive.state.DurableArchiveStateStore;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnedPath;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002/0B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¤\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u001fJ2\u0010 \u001a\u00020!2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020#2\b\u0010*\u001a\u0004\u0018\u00010#H\u0002J,\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020#2\b\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\nH\u0002Ê\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002¨\u00061"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck;", "", "<init>", "()V", "prepare", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;", "baseCoordinator", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckCoordinator;", "viceCoordinator", "baseStateStore", "Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;", "viceStateStore", "baseResponse", "", "viceResponse", "viceEnabled", "", "selectedGpu", "Lcom/arizona/launcher/updater/archive/model/ArchiveGpu;", "serverBaseUrl", "allowCleanBootstrap", "bootstrapPrefetcher", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveBootstrapPrefetcher;", "baseMetadataAuditValidatedForFinalization", "viceMetadataAuditValidatedForFinalization", "nowEpochMs", "Lkotlin/Function0;", "", "migration", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveGenerationMigration;", "forceNoAdoption", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckCoordinator;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckCoordinator;Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;Ljava/lang/String;Ljava/lang/String;ZLcom/arizona/launcher/updater/archive/model/ArchiveGpu;Ljava/lang/String;ZLcom/arizona/launcher/updater/archive/orchestrator/ArchiveBootstrapPrefetcher;ZZLkotlin/jvm/functions/Function0;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveGenerationMigration;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrationGate", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate;", "baseRemote", "Lcom/arizona/launcher/updater/archive/model/ArchiveManifest;", "viceRemote", "viceContentAvailable", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveGenerationMigration;Lcom/arizona/launcher/updater/archive/model/ArchiveManifest;Lcom/arizona/launcher/updater/archive/model/ArchiveManifest;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "desiredOnlyCollision", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdateCheckDecision$Block;", TtmlNode.RUBY_BASE, "vice", "laneCollisionBlock", "loadState", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad;", "store", "LaneStateLoad", "MigrationGate", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveCrossLaneUpdateCheck {
    public static final int $stable = 0;
    public static final ArchiveCrossLaneUpdateCheck INSTANCE = new ArchiveCrossLaneUpdateCheck();

    private ArchiveCrossLaneUpdateCheck() {
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prepare(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator r36, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator r37, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore r38, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore r39, java.lang.String r40, java.lang.String r41, boolean r42, com.arizona.launcher.updater.archive.model.ArchiveGpu r43, java.lang.String r44, boolean r45, com.arizona.launcher.updater.archive.orchestrator.ArchiveBootstrapPrefetcher r46, boolean r47, boolean r48, kotlin.jvm.functions.Function0<java.lang.Long> r49, com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration r50, boolean r51, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheckResult> r52) {
        /*
            Method dump skipped, instructions count: 2778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.prepare(com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckCoordinator, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore, java.lang.String, java.lang.String, boolean, com.arizona.launcher.updater.archive.model.ArchiveGpu, java.lang.String, boolean, com.arizona.launcher.updater.archive.orchestrator.ArchiveBootstrapPrefetcher, boolean, boolean, kotlin.jvm.functions.Function0, com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object migrationGate(com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration r15, com.arizona.launcher.updater.archive.model.ArchiveManifest r16, com.arizona.launcher.updater.archive.model.ArchiveManifest r17, boolean r18, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.MigrationGate> r19) {
        /*
            r14 = this;
            r1 = r19
            boolean r2 = r1 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$migrationGate$1
            if (r2 == 0) goto L16
            r2 = r1
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$migrationGate$1 r2 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$migrationGate$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L16
            int r14 = r2.label
            int r14 = r14 - r4
            r2.label = r14
            goto L1b
        L16:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$migrationGate$1 r2 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$migrationGate$1
            r2.<init>(r14, r1)
        L1b:
            java.lang.Object r14 = r2.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L43
            if (r3 != r5) goto L3b
            boolean r0 = r2.Z$0
            java.lang.Object r1 = r2.L$2
            com.arizona.launcher.updater.archive.model.ArchiveManifest r1 = (com.arizona.launcher.updater.archive.model.ArchiveManifest) r1
            java.lang.Object r1 = r2.L$1
            com.arizona.launcher.updater.archive.model.ArchiveManifest r1 = (com.arizona.launcher.updater.archive.model.ArchiveManifest) r1
            java.lang.Object r1 = r2.L$0
            com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration r1 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L74
        L3b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L43:
            kotlin.ResultKt.throwOnFailure(r14)
            if (r15 != 0) goto L4e
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open r14 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open
            r14.<init>(r4)
            return r14
        L4e:
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
            r2.L$0 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)
            r2.L$1 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
            r2.L$2 = r14
            r14 = r18
            r2.Z$0 = r14
            r2.label = r5
            r3 = r16
            r6 = r17
            java.lang.Object r0 = r15.afterRemotesValidated(r3, r6, r2)
            if (r0 != r1) goto L71
            return r1
        L71:
            r13 = r0
            r0 = r14
            r14 = r13
        L74:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult r14 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult) r14
            com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult$NotRequired r1 = com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult.NotRequired.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r1)
            if (r1 == 0) goto L86
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open r14 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open
            r14.<init>(r4)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate r14 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.MigrationGate) r14
            return r14
        L86:
            com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult$Prepared r1 = com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult.Prepared.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r1)
            if (r1 == 0) goto L96
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open r14 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Open
            r14.<init>(r5)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate r14 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.MigrationGate) r14
            return r14
        L96:
            boolean r1 = r14 instanceof com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult.Blocked
            if (r1 == 0) goto Lbe
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Blocked r1 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate$Blocked
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheckResult r6 = new com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheckResult
            com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult$Blocked r14 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigrationResult.Blocked) r14
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision$Block r14 = r14.getDecision()
            r7 = r14
            com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision r7 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdateCheckDecision) r7
            if (r0 == 0) goto Lae
            java.lang.Boolean r14 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            goto Laf
        Lae:
            r14 = 0
        Laf:
            r9 = r14
            r11 = 10
            r12 = 0
            r8 = 0
            r10 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r1.<init>(r6)
            com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck$MigrationGate r1 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.MigrationGate) r1
            return r1
        Lbe:
            kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException
            r14.<init>()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveCrossLaneUpdateCheck.migrationGate(com.arizona.launcher.updater.archive.orchestrator.ArchiveGenerationMigration, com.arizona.launcher.updater.archive.model.ArchiveManifest, com.arizona.launcher.updater.archive.model.ArchiveManifest, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ArchiveUpdateCheckDecision.Block desiredOnlyCollision(ArchiveManifest archiveManifest, ArchiveManifest archiveManifest2) {
        try {
            ArchiveContentCollisionGuard archiveContentCollisionGuard = ArchiveContentCollisionGuard.INSTANCE;
            List<ArchiveOwnedPath> fromManifest = ArchiveLaneOwnership.INSTANCE.fromManifest(archiveManifest);
            List<ArchiveOwnedPath> fromManifest2 = archiveManifest2 != null ? ArchiveLaneOwnership.INSTANCE.fromManifest(archiveManifest2) : null;
            if (fromManifest2 == null) {
                fromManifest2 = CollectionsKt.emptyList();
            }
            ArchiveContentCollisionGuard.validate$default(archiveContentCollisionGuard, fromManifest, fromManifest2, null, null, 12, null).requireValid();
            return null;
        } catch (IllegalArgumentException e) {
            return new ArchiveUpdateCheckDecision.Block(ArchiveUpdateCheckBlockCode.STATE_INVALID, e.getMessage());
        }
    }

    private final ArchiveUpdateCheckDecision.Block laneCollisionBlock(ArchiveManifest archiveManifest, ArchiveManifest archiveManifest2, DurableArchiveStateStore durableArchiveStateStore, DurableArchiveStateStore durableArchiveStateStore2) {
        try {
            ArchiveContentCollisionGuard archiveContentCollisionGuard = ArchiveContentCollisionGuard.INSTANCE;
            List<ArchiveOwnedPath> fromManifest = ArchiveLaneOwnership.INSTANCE.fromManifest(archiveManifest);
            List<ArchiveOwnedPath> fromManifest2 = archiveManifest2 != null ? ArchiveLaneOwnership.INSTANCE.fromManifest(archiveManifest2) : null;
            if (fromManifest2 == null) {
                fromManifest2 = CollectionsKt.emptyList();
            }
            archiveContentCollisionGuard.validate(fromManifest, fromManifest2, ArchiveLaneOwnership.INSTANCE.fromLoaded(durableArchiveStateStore.load()), ArchiveLaneOwnership.INSTANCE.fromLoaded(durableArchiveStateStore2.load())).requireValid();
            return null;
        } catch (IllegalArgumentException e) {
            return new ArchiveUpdateCheckDecision.Block(ArchiveUpdateCheckBlockCode.STATE_INVALID, e.getMessage());
        }
    }

    private final LaneStateLoad loadState(DurableArchiveStateStore durableArchiveStateStore) {
        try {
            ArchiveStateLoadResult load = durableArchiveStateStore.load();
            if (Intrinsics.areEqual(load, ArchiveStateLoadResult.Missing.INSTANCE)) {
                return new LaneStateLoad.Ready(null);
            }
            if (load instanceof ArchiveStateLoadResult.Loaded) {
                return new LaneStateLoad.Ready(((ArchiveStateLoadResult.Loaded) load).getState());
            }
            if (!(load instanceof ArchiveStateLoadResult.Corrupt)) {
                throw new NoWhenBranchMatchedException();
            }
            return new LaneStateLoad.Failed(new ArchiveCrossLaneUpdateCheckResult(new ArchiveUpdateCheckDecision.Block(ArchiveUpdateCheckBlockCode.STATE_CORRUPT, ((ArchiveStateLoadResult.Corrupt) load).getReason()), null, true, false, 10, null));
        } catch (Exception e) {
            return new LaneStateLoad.Failed(new ArchiveCrossLaneUpdateCheckResult(new ArchiveUpdateCheckDecision.Block(ArchiveUpdateCheckBlockCode.STATE_IO_FAILED, e.getMessage()), null, true, false, 10, null));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad;", "", "Ready", "Failed", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad$Ready;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface LaneStateLoad {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad$Ready;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "<init>", "(Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;)V", "getState", "()Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Ready implements LaneStateLoad {
            public static final int $stable = ArchiveUpdaterState.$stable;
            private final ArchiveUpdaterState state;

            public static Ready copy$default(Ready ready, ArchiveUpdaterState archiveUpdaterState, int i, Object obj) {
                if ((i & 1) != 0) {
                    archiveUpdaterState = ready.state;
                }
                return ready.copy(archiveUpdaterState);
            }

            public final ArchiveUpdaterState component1() {
                return this.state;
            }

            public final Ready copy(ArchiveUpdaterState archiveUpdaterState) {
                return new Ready(archiveUpdaterState);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Ready) && Intrinsics.areEqual(this.state, ((Ready) obj).state);
            }

            public int hashCode() {
                ArchiveUpdaterState archiveUpdaterState = this.state;
                if (archiveUpdaterState == null) {
                    return 0;
                }
                return archiveUpdaterState.hashCode();
            }

            public String toString() {
                return "Ready(state=" + this.state + ")";
            }

            public Ready(ArchiveUpdaterState archiveUpdaterState) {
                this.state = archiveUpdaterState;
            }

            public final ArchiveUpdaterState getState() {
                return this.state;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$LaneStateLoad;", "result", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;)V", "getResult", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Failed implements LaneStateLoad {
            public static final int $stable = 0;
            private final ArchiveCrossLaneUpdateCheckResult result;

            public static Failed copy$default(Failed failed, ArchiveCrossLaneUpdateCheckResult archiveCrossLaneUpdateCheckResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    archiveCrossLaneUpdateCheckResult = failed.result;
                }
                return failed.copy(archiveCrossLaneUpdateCheckResult);
            }

            public final ArchiveCrossLaneUpdateCheckResult component1() {
                return this.result;
            }

            public final Failed copy(ArchiveCrossLaneUpdateCheckResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Failed(result);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failed) && Intrinsics.areEqual(this.result, ((Failed) obj).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Failed(result=" + this.result + ")";
            }

            public Failed(ArchiveCrossLaneUpdateCheckResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ArchiveCrossLaneUpdateCheckResult getResult() {
                return this.result;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate;", "", "Blocked", "Open", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate$Blocked;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate$Open;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface MigrationGate {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate$Blocked;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate;", "result", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;)V", "getResult", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheckResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Blocked implements MigrationGate {
            public static final int $stable = 0;
            private final ArchiveCrossLaneUpdateCheckResult result;

            public static Blocked copy$default(Blocked blocked, ArchiveCrossLaneUpdateCheckResult archiveCrossLaneUpdateCheckResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    archiveCrossLaneUpdateCheckResult = blocked.result;
                }
                return blocked.copy(archiveCrossLaneUpdateCheckResult);
            }

            public final ArchiveCrossLaneUpdateCheckResult component1() {
                return this.result;
            }

            public final Blocked copy(ArchiveCrossLaneUpdateCheckResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Blocked(result);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Blocked) && Intrinsics.areEqual(this.result, ((Blocked) obj).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Blocked(result=" + this.result + ")";
            }

            public Blocked(ArchiveCrossLaneUpdateCheckResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ArchiveCrossLaneUpdateCheckResult getResult() {
                return this.result;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate$Open;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCrossLaneUpdateCheck$MigrationGate;", "disallowExistingAdoption", "", "<init>", "(Z)V", "getDisallowExistingAdoption", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Open implements MigrationGate {
            public static final int $stable = 0;
            private final boolean disallowExistingAdoption;

            public static Open copy$default(Open open, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = open.disallowExistingAdoption;
                }
                return open.copy(z);
            }

            public final boolean component1() {
                return this.disallowExistingAdoption;
            }

            public final Open copy(boolean z) {
                return new Open(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Open) && this.disallowExistingAdoption == ((Open) obj).disallowExistingAdoption;
            }

            public int hashCode() {
                return Boolean.hashCode(this.disallowExistingAdoption);
            }

            public String toString() {
                return "Open(disallowExistingAdoption=" + this.disallowExistingAdoption + ")";
            }

            public Open(boolean z) {
                this.disallowExistingAdoption = z;
            }

            public final boolean getDisallowExistingAdoption() {
                return this.disallowExistingAdoption;
            }
        }
    }
}
