package com.arizona.launcher.updater.archive.orchestrator;

import android.content.Context;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.arizona.launcher.DownloadFailureDetails;
import com.arizona.launcher.DownloadRetryConfig;
import com.arizona.launcher.DownloadRetryPolicy;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.commit.ArchivePackageCommitErrorCode;
import com.arizona.launcher.updater.archive.commit.ArchivePackageCommitResult;
import com.arizona.launcher.updater.archive.commit.ArchivePackageCommitter;
import com.arizona.launcher.updater.archive.download.AndroidArchiveNetworkMonitor;
import com.arizona.launcher.updater.archive.download.ArchiveDownloadListener;
import com.arizona.launcher.updater.archive.download.ArchiveDownloadResumeStore;
import com.arizona.launcher.updater.archive.download.ArchivePackageDownloadResult;
import com.arizona.launcher.updater.archive.download.ArchivePackageDownloader;
import com.arizona.launcher.updater.archive.download.FileArchiveDownloadResumeStore;
import com.arizona.launcher.updater.archive.install.SafeZipExtractionErrorCode;
import com.arizona.launcher.updater.archive.install.SafeZipExtractionResult;
import com.arizona.launcher.updater.archive.install.SafeZipExtractor;
import com.arizona.launcher.updater.archive.install.SafeZipLimits;
import com.arizona.launcher.updater.archive.install.WholeFileCrc32Verifier;
import com.arizona.launcher.updater.archive.io.AndroidArchiveDirectoryCreator;
import com.arizona.launcher.updater.archive.io.AndroidArchiveLivePayloadAccess;
import com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator;
import com.arizona.launcher.updater.archive.io.ArchiveLivePathSafety;
import com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestParser;
import com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata;
import com.arizona.launcher.updater.archive.model.ArchivePackage;
import com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterListener;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult;
import com.arizona.launcher.updater.archive.planner.ArchivePlanType;
import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import com.arizona.launcher.updater.archive.state.ArchiveFileRetirementRecord;
import com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord;
import com.arizona.launcher.updater.archive.state.ArchivePackageIdentity;
import com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry;
import com.arizona.launcher.updater.archive.state.ArchivePackagePhase;
import com.arizona.launcher.updater.archive.state.ArchivePhaseTransitions;
import com.arizona.launcher.updater.archive.state.ArchiveStateLoadResult;
import com.arizona.launcher.updater.archive.state.ArchiveUpdaterState;
import com.arizona.launcher.updater.archive.state.DurableArchiveStateStore;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnedPath;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnershipDiff;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnershipDiffPlanner;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnershipException;
import com.arizona.launcher.updater.archive.transaction.ArchiveTrashCleanupResult;
import com.arizona.launcher.util.FlavorUtilKt;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.SupervisorKt;
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 x2\u00020\u0001:\u0007vwxyz{|B×\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010)\u001a\u00020*¢\u0006\u0004\b+\u0010,J>\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001408H\u0086@¢\u0006\u0002\u00109JB\u0010:\u001a\u0002002\u0006\u0010;\u001a\u00020<2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001408H\u0082@¢\u0006\u0002\u0010=J*\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u00105\u001a\u0002062\b\b\u0002\u0010B\u001a\u00020CH\u0002J$\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u0002042\u0006\u0010G\u001a\u00020H2\n\b\u0002\u0010I\u001a\u0004\u0018\u000104H\u0002J\f\u0010J\u001a\u00020\u0016*\u00020HH\u0002J\u0016\u0010K\u001a\u00020E*\u00020E2\b\u0010I\u001a\u0004\u0018\u000104H\u0002J\u0010\u0010L\u001a\u00020M2\u0006\u00101\u001a\u000202H\u0002J\u0018\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020!2\u0006\u00101\u001a\u000202H\u0002JF\u0010P\u001a\u00020!2\u0006\u0010Q\u001a\u00020!2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u00020\u00142\u000e\b\u0002\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0X2\n\b\u0002\u0010Z\u001a\u0004\u0018\u000104H\u0002J\u001a\u0010[\u001a\u0004\u0018\u0001042\u0006\u0010\\\u001a\u0002042\u0006\u0010]\u001a\u000204H\u0002J&\u0010^\u001a\u00020\u00162\f\u0010_\u001a\b\u0012\u0004\u0012\u00020Y0X2\u000e\u0010`\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010XH\u0002J\f\u0010b\u001a\u00020\u0016*\u00020cH\u0002J\f\u0010d\u001a\u00020\u0016*\u00020cH\u0002J \u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010h2\u0006\u0010Q\u001a\u00020!H\u0082@¢\u0006\u0002\u0010iJ\u0010\u0010j\u001a\u00020\u00162\u0006\u0010k\u001a\u00020\u0003H\u0002J\u001e\u0010l\u001a\u00020\u00162\u0006\u0010k\u001a\u00020\u00032\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0002J.\u0010m\u001a\u00020n2\u0006\u0010F\u001a\u0002042\u0006\u0010o\u001a\u00020\u00032\u0006\u0010k\u001a\u00020\u00032\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0002J\u0018\u0010p\u001a\u00020\u00162\u0006\u0010o\u001a\u00020\u00032\u0006\u0010k\u001a\u00020\u0003H\u0002J\u0010\u0010q\u001a\u00020\u00162\u0006\u0010o\u001a\u00020\u0003H\u0002J\u0012\u0010r\u001a\u0004\u0018\u00010E2\u0006\u0010Q\u001a\u00020!H\u0002J\u0018\u0010s\u001a\u00020\"2\u0006\u0010t\u001a\u00020\u00032\u0006\u0010u\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b~\u0012\b\b\u007f\u0012\u0004\b\u0003\u0010\u0000¨\u0006}"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater;", "", "gameRoot", "Ljava/io/File;", "downloadRoot", "workRoot", "stateStore", "Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;", "downloadClient", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveDownloadClient;", "verifier", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveVerifier;", "extractor", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveExtractor;", "committer", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCommitter;", "retirementClient", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRetirementClient;", "nowEpochMs", "Lkotlin/Function0;", "", "allowInsecureLoopback", "", "runtimeCapacityPolicy", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRuntimeCapacityPolicy;", "downloadAheadPolicy", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveDownloadAheadPolicy;", "downloadAheadDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "archiveResumeStore", "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadResumeStore;", "stateSaver", "Lkotlin/Function1;", "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "", "byteRangeSource", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;", "byteRangeStreamer", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeStreamer;", "livePathSafety", "Lcom/arizona/launcher/updater/archive/io/ArchiveLivePathSafety;", "directoryCreator", "Lcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Lcom/arizona/launcher/updater/archive/state/DurableArchiveStateStore;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveDownloadClient;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveVerifier;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveExtractor;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveCommitter;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRetirementClient;Lkotlin/jvm/functions/Function0;ZLcom/arizona/launcher/updater/archive/orchestrator/ArchiveRuntimeCapacityPolicy;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveDownloadAheadPolicy;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadResumeStore;Lkotlin/jvm/functions/Function1;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeSource;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveByteRangeStreamer;Lcom/arizona/launcher/updater/archive/io/ArchiveLivePathSafety;Lcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;)V", "selectiveInstaller", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectivePackageInstaller;", "execute", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult;", "plan", "Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;", "serverBaseUrl", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;", "plannedArchiveDownloadBytesByPackage", "", "(Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;Ljava/lang/String;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeTransaction", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;Ljava/lang/String;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forwardingDownloadListener", "Lcom/arizona/launcher/updater/archive/download/ArchiveDownloadListener;", "packageBase", "totalDownloadBytes", "networkPhaseRelay", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadNetworkPhaseRelay;", "downloadFailure", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "packageId", "result", "Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloadResult$Failure;", "cleanupDetail", "isStorageFailure", "withCleanupDetail", "prepareState", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState;", "prepareFullUpdate", UpdateServiceContract.BundleKey.CURRENT, "persistTransition", RemoteConfigConstants.ResponseFieldKey.STATE, "entry", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageJournalEntry;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/arizona/launcher/updater/archive/state/ArchivePackagePhase;", "bytesDownloaded", OriginalTzArchiveManifestParser.FILES_ROOT, "", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageFileRecord;", "lastError", "resolvePackageUrl", "baseUrl", "packageUrl", "matchesPublishedEntries", "extracted", "published", "Lcom/arizona/launcher/updater/archive/model/ArchiveEntryMetadata;", "requiresArchiveRedownload", "Lcom/arizona/launcher/updater/archive/install/SafeZipExtractionErrorCode;", "canRetryEvictedCacheImmediately", "discardDisposableDownloadsAfterStorageFailure", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$StoragePressureCleanup;", "slot", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadAheadSlot;", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadAheadSlot;Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetOwnedStaging", "stagingRoot", "hasCompleteExtractedStaging", "verifyCommittedPackageAndCleanup", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck;", "archiveFile", "cleanupCommittedArtifacts", "deleteArchiveForRedownload", "cleanupRetirementTrashIfPresent", "deleteOwnedNode", "node", "deletionRoot", "CommittedPackageCheck", "PreparedState", "Companion", "DownloadAheadSlot", "StoragePressureCleanup", "CommittedArtifacts", "DownloadNetworkPhaseRelay", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchivePackageUpdater {
    private static final String COMMITTED_ARTIFACT_CLEANUP_FAILED = "COMMITTED_ARTIFACT_CLEANUP_FAILED";
    private static final String DISCARDED_AFTER_INSUFFICIENT_STORAGE = "DISCARDED_AFTER_INSUFFICIENT_STORAGE";
    private static final String DOWNLOAD_ARTIFACT_CLEANUP_FAILED = "DOWNLOAD_ARTIFACT_CLEANUP_FAILED";
    private static final String DOWNLOAD_STATE_SAVE_FAILED = "DOWNLOAD_STATE_SAVE_FAILED";
    private static final String INTERRUPTED_SELECTIVE_INSTALL = "INTERRUPTED_SELECTIVE_INSTALL";
    private static final String RECOVERY_STATE_SAVE_FAILED = "RECOVERY_STATE_SAVE_FAILED";
    private static final String STAGING_CLEANUP_FAILED = "STAGING_CLEANUP_FAILED";
    private static final String STAGING_INCOMPLETE_AFTER_EXTRACTION = "STAGING_INCOMPLETE_AFTER_EXTRACTION";
    private static final String STATE_SAVE_NO_SPACE_LEFT = "STATE_SAVE_NO_SPACE_LEFT";
    private final boolean allowInsecureLoopback;
    private final ArchiveDownloadResumeStore archiveResumeStore;
    private final ArchiveByteRangeSource byteRangeSource;
    private final ArchiveByteRangeStreamer byteRangeStreamer;
    private final ArchiveCommitter committer;
    private final ArchiveDirectoryCreator directoryCreator;
    private final CoroutineDispatcher downloadAheadDispatcher;
    private final ArchiveDownloadAheadPolicy downloadAheadPolicy;
    private final ArchiveDownloadClient downloadClient;
    private final File downloadRoot;
    private final ArchiveExtractor extractor;
    private final File gameRoot;
    private final ArchiveLivePathSafety livePathSafety;
    private final Function0<Long> nowEpochMs;
    private final ArchiveRetirementClient retirementClient;
    private final ArchiveRuntimeCapacityPolicy runtimeCapacityPolicy;
    private final ArchiveSelectivePackageInstaller selectiveInstaller;
    private final Function1<ArchiveUpdaterState, Unit> stateSaver;
    private final DurableArchiveStateStore stateStore;
    private final ArchiveVerifier verifier;
    private final File workRoot;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ArchivePackagePhase.values().length];
            try {
                iArr[ArchivePackagePhase.PLANNED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArchivePackagePhase.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ArchivePackagePhase.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ArchivePackagePhase.VERIFYING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ArchivePackagePhase.VERIFIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ArchivePackagePhase.EXTRACTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ArchivePackagePhase.EXTRACTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ArchivePackagePhase.COMMITTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ArchivePackagePhase.COMMITTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SafeZipExtractionErrorCode.values().length];
            try {
                iArr2[SafeZipExtractionErrorCode.ARCHIVE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ARCHIVE_NOT_FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ARCHIVE_NOT_READABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.EMPTY_ARCHIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.MALFORMED_ARCHIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ENTRY_SIZE_MISMATCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.TOTAL_SIZE_MISMATCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ENTRY_CRC32_MISMATCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ENTRY_DATA_CORRUPT.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.ENTRY_IO_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[SafeZipExtractionErrorCode.IO_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public ArchivePackageUpdater(File gameRoot, File downloadRoot, File workRoot, DurableArchiveStateStore stateStore, ArchiveDownloadClient downloadClient, ArchiveVerifier verifier, ArchiveExtractor extractor, ArchiveCommitter committer, ArchiveRetirementClient retirementClient, Function0<Long> nowEpochMs, boolean z, ArchiveRuntimeCapacityPolicy runtimeCapacityPolicy, ArchiveDownloadAheadPolicy downloadAheadPolicy, CoroutineDispatcher downloadAheadDispatcher, ArchiveDownloadResumeStore archiveResumeStore, Function1<? super ArchiveUpdaterState, Unit> stateSaver, ArchiveByteRangeSource archiveByteRangeSource, ArchiveByteRangeStreamer archiveByteRangeStreamer, ArchiveLivePathSafety archiveLivePathSafety, ArchiveDirectoryCreator directoryCreator) {
        Intrinsics.checkNotNullParameter(gameRoot, "gameRoot");
        Intrinsics.checkNotNullParameter(downloadRoot, "downloadRoot");
        Intrinsics.checkNotNullParameter(workRoot, "workRoot");
        Intrinsics.checkNotNullParameter(stateStore, "stateStore");
        Intrinsics.checkNotNullParameter(downloadClient, "downloadClient");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        Intrinsics.checkNotNullParameter(committer, "committer");
        Intrinsics.checkNotNullParameter(retirementClient, "retirementClient");
        Intrinsics.checkNotNullParameter(nowEpochMs, "nowEpochMs");
        Intrinsics.checkNotNullParameter(runtimeCapacityPolicy, "runtimeCapacityPolicy");
        Intrinsics.checkNotNullParameter(downloadAheadPolicy, "downloadAheadPolicy");
        Intrinsics.checkNotNullParameter(downloadAheadDispatcher, "downloadAheadDispatcher");
        Intrinsics.checkNotNullParameter(archiveResumeStore, "archiveResumeStore");
        Intrinsics.checkNotNullParameter(stateSaver, "stateSaver");
        Intrinsics.checkNotNullParameter(directoryCreator, "directoryCreator");
        this.gameRoot = gameRoot;
        this.downloadRoot = downloadRoot;
        this.workRoot = workRoot;
        this.stateStore = stateStore;
        this.downloadClient = downloadClient;
        this.verifier = verifier;
        this.extractor = extractor;
        this.committer = committer;
        this.retirementClient = retirementClient;
        this.nowEpochMs = nowEpochMs;
        this.allowInsecureLoopback = z;
        this.runtimeCapacityPolicy = runtimeCapacityPolicy;
        this.downloadAheadPolicy = downloadAheadPolicy;
        this.downloadAheadDispatcher = downloadAheadDispatcher;
        this.archiveResumeStore = archiveResumeStore;
        this.stateSaver = stateSaver;
        this.byteRangeSource = archiveByteRangeSource;
        ArchiveByteRangeStreamer archiveByteRangeStreamer2 = archiveByteRangeStreamer;
        this.byteRangeStreamer = archiveByteRangeStreamer2;
        this.livePathSafety = archiveLivePathSafety;
        this.directoryCreator = directoryCreator;
        ArchiveSelectivePackageInstaller archiveSelectivePackageInstaller = null;
        if (archiveByteRangeSource != null && archiveLivePathSafety != null) {
            archiveSelectivePackageInstaller = new ArchiveSelectivePackageInstaller(gameRoot, new RemoteZipIndexFetcher(archiveByteRangeSource, null, 2, null), new RemoteZipEntryRangeReader(archiveByteRangeSource, archiveByteRangeStreamer2 == null ? ArchiveManifestResolverKt.asBufferedStreamer(archiveByteRangeSource) : archiveByteRangeStreamer2, directoryCreator), archiveLivePathSafety, directoryCreator, new Function2() {
                @Override
                public final Object invoke(Object obj, Object obj2) {
                    return ArchivePackageUpdater.selectiveInstaller$lambda$0(ArchivePackageUpdater.this, (String) obj, (String) obj2);
                }
            });
        }
        this.selectiveInstaller = archiveSelectivePackageInstaller;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArchivePackageUpdater(java.io.File r24, java.io.File r25, java.io.File r26, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore r27, com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadClient r28, com.arizona.launcher.updater.archive.orchestrator.ArchiveVerifier r29, com.arizona.launcher.updater.archive.orchestrator.ArchiveExtractor r30, com.arizona.launcher.updater.archive.orchestrator.ArchiveCommitter r31, com.arizona.launcher.updater.archive.orchestrator.ArchiveRetirementClient r32, kotlin.jvm.functions.Function0 r33, boolean r34, com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy r35, com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy r36, kotlinx.coroutines.CoroutineDispatcher r37, com.arizona.launcher.updater.archive.download.ArchiveDownloadResumeStore r38, kotlin.jvm.functions.Function1 r39, com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeSource r40, com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamer r41, com.arizona.launcher.updater.archive.io.ArchiveLivePathSafety r42, com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
        /*
            r23 = this;
            r0 = r44
            r1 = r0 & 256(0x100, float:3.59E-43)
            r3 = r24
            r5 = r26
            if (r1 == 0) goto L10
            com.arizona.launcher.updater.archive.orchestrator.ArchiveRetirementClient r1 = com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdaterKt.access$archiveRetirementClient(r3, r5)
            r11 = r1
            goto L12
        L10:
            r11 = r32
        L12:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L1c
            com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater$1 r1 = com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r12 = r1
            goto L1e
        L1c:
            r12 = r33
        L1e:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L25
            r1 = 0
            r13 = r1
            goto L27
        L25:
            r13 = r34
        L27:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L31
            com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy$AssumeEnough r1 = com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy.AssumeEnough.INSTANCE
            com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy r1 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy) r1
            r14 = r1
            goto L33
        L31:
            r14 = r35
        L33:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L3d
            com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy$Disabled r1 = com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy.Disabled.INSTANCE
            com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy r1 = (com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy) r1
            r15 = r1
            goto L3f
        L3d:
            r15 = r36
        L3f:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L4a
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            r16 = r1
            goto L4c
        L4a:
            r16 = r37
        L4c:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            r2 = 0
            if (r1 == 0) goto L5c
            com.arizona.launcher.updater.archive.download.FileArchiveDownloadResumeStore r1 = new com.arizona.launcher.updater.archive.download.FileArchiveDownloadResumeStore
            r4 = 3
            r1.<init>(r2, r2, r4, r2)
            com.arizona.launcher.updater.archive.download.ArchiveDownloadResumeStore r1 = (com.arizona.launcher.updater.archive.download.ArchiveDownloadResumeStore) r1
            r17 = r1
            goto L5e
        L5c:
            r17 = r38
        L5e:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L70
            com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater$2 r1 = new com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater$2
            r6 = r27
            r1.<init>(r6)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r18 = r1
            goto L74
        L70:
            r6 = r27
            r18 = r39
        L74:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L7c
            r19 = r2
            goto L7e
        L7c:
            r19 = r40
        L7e:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L86
            r20 = r2
            goto L88
        L86:
            r20 = r41
        L88:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L90
            r21 = r2
            goto L92
        L90:
            r21 = r42
        L92:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L9e
            com.arizona.launcher.updater.archive.io.JvmArchiveDirectoryCreator r0 = com.arizona.launcher.updater.archive.io.JvmArchiveDirectoryCreator.INSTANCE
            com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator r0 = (com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator) r0
            r22 = r0
            goto La0
        L9e:
            r22 = r43
        La0:
            r2 = r23
            r4 = r25
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r31
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.<init>(java.io.File, java.io.File, java.io.File, com.arizona.launcher.updater.archive.state.DurableArchiveStateStore, com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadClient, com.arizona.launcher.updater.archive.orchestrator.ArchiveVerifier, com.arizona.launcher.updater.archive.orchestrator.ArchiveExtractor, com.arizona.launcher.updater.archive.orchestrator.ArchiveCommitter, com.arizona.launcher.updater.archive.orchestrator.ArchiveRetirementClient, kotlin.jvm.functions.Function0, boolean, com.arizona.launcher.updater.archive.orchestrator.ArchiveRuntimeCapacityPolicy, com.arizona.launcher.updater.archive.orchestrator.ArchiveDownloadAheadPolicy, kotlinx.coroutines.CoroutineDispatcher, com.arizona.launcher.updater.archive.download.ArchiveDownloadResumeStore, kotlin.jvm.functions.Function1, com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeSource, com.arizona.launcher.updater.archive.orchestrator.ArchiveByteRangeStreamer, com.arizona.launcher.updater.archive.io.ArchiveLivePathSafety, com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    static final class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    static final class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ArchiveUpdaterState, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, DurableArchiveStateStore.class, "save", "save(Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;)V", 0);
        }

        @Override
        public Unit invoke(ArchiveUpdaterState archiveUpdaterState) {
            invoke2(archiveUpdaterState);
            return Unit.INSTANCE;
        }

        public final void invoke2(ArchiveUpdaterState p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((DurableArchiveStateStore) this.receiver).save(p0);
        }
    }

    static final String selectiveInstaller$lambda$0(ArchivePackageUpdater archivePackageUpdater, String baseUrl, String packageUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(packageUrl, "packageUrl");
        return archivePackageUpdater.resolvePackageUrl(baseUrl, packageUrl);
    }

    public static Object execute$default(ArchivePackageUpdater archivePackageUpdater, ArchiveUpdatePlan archiveUpdatePlan, String str, ArchiveUpdaterListener archiveUpdaterListener, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            archiveUpdaterListener = ArchiveUpdaterListener.None.INSTANCE;
        }
        ArchiveUpdaterListener archiveUpdaterListener2 = archiveUpdaterListener;
        Map map2 = map;
        if ((i & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return archivePackageUpdater.execute(archiveUpdatePlan, str, archiveUpdaterListener2, map2, continuation);
    }

    public final Object execute(ArchiveUpdatePlan archiveUpdatePlan, String str, ArchiveUpdaterListener archiveUpdaterListener, Map<String, Long> map, Continuation<? super ArchiveUpdaterResult> continuation) {
        return SupervisorKt.supervisorScope(new ArchivePackageUpdater$execute$2(this, archiveUpdatePlan, str, archiveUpdaterListener, map, null), continuation);
    }

    public final java.lang.Object executeTransaction(kotlinx.coroutines.CoroutineScope r105, com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan r106, java.lang.String r107, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterListener r108, java.util.Map<java.lang.String, java.lang.Long> r109, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult> r110) {
        /*
            Method dump skipped, instructions count: 32704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.executeTransaction(kotlinx.coroutines.CoroutineScope, com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan, java.lang.String, com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterListener, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static ArchiveUpdaterResult.Failure executeTransaction$expandToWholeZip$default(LinkedHashMap linkedHashMap, Ref.LongRef longRef, Ref.LongRef longRef2, ArchiveUpdaterListener archiveUpdaterListener, ArchivePackage archivePackage, long j, int i, Object obj) {
        if ((i & 32) != 0) {
            j = 0;
        }
        return executeTransaction$expandToWholeZip(linkedHashMap, longRef, longRef2, archiveUpdaterListener, archivePackage, j);
    }

    private static final ArchiveUpdaterResult.Failure executeTransaction$expandToWholeZip(LinkedHashMap<String, Long> linkedHashMap, Ref.LongRef longRef, Ref.LongRef longRef2, ArchiveUpdaterListener archiveUpdaterListener, ArchivePackage archivePackage, long j) {
        Long l = linkedHashMap.get(archivePackage.getId());
        long longValue = l != null ? l.longValue() : 0L;
        long max = Math.max(longValue, archivePackage.getArchiveSize());
        linkedHashMap.put(archivePackage.getId(), Long.valueOf(max));
        long j2 = max - longValue;
        if (j2 > 0) {
            try {
                longRef.element = Math.addExact(longRef.element, j2);
            } catch (ArithmeticException unused) {
                return ArchivePackageUpdaterKt.failure$default(ArchiveUpdaterErrorCode.STATE_INVALID, archivePackage.getId(), "archive download total overflows Long", null, null, 24, null);
            }
        }
        if (j != 0) {
            longRef.element = Math.addExact(longRef.element, j);
        }
        if (longRef.element > longRef2.element) {
            archiveUpdaterListener.onRuntimeRequirementsChanged(longRef.element, null);
            longRef2.element = longRef.element;
        }
        return null;
    }

    static final Unit executeTransaction$lambda$9(ArchiveUpdaterListener archiveUpdaterListener, Ref.LongRef longRef, Ref.LongRef longRef2, long j) {
        archiveUpdaterListener.onDownloadProgress(RangesKt.coerceAtMost(longRef.element + j, longRef2.element), longRef2.element);
        return Unit.INSTANCE;
    }

    static ArchiveDownloadListener forwardingDownloadListener$default(ArchivePackageUpdater archivePackageUpdater, long j, long j2, ArchiveUpdaterListener archiveUpdaterListener, DownloadNetworkPhaseRelay downloadNetworkPhaseRelay, int i, Object obj) {
        ArchiveUpdaterListener archiveUpdaterListener2;
        DownloadNetworkPhaseRelay downloadNetworkPhaseRelay2;
        if ((i & 8) != 0) {
            archiveUpdaterListener2 = archiveUpdaterListener;
            downloadNetworkPhaseRelay2 = new DownloadNetworkPhaseRelay(archiveUpdaterListener2, false, 2, null);
        } else {
            archiveUpdaterListener2 = archiveUpdaterListener;
            downloadNetworkPhaseRelay2 = downloadNetworkPhaseRelay;
        }
        return archivePackageUpdater.forwardingDownloadListener(j, j2, archiveUpdaterListener2, downloadNetworkPhaseRelay2);
    }

    public final ArchiveDownloadListener forwardingDownloadListener(final long j, final long j2, final ArchiveUpdaterListener archiveUpdaterListener, final DownloadNetworkPhaseRelay downloadNetworkPhaseRelay) {
        return new ArchiveDownloadListener() {
            @Override
            public void onProgress(String packageId, long j3, long j4) {
                Intrinsics.checkNotNullParameter(packageId, "packageId");
                ArchivePackageUpdater.DownloadNetworkPhaseRelay.this.onProgress(packageId);
                archiveUpdaterListener.onDownloadProgress(RangesKt.coerceAtMost(j + j3, j2), j2);
            }

            @Override
            public void onRetry(String packageId, int i, long j3, DownloadFailureDetails failure) {
                Intrinsics.checkNotNullParameter(packageId, "packageId");
                Intrinsics.checkNotNullParameter(failure, "failure");
                archiveUpdaterListener.onRetry(packageId, i, j3, failure.getSubtypeSuffix());
            }

            @Override
            public void onWaitingForNetwork(String packageId, DownloadFailureDetails failure) {
                Intrinsics.checkNotNullParameter(packageId, "packageId");
                Intrinsics.checkNotNullParameter(failure, "failure");
                ArchivePackageUpdater.DownloadNetworkPhaseRelay.this.onWaitingForNetwork(packageId);
            }
        };
    }

    static ArchiveUpdaterResult.Failure downloadFailure$default(ArchivePackageUpdater archivePackageUpdater, String str, ArchivePackageDownloadResult.Failure failure, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return archivePackageUpdater.downloadFailure(str, failure, str2);
    }

    private final ArchiveUpdaterResult.Failure downloadFailure(String str, ArchivePackageDownloadResult.Failure failure, String str2) {
        ArchiveUpdaterErrorCode archiveUpdaterErrorCode;
        DownloadFailureDetails details = failure.getDetails();
        if (Intrinsics.areEqual(details != null ? details.getSubtypeSuffix() : null, "STORAGE")) {
            archiveUpdaterErrorCode = ArchiveUpdaterErrorCode.INSUFFICIENT_STORAGE;
        } else {
            archiveUpdaterErrorCode = ArchiveUpdaterErrorCode.DOWNLOAD_FAILED;
        }
        return new ArchiveUpdaterResult.Failure(archiveUpdaterErrorCode, str, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{failure.getCode().name(), str2}), StringUtils.PROCESS_POSTFIX_DELIMITER, null, null, 0, null, null, 62, null), failure.getCode(), failure.getDetails(), null, null, 96, null);
    }

    private final boolean isStorageFailure(ArchivePackageDownloadResult.Failure failure) {
        DownloadFailureDetails details = failure.getDetails();
        return Intrinsics.areEqual(details != null ? details.getSubtypeSuffix() : null, "STORAGE");
    }

    private final ArchiveUpdaterResult.Failure withCleanupDetail(ArchiveUpdaterResult.Failure failure, String str) {
        return str == null ? failure : ArchiveUpdaterResult.Failure.copy$default(failure, null, null, CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{failure.getDetail(), str}), StringUtils.PROCESS_POSTFIX_DELIMITER, null, null, 0, null, null, 62, null), null, null, null, null, 123, null);
    }

    private final PreparedState prepareState(ArchiveUpdatePlan archiveUpdatePlan) {
        ArchiveStateLoadResult load = this.stateStore.load();
        if (Intrinsics.areEqual(load, ArchiveStateLoadResult.Missing.INSTANCE)) {
            if (archiveUpdatePlan.getType() != ArchivePlanType.FULL_BOOTSTRAP) {
                return new PreparedState.Failed(ArchiveUpdaterErrorCode.STATE_MISSING);
            }
            ArchiveUpdaterState createInitialState = ArchiveStateAdapter.INSTANCE.createInitialState(archiveUpdatePlan.getRemoteManifest(), this.nowEpochMs.invoke().longValue());
            this.stateSaver.invoke(createInitialState);
            return new PreparedState.Ready(createInitialState);
        } else if (load instanceof ArchiveStateLoadResult.Corrupt) {
            return new PreparedState.Failed(ArchiveUpdaterErrorCode.STATE_CORRUPT);
        } else {
            if (!(load instanceof ArchiveStateLoadResult.Loaded)) {
                throw new NoWhenBranchMatchedException();
            }
            ArchiveUpdaterState state = ((ArchiveStateLoadResult.Loaded) load).getState();
            if (ArchiveStateAdapter.INSTANCE.identitiesMatch(state, archiveUpdatePlan.getRemoteManifest())) {
                if (!state.isInstallReady()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : state.getPackages()) {
                        if (((ArchivePackageJournalEntry) obj).getPhase() == ArchivePackagePhase.EXTRACTING) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList<ArchivePackageJournalEntry> arrayList2 = arrayList;
                    if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                        for (ArchivePackageJournalEntry archivePackageJournalEntry : arrayList2) {
                            if (!resetOwnedStaging(ArchivePackagePaths.INSTANCE.stagingRoot(this.workRoot, archivePackageJournalEntry.getIdentity()))) {
                                return new PreparedState.Failed(ArchiveUpdaterErrorCode.STAGING_RESET_FAILED);
                            }
                        }
                    }
                    this.stateSaver.invoke(state);
                }
                return new PreparedState.Ready(state);
            } else if (!state.isInstallReady()) {
                return new PreparedState.Failed(ArchiveUpdaterErrorCode.STATE_MANIFEST_MISMATCH);
            } else {
                if (archiveUpdatePlan.getType() != ArchivePlanType.FULL_UPDATE) {
                    return new PreparedState.Failed(ArchiveUpdaterErrorCode.STATE_MANIFEST_MISMATCH);
                }
                return prepareFullUpdate(state, archiveUpdatePlan);
            }
        }
    }

    private final PreparedState prepareFullUpdate(ArchiveUpdaterState archiveUpdaterState, ArchiveUpdatePlan archiveUpdatePlan) {
        int i;
        ArchiveOwnershipDiff archiveOwnershipDiff;
        ArrayList arrayList;
        int i2;
        ArchivePackageJournalEntry beginUpdate;
        long longValue = this.nowEpochMs.invoke().longValue();
        List<ArchivePackage> packages = archiveUpdatePlan.getRemoteManifest().getPackages();
        if (!(packages instanceof Collection) || !packages.isEmpty()) {
            for (ArchivePackage archivePackage : packages) {
                if (archivePackage.getEntries() == null) {
                    return new PreparedState.Failed(ArchiveUpdaterErrorCode.ENTRY_METADATA_MISSING);
                }
            }
        }
        try {
            ArchiveOwnershipDiffPlanner archiveOwnershipDiffPlanner = ArchiveOwnershipDiffPlanner.INSTANCE;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = archiveUpdaterState.getPackages().iterator();
            while (true) {
                i = 10;
                if (!it.hasNext()) {
                    break;
                }
                ArchivePackageJournalEntry archivePackageJournalEntry = (ArchivePackageJournalEntry) it.next();
                List<ArchivePackageFileRecord> files = archivePackageJournalEntry.getFiles();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
                for (ArchivePackageFileRecord archivePackageFileRecord : files) {
                    arrayList3.add(new ArchiveOwnedPath(archivePackageJournalEntry.getPackageId(), archivePackageFileRecord.getRelativePath()));
                }
                CollectionsKt.addAll(arrayList2, arrayList3);
            }
            ArrayList arrayList4 = arrayList2;
            ArrayList arrayList5 = new ArrayList();
            for (ArchivePackage archivePackage2 : archiveUpdatePlan.getRemoteManifest().getPackages()) {
                List<ArchiveEntryMetadata> entries = archivePackage2.getEntries();
                if (entries == null) {
                    entries = CollectionsKt.emptyList();
                }
                List<ArchiveEntryMetadata> list = entries;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (ArchiveEntryMetadata archiveEntryMetadata : list) {
                    arrayList6.add(new ArchiveOwnedPath(archivePackage2.getId(), archiveEntryMetadata.getTargetRelativePath()));
                }
                CollectionsKt.addAll(arrayList5, arrayList6);
            }
            ArchiveOwnershipDiff diff = archiveOwnershipDiffPlanner.diff(arrayList4, arrayList5);
            List<ArchivePackage> packages2 = archiveUpdatePlan.getRemoteManifest().getPackages();
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages2, 10));
            for (ArchivePackage archivePackage3 : packages2) {
                ArchivePackageIdentity archivePackageIdentity = new ArchivePackageIdentity(archivePackage3.getId(), archivePackage3.getArchiveSize(), archivePackage3.getCrc32());
                List<ArchiveEntryMetadata> entries2 = archivePackage3.getEntries();
                if (entries2 == null) {
                    entries2 = CollectionsKt.emptyList();
                }
                List<ArchiveEntryMetadata> list2 = entries2;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                for (ArchiveEntryMetadata archiveEntryMetadata2 : list2) {
                    arrayList8.add(new ArchivePackageFileRecord(archiveEntryMetadata2.getTargetRelativePath(), archiveEntryMetadata2.getSize(), archiveEntryMetadata2.getCrc32(), (String) null, 8, (DefaultConstructorMarker) null));
                }
                ArrayList arrayList9 = arrayList8;
                ArchivePackageJournalEntry packageById = archiveUpdaterState.packageById(archivePackage3.getId());
                if (packageById == null) {
                    archiveOwnershipDiff = diff;
                    arrayList = arrayList7;
                    i2 = i;
                    beginUpdate = new ArchivePackageJournalEntry(archivePackageIdentity, ArchivePackagePhase.PLANNED, 0L, (ArchivePackageIdentity) null, (List) null, arrayList9, (List) null, longValue, (String) null, 348, (DefaultConstructorMarker) null);
                } else {
                    archiveOwnershipDiff = diff;
                    arrayList = arrayList7;
                    i2 = i;
                    if (Intrinsics.areEqual(packageById.getIdentity(), archivePackageIdentity)) {
                        ArrayList arrayList10 = arrayList9;
                        if (arrayList10.isEmpty()) {
                            arrayList10 = packageById.getDesiredFiles();
                        }
                        beginUpdate = ArchivePackageJournalEntry.copy$default(packageById, null, null, 0L, null, null, arrayList10, null, 0L, null, 479, null);
                    } else {
                        beginUpdate = ArchivePhaseTransitions.INSTANCE.beginUpdate(packageById, archivePackageIdentity, arrayList9, ArchivePackagePhase.PLANNED, longValue);
                    }
                }
                arrayList.add(beginUpdate);
                i = i2;
                arrayList7 = arrayList;
                diff = archiveOwnershipDiff;
            }
            int i3 = i;
            ArrayList arrayList11 = arrayList7;
            String manifestId = ArchiveStateAdapter.INSTANCE.manifestId(archiveUpdatePlan.getRemoteManifest());
            String manifestVersion = archiveUpdatePlan.getRemoteManifest().getManifestVersion();
            int schemaVersion = archiveUpdatePlan.getRemoteManifest().getSchemaVersion();
            String wireName = archiveUpdatePlan.getRemoteManifest().getSelectedGpu().getWireName();
            List<ArchiveOwnedPath> retired = diff.getRetired();
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(retired, i3));
            for (ArchiveOwnedPath archiveOwnedPath : retired) {
                arrayList12.add(new ArchiveFileRetirementRecord(archiveOwnedPath.getPackageId(), archiveOwnedPath.getRelativePath()));
            }
            ArchiveUpdaterState copy$default = ArchiveUpdaterState.copy$default(archiveUpdaterState, 0, manifestId, manifestVersion, schemaVersion, wireName, arrayList11, arrayList12, false, longValue, 1, null);
            try {
                this.stateSaver.invoke(copy$default);
                this.stateSaver.invoke(copy$default);
                return new PreparedState.Ready(copy$default);
            } catch (IllegalStateException unused) {
                return new PreparedState.Failed(ArchiveUpdaterErrorCode.STATE_INVALID);
            }
        } catch (ArchiveOwnershipException unused2) {
            return new PreparedState.Failed(ArchiveUpdaterErrorCode.OWNERSHIP_INVALID);
        }
    }

    static ArchiveUpdaterState persistTransition$default(ArchivePackageUpdater archivePackageUpdater, ArchiveUpdaterState archiveUpdaterState, ArchivePackageJournalEntry archivePackageJournalEntry, ArchivePackagePhase archivePackagePhase, long j, List list, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            j = archivePackageJournalEntry.getBytesDownloaded();
        }
        return archivePackageUpdater.persistTransition(archiveUpdaterState, archivePackageJournalEntry, archivePackagePhase, j, (i & 16) != 0 ? archivePackageJournalEntry.getFiles() : list, (i & 32) != 0 ? null : str);
    }

    private final ArchiveUpdaterState persistTransition(ArchiveUpdaterState archiveUpdaterState, ArchivePackageJournalEntry archivePackageJournalEntry, ArchivePackagePhase archivePackagePhase, long j, List<ArchivePackageFileRecord> list, String str) {
        long longValue = this.nowEpochMs.invoke().longValue();
        ArchiveUpdaterState replacePackage = ArchiveStateAdapter.INSTANCE.replacePackage(archiveUpdaterState, ArchivePhaseTransitions.transition$default(ArchivePhaseTransitions.INSTANCE, archivePackageJournalEntry, archivePackagePhase, j, null, list, null, null, longValue, str, 104, null), longValue);
        this.stateSaver.invoke(replacePackage);
        return replacePackage;
    }

    private final String resolvePackageUrl(String str, String str2) {
        return ArchivePackageUrlResolver.INSTANCE.resolve(str, str2, this.allowInsecureLoopback);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean matchesPublishedEntries(java.util.List<com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord> r9, java.util.List<com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata> r10) {
        /*
            r8 = this;
            r8 = 1
            if (r10 != 0) goto L4
            return r8
        L4:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r0 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r1)
            r2 = 16
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>(r1)
            java.util.Map r3 = (java.util.Map) r3
            java.util.Iterator r9 = r9.iterator()
        L21:
            boolean r1 = r9.hasNext()
            java.lang.String r4 = "toLowerCase(...)"
            java.lang.String r5 = "ROOT"
            if (r1 == 0) goto L47
            java.lang.Object r1 = r9.next()
            r6 = r1
            com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord r6 = (com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord) r6
            java.lang.String r6 = r6.getRelativePath()
            java.util.Locale r7 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)
            java.lang.String r5 = r6.toLowerCase(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            r3.put(r5, r1)
            goto L21
        L47:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            int r9 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, r0)
            int r9 = kotlin.collections.MapsKt.mapCapacity(r9)
            int r9 = kotlin.ranges.RangesKt.coerceAtLeast(r9, r2)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r9)
            java.util.Map r0 = (java.util.Map) r0
            java.util.Iterator r9 = r10.iterator()
        L60:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L81
            java.lang.Object r10 = r9.next()
            r1 = r10
            com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata r1 = (com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata) r1
            java.lang.String r1 = r1.getTargetRelativePath()
            java.util.Locale r2 = java.util.Locale.ROOT
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            r0.put(r1, r10)
            goto L60
        L81:
            java.util.Set r9 = r3.keySet()
            java.util.Set r10 = r0.keySet()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            r10 = 0
            if (r9 != 0) goto L91
            return r10
        L91:
            boolean r9 = r3.isEmpty()
            if (r9 == 0) goto L98
            return r8
        L98:
            java.util.Set r9 = r3.entrySet()
            java.util.Iterator r9 = r9.iterator()
        La0:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto Lda
            java.lang.Object r1 = r9.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord r1 = (com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord) r1
            java.lang.Object r2 = r0.get(r2)
            com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata r2 = (com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata) r2
            if (r2 == 0) goto Ld9
            long r3 = r2.getSize()
            long r5 = r1.getSize()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto Ld9
            long r2 = r2.getCrc32()
            long r4 = r1.getCrc32()
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto Ld9
            goto La0
        Ld9:
            return r10
        Lda:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.matchesPublishedEntries(java.util.List, java.util.List):boolean");
    }

    private final boolean requiresArchiveRedownload(SafeZipExtractionErrorCode safeZipExtractionErrorCode) {
        switch (WhenMappings.$EnumSwitchMapping$1[safeZipExtractionErrorCode.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return true;
            default:
                return false;
        }
    }

    private final boolean canRetryEvictedCacheImmediately(SafeZipExtractionErrorCode safeZipExtractionErrorCode) {
        int i = WhenMappings.$EnumSwitchMapping$1[safeZipExtractionErrorCode.ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object discardDisposableDownloadsAfterStorageFailure(com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.DownloadAheadSlot r23, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState r24, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.StoragePressureCleanup> r25) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.discardDisposableDownloadsAfterStorageFailure(com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater$DownloadAheadSlot, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean resetOwnedStaging(File file) {
        try {
            if (file.exists()) {
                File canonicalFile = this.workRoot.getCanonicalFile();
                File canonicalFile2 = file.getCanonicalFile();
                String path = canonicalFile2.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                String path2 = canonicalFile.getPath();
                if (StringsKt.startsWith$default(path, path2 + File.separator, false, 2, (Object) null)) {
                    Intrinsics.checkNotNull(canonicalFile2);
                    deleteOwnedNode(canonicalFile2, canonicalFile2);
                    return true;
                }
                return false;
            }
            return true;
        } catch (IOException | SecurityException unused) {
            return false;
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean hasCompleteExtractedStaging(java.io.File r8, java.util.List<com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord> r9) {
        /*
            r7 = this;
            r7 = 0
            boolean r0 = r8.isDirectory()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L7d
            boolean r0 = r9.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto Le
            goto L7d
        Le:
            java.io.File r8 = r8.getCanonicalFile()     // Catch: java.lang.Throwable -> L7d
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r9 instanceof java.util.Collection     // Catch: java.lang.Throwable -> L7d
            r1 = 1
            if (r0 == 0) goto L23
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L23
            return r1
        L23:
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L7d
        L27:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> L7d
            com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord r0 = (com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord) r0     // Catch: java.lang.Throwable -> L7d
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = r0.getRelativePath()     // Catch: java.lang.Throwable -> L7d
            r2.<init>(r8, r3)     // Catch: java.lang.Throwable -> L7d
            java.io.File r2 = r2.getCanonicalFile()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r3 = r2.getPath()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r4 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r4 = r8.getPath()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r5 = java.io.File.separator     // Catch: java.lang.Throwable -> L7d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7d
            r6.<init>()     // Catch: java.lang.Throwable -> L7d
            java.lang.StringBuilder r4 = r6.append(r4)     // Catch: java.lang.Throwable -> L7d
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L7d
            r5 = 2
            r6 = 0
            boolean r3 = kotlin.text.StringsKt.startsWith$default(r3, r4, r7, r5, r6)     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L7b
            boolean r3 = r2.isFile()     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L7b
            long r2 = r2.length()     // Catch: java.lang.Throwable -> L7d
            long r4 = r0.getSize()     // Catch: java.lang.Throwable -> L7d
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L7b
            goto L27
        L7b:
            return r7
        L7c:
            return r1
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchivePackageUpdater.hasCompleteExtractedStaging(java.io.File, java.util.List):boolean");
    }

    private final CommittedPackageCheck verifyCommittedPackageAndCleanup(String str, File file, File file2, List<ArchivePackageFileRecord> list) {
        ArchivePackageCommitResult commit = this.committer.commit(str, file2, list);
        if (!(commit instanceof ArchivePackageCommitResult.Success)) {
            if (!(commit instanceof ArchivePackageCommitResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            ArchivePackageCommitResult.Failure failure = (ArchivePackageCommitResult.Failure) commit;
            if (failure.getCode() == ArchivePackageCommitErrorCode.NO_SPACE_LEFT) {
                return new CommittedPackageCheck.Failed(ArchivePackageUpdaterKt.failure$default(ArchiveUpdaterErrorCode.INSUFFICIENT_STORAGE, str, failure.getCode().name(), null, null, 24, null));
            }
            if (failure.getCode() == ArchivePackageCommitErrorCode.SOURCE_MISSING) {
                return CommittedPackageCheck.PayloadMismatch.INSTANCE;
            }
            return new CommittedPackageCheck.Failed(ArchivePackageUpdaterKt.failure$default(ArchiveUpdaterErrorCode.COMMIT_FAILED, str, failure.getCode().name(), null, null, 24, null));
        } else if (cleanupCommittedArtifacts(file, file2)) {
            return CommittedPackageCheck.Success.INSTANCE;
        } else {
            return new CommittedPackageCheck.Failed(ArchivePackageUpdaterKt.failure$default(ArchiveUpdaterErrorCode.ARTIFACT_CLEANUP_FAILED, str, null, null, null, 28, null));
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck;", "", "Success", "PayloadMismatch", "Failed", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$PayloadMismatch;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$Success;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface CommittedPackageCheck {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$Success;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Success implements CommittedPackageCheck {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Success) {
                    Success success = (Success) obj;
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return -1643214006;
            }

            public String toString() {
                return "Success";
            }

            private Success() {
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$PayloadMismatch;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class PayloadMismatch implements CommittedPackageCheck {
            public static final int $stable = 0;
            public static final PayloadMismatch INSTANCE = new PayloadMismatch();

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof PayloadMismatch) {
                    PayloadMismatch payloadMismatch = (PayloadMismatch) obj;
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return 1963818435;
            }

            public String toString() {
                return "PayloadMismatch";
            }

            private PayloadMismatch() {
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedPackageCheck;", FishCuttingProtocol.RESULT_FAILURE, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;)V", "getFailure", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Failed implements CommittedPackageCheck {
            public static final int $stable = DownloadFailureDetails.$stable;
            private final ArchiveUpdaterResult.Failure failure;

            public static Failed copy$default(Failed failed, ArchiveUpdaterResult.Failure failure, int i, Object obj) {
                if ((i & 1) != 0) {
                    failure = failed.failure;
                }
                return failed.copy(failure);
            }

            public final ArchiveUpdaterResult.Failure component1() {
                return this.failure;
            }

            public final Failed copy(ArchiveUpdaterResult.Failure failure) {
                Intrinsics.checkNotNullParameter(failure, "failure");
                return new Failed(failure);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failed) && Intrinsics.areEqual(this.failure, ((Failed) obj).failure);
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            public String toString() {
                return "Failed(failure=" + this.failure + ")";
            }

            public Failed(ArchiveUpdaterResult.Failure failure) {
                Intrinsics.checkNotNullParameter(failure, "failure");
                this.failure = failure;
            }

            public final ArchiveUpdaterResult.Failure getFailure() {
                return this.failure;
            }
        }
    }

    private final boolean cleanupCommittedArtifacts(File file, File file2) {
        return deleteArchiveForRedownload(file) && resetOwnedStaging(file2);
    }

    private final boolean deleteArchiveForRedownload(File file) {
        try {
            if (file.exists() && !file.delete() && file.exists()) {
                return false;
            }
            this.archiveResumeStore.delete(file);
            return true;
        } catch (IOException | SecurityException unused) {
            return false;
        }
    }

    private final ArchiveUpdaterResult.Failure cleanupRetirementTrashIfPresent(ArchiveUpdaterState archiveUpdaterState) {
        String transactionId = ArchiveStateAdapter.INSTANCE.transactionId(archiveUpdaterState.getManifestId());
        if (new File(this.workRoot, "transactions/" + transactionId + "/retired").exists()) {
            ArchiveTrashCleanupResult cleanup = this.retirementClient.cleanup(transactionId);
            if (cleanup instanceof ArchiveTrashCleanupResult.Success) {
                return null;
            }
            if (!(cleanup instanceof ArchiveTrashCleanupResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            return ArchivePackageUpdaterKt.failure$default(ArchiveUpdaterErrorCode.RETIREMENT_CLEANUP_FAILED, null, null, null, null, 30, null);
        }
        return null;
    }

    private final void deleteOwnedNode(File file, File file2) {
        File canonicalFile = file.getCanonicalFile();
        if (!Intrinsics.areEqual(canonicalFile, file2)) {
            String path = canonicalFile.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt.startsWith$default(path, file2.getPath() + File.separator, false, 2, (Object) null)) {
                throw new IOException("Refusing to follow staging path outside deletion root");
            }
        }
        if (canonicalFile.isDirectory()) {
            File[] listFiles = canonicalFile.listFiles();
            if (listFiles == null) {
                throw new IOException("Unable to list staging directory");
            }
            for (File file3 : listFiles) {
                Intrinsics.checkNotNull(file3);
                deleteOwnedNode(file3, file2);
            }
        }
        if (canonicalFile.exists() && !canonicalFile.delete()) {
            throw new IOException("Unable to delete staging path");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState;", "", "Ready", "Failed", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState$Ready;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private interface PreparedState {

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState$Ready;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "<init>", "(Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;)V", "getState", "()Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Ready implements PreparedState {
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

            public final Ready copy(ArchiveUpdaterState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                return new Ready(state);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Ready) && Intrinsics.areEqual(this.state, ((Ready) obj).state);
            }

            public int hashCode() {
                return this.state.hashCode();
            }

            public String toString() {
                return "Ready(state=" + this.state + ")";
            }

            public Ready(ArchiveUpdaterState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                this.state = state;
            }

            public final ArchiveUpdaterState getState() {
                return this.state;
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState$Failed;", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$PreparedState;", "code", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterErrorCode;", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterErrorCode;)V", "getCode", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterErrorCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class Failed implements PreparedState {
            public static final int $stable = 0;
            private final ArchiveUpdaterErrorCode code;

            public static Failed copy$default(Failed failed, ArchiveUpdaterErrorCode archiveUpdaterErrorCode, int i, Object obj) {
                if ((i & 1) != 0) {
                    archiveUpdaterErrorCode = failed.code;
                }
                return failed.copy(archiveUpdaterErrorCode);
            }

            public final ArchiveUpdaterErrorCode component1() {
                return this.code;
            }

            public final Failed copy(ArchiveUpdaterErrorCode code) {
                Intrinsics.checkNotNullParameter(code, "code");
                return new Failed(code);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Failed) && this.code == ((Failed) obj).code;
            }

            public int hashCode() {
                return this.code.hashCode();
            }

            public String toString() {
                return "Failed(code=" + this.code + ")";
            }

            public Failed(ArchiveUpdaterErrorCode code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.code = code;
            }

            public final ArchiveUpdaterErrorCode getCode() {
                return this.code;
            }
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$Companion;", "", "<init>", "()V", "create", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater;", "context", "Landroid/content/Context;", "retryEnabled", "", "storageRoots", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterStorageRoots;", "storageScope", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterStorageScope;", ArchivePackageUpdater.DISCARDED_AFTER_INSUFFICIENT_STORAGE, "", ArchivePackageUpdater.STAGING_CLEANUP_FAILED, ArchivePackageUpdater.COMMITTED_ARTIFACT_CLEANUP_FAILED, ArchivePackageUpdater.STATE_SAVE_NO_SPACE_LEFT, ArchivePackageUpdater.DOWNLOAD_ARTIFACT_CLEANUP_FAILED, ArchivePackageUpdater.DOWNLOAD_STATE_SAVE_FAILED, ArchivePackageUpdater.RECOVERY_STATE_SAVE_FAILED, ArchivePackageUpdater.STAGING_INCOMPLETE_AFTER_EXTRACTION, ArchivePackageUpdater.INTERRUPTED_SELECTIVE_INSTALL, "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static ArchivePackageUpdater create$default(Companion companion, Context context, boolean z, ArchiveUpdaterStorageRoots archiveUpdaterStorageRoots, ArchiveUpdaterStorageScope archiveUpdaterStorageScope, int i, Object obj) {
            if ((i & 4) != 0) {
                archiveUpdaterStorageRoots = null;
            }
            if ((i & 8) != 0) {
                archiveUpdaterStorageScope = ArchiveUpdaterStorageScope.BASE;
            }
            return companion.create(context, z, archiveUpdaterStorageRoots, archiveUpdaterStorageScope);
        }

        public final ArchivePackageUpdater create(Context context, boolean z, ArchiveUpdaterStorageRoots archiveUpdaterStorageRoots, ArchiveUpdaterStorageScope storageScope) {
            ArchiveUpdaterStorageRoots archiveUpdaterStorageRoots2;
            ArchivePackageUpdater$Companion$create$committer$1 archivePackageUpdater$Companion$create$committer$1;
            ArchiveRetirementClient archiveRetirementClient;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(storageScope, "storageScope");
            if (archiveUpdaterStorageRoots == null) {
                archiveUpdaterStorageRoots2 = ArchiveDownloadRootResolver.Companion.getProcess().resolve(context, storageScope);
                if (archiveUpdaterStorageRoots2 == null) {
                    return null;
                }
            } else {
                archiveUpdaterStorageRoots2 = archiveUpdaterStorageRoots;
            }
            File gameRoot = archiveUpdaterStorageRoots2.getGameRoot();
            File downloadRoot = archiveUpdaterStorageRoots2.getDownloadRoot();
            File workRoot = archiveUpdaterStorageRoots2.getWorkRoot();
            DurableArchiveStateStore forAndroid = DurableArchiveStateStore.Companion.forAndroid(archiveUpdaterStorageRoots2.getStateRoot());
            FileArchiveDownloadResumeStore forAndroid2 = FileArchiveDownloadResumeStore.Companion.forAndroid();
            AndroidArchiveNetworkMonitor androidArchiveNetworkMonitor = new AndroidArchiveNetworkMonitor(context);
            AndroidArchiveNetworkMonitor androidArchiveNetworkMonitor2 = androidArchiveNetworkMonitor;
            OkHttpArchiveByteRangeSource okHttpArchiveByteRangeSource = new OkHttpArchiveByteRangeSource(new DownloadRetryPolicy(new DownloadRetryConfig(z, 0, 0L, 0L, 14, null), null, 2, null), androidArchiveNetworkMonitor2, null, null, false, 0L, 44, null);
            FileArchiveDownloadResumeStore fileArchiveDownloadResumeStore = forAndroid2;
            ArchivePackageDownloader archivePackageDownloader = new ArchivePackageDownloader(new DownloadRetryPolicy(new DownloadRetryConfig(z, 0, 0L, 0L, 14, null), null, 2, null), androidArchiveNetworkMonitor2, 0L, null, false, fileArchiveDownloadResumeStore, null, 0L, AndroidArchiveDirectoryCreator.INSTANCE, ComposerKt.providerMapsKey, null);
            AndroidArchiveDirectoryCreator androidArchiveDirectoryCreator = AndroidArchiveDirectoryCreator.INSTANCE;
            if (FlavorUtilKt.isDebug() || FlavorUtilKt.isStaging()) {
                archivePackageUpdater$Companion$create$committer$1 = new ArchivePackageUpdater$Companion$create$committer$1(AndroidArchiveLivePayloadAccess.INSTANCE);
            } else {
                archivePackageUpdater$Companion$create$committer$1 = new Function2() {
                    @Override
                    public final Object invoke(Object obj, Object obj2) {
                        return ArchivePackageUpdater.Companion.create$lambda$0((File) obj, (File) obj2);
                    }
                };
            }
            ArchivePackageCommitter archivePackageCommitter = new ArchivePackageCommitter(gameRoot, workRoot, null, null, androidArchiveDirectoryCreator, archivePackageUpdater$Companion$create$committer$1, 12, null);
            final SafeZipLimits safeZipLimits = new SafeZipLimits(0, 0L, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 15, null);
            ArchiveExtractor archiveExtractor = new ArchiveExtractor() {
                @Override
                public final SafeZipExtractionResult extract(File file, File file2, long j) {
                    return ArchivePackageUpdater.Companion.create$lambda$1(SafeZipLimits.this, file, file2, j);
                }
            };
            ArchivePackageUpdater$Companion$create$4 archivePackageUpdater$Companion$create$4 = new ArchivePackageUpdater$Companion$create$4(archivePackageCommitter);
            archiveRetirementClient = ArchivePackageUpdaterKt.archiveRetirementClient(gameRoot, workRoot);
            AndroidArchiveRuntimeCapacityPolicy androidArchiveRuntimeCapacityPolicy = new AndroidArchiveRuntimeCapacityPolicy(gameRoot, downloadRoot);
            return new ArchivePackageUpdater(gameRoot, downloadRoot, workRoot, forAndroid, new ArchivePackageUpdater$Companion$create$1(archivePackageDownloader), new ArchivePackageUpdater$Companion$create$2(WholeFileCrc32Verifier.INSTANCE), archiveExtractor, archivePackageUpdater$Companion$create$4, archiveRetirementClient, null, false, androidArchiveRuntimeCapacityPolicy, new AndroidArchiveDownloadAheadPolicy(gameRoot, downloadRoot), null, fileArchiveDownloadResumeStore, null, okHttpArchiveByteRangeSource, okHttpArchiveByteRangeSource.asStreamer(), ArchiveLivePathSafety.Companion.forAndroid(), AndroidArchiveDirectoryCreator.INSTANCE, 41472, null);
        }

        static final Unit create$lambda$0(File file, File file2) {
            Intrinsics.checkNotNullParameter(file, "<unused var>");
            Intrinsics.checkNotNullParameter(file2, "<unused var>");
            return Unit.INSTANCE;
        }

        static final SafeZipExtractionResult create$lambda$1(SafeZipLimits safeZipLimits, File archive, File stagingRoot, long j) {
            Intrinsics.checkNotNullParameter(archive, "archive");
            Intrinsics.checkNotNullParameter(stagingRoot, "stagingRoot");
            return new SafeZipExtractor(SafeZipLimits.copy$default(safeZipLimits, 0, Math.min(safeZipLimits.getMaxEntryUncompressedBytes(), j), j, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 9, null), null, AndroidArchiveDirectoryCreator.INSTANCE, 2, null).extract(archive, stagingRoot);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadAheadSlot;", "", "packageId", "", "result", "Lkotlinx/coroutines/Deferred;", "Lcom/arizona/launcher/updater/archive/download/ArchivePackageDownloadResult;", "networkPhaseRelay", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadNetworkPhaseRelay;", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/Deferred;Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadNetworkPhaseRelay;)V", "getPackageId", "()Ljava/lang/String;", "getResult", "()Lkotlinx/coroutines/Deferred;", "getNetworkPhaseRelay", "()Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadNetworkPhaseRelay;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class DownloadAheadSlot {
        private final DownloadNetworkPhaseRelay networkPhaseRelay;
        private final String packageId;
        private final Deferred<ArchivePackageDownloadResult> result;

        public static DownloadAheadSlot copy$default(DownloadAheadSlot downloadAheadSlot, String str, Deferred deferred, DownloadNetworkPhaseRelay downloadNetworkPhaseRelay, int i, Object obj) {
            if ((i & 1) != 0) {
                str = downloadAheadSlot.packageId;
            }
            if ((i & 2) != 0) {
                deferred = downloadAheadSlot.result;
            }
            if ((i & 4) != 0) {
                downloadNetworkPhaseRelay = downloadAheadSlot.networkPhaseRelay;
            }
            return downloadAheadSlot.copy(str, deferred, downloadNetworkPhaseRelay);
        }

        public final String component1() {
            return this.packageId;
        }

        public final Deferred<ArchivePackageDownloadResult> component2() {
            return this.result;
        }

        public final DownloadNetworkPhaseRelay component3() {
            return this.networkPhaseRelay;
        }

        public final DownloadAheadSlot copy(String packageId, Deferred<? extends ArchivePackageDownloadResult> result, DownloadNetworkPhaseRelay networkPhaseRelay) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(networkPhaseRelay, "networkPhaseRelay");
            return new DownloadAheadSlot(packageId, result, networkPhaseRelay);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadAheadSlot) {
                DownloadAheadSlot downloadAheadSlot = (DownloadAheadSlot) obj;
                return Intrinsics.areEqual(this.packageId, downloadAheadSlot.packageId) && Intrinsics.areEqual(this.result, downloadAheadSlot.result) && Intrinsics.areEqual(this.networkPhaseRelay, downloadAheadSlot.networkPhaseRelay);
            }
            return false;
        }

        public int hashCode() {
            return (((this.packageId.hashCode() * 31) + this.result.hashCode()) * 31) + this.networkPhaseRelay.hashCode();
        }

        public String toString() {
            String str = this.packageId;
            Deferred<ArchivePackageDownloadResult> deferred = this.result;
            return "DownloadAheadSlot(packageId=" + str + ", result=" + deferred + ", networkPhaseRelay=" + this.networkPhaseRelay + ")";
        }

        public DownloadAheadSlot(String packageId, Deferred<? extends ArchivePackageDownloadResult> result, DownloadNetworkPhaseRelay networkPhaseRelay) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(networkPhaseRelay, "networkPhaseRelay");
            this.packageId = packageId;
            this.result = result;
            this.networkPhaseRelay = networkPhaseRelay;
        }

        public final String getPackageId() {
            return this.packageId;
        }

        public final Deferred<ArchivePackageDownloadResult> getResult() {
            return this.result;
        }

        public final DownloadNetworkPhaseRelay getNetworkPhaseRelay() {
            return this.networkPhaseRelay;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$StoragePressureCleanup;", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", UpdateServiceContract.BundleKey.DETAIL, "", "<init>", "(Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;Ljava/lang/String;)V", "getState", "()Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "getDetail", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class StoragePressureCleanup {
        private final String detail;
        private final ArchiveUpdaterState state;

        public static StoragePressureCleanup copy$default(StoragePressureCleanup storagePressureCleanup, ArchiveUpdaterState archiveUpdaterState, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                archiveUpdaterState = storagePressureCleanup.state;
            }
            if ((i & 2) != 0) {
                str = storagePressureCleanup.detail;
            }
            return storagePressureCleanup.copy(archiveUpdaterState, str);
        }

        public final ArchiveUpdaterState component1() {
            return this.state;
        }

        public final String component2() {
            return this.detail;
        }

        public final StoragePressureCleanup copy(ArchiveUpdaterState state, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new StoragePressureCleanup(state, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StoragePressureCleanup) {
                StoragePressureCleanup storagePressureCleanup = (StoragePressureCleanup) obj;
                return Intrinsics.areEqual(this.state, storagePressureCleanup.state) && Intrinsics.areEqual(this.detail, storagePressureCleanup.detail);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.state.hashCode() * 31;
            String str = this.detail;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            ArchiveUpdaterState archiveUpdaterState = this.state;
            return "StoragePressureCleanup(state=" + archiveUpdaterState + ", detail=" + this.detail + ")";
        }

        public StoragePressureCleanup(ArchiveUpdaterState state, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.detail = str;
        }

        public StoragePressureCleanup(ArchiveUpdaterState archiveUpdaterState, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(archiveUpdaterState, (i & 2) != 0 ? null : str);
        }

        public final ArchiveUpdaterState getState() {
            return this.state;
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$CommittedArtifacts;", "", "archiveFile", "Ljava/io/File;", "stagingRoot", "<init>", "(Ljava/io/File;Ljava/io/File;)V", "getArchiveFile", "()Ljava/io/File;", "getStagingRoot", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class CommittedArtifacts {
        private final File archiveFile;
        private final File stagingRoot;

        public static CommittedArtifacts copy$default(CommittedArtifacts committedArtifacts, File file, File file2, int i, Object obj) {
            if ((i & 1) != 0) {
                file = committedArtifacts.archiveFile;
            }
            if ((i & 2) != 0) {
                file2 = committedArtifacts.stagingRoot;
            }
            return committedArtifacts.copy(file, file2);
        }

        public final File component1() {
            return this.archiveFile;
        }

        public final File component2() {
            return this.stagingRoot;
        }

        public final CommittedArtifacts copy(File archiveFile, File stagingRoot) {
            Intrinsics.checkNotNullParameter(archiveFile, "archiveFile");
            Intrinsics.checkNotNullParameter(stagingRoot, "stagingRoot");
            return new CommittedArtifacts(archiveFile, stagingRoot);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof CommittedArtifacts) {
                CommittedArtifacts committedArtifacts = (CommittedArtifacts) obj;
                return Intrinsics.areEqual(this.archiveFile, committedArtifacts.archiveFile) && Intrinsics.areEqual(this.stagingRoot, committedArtifacts.stagingRoot);
            }
            return false;
        }

        public int hashCode() {
            return (this.archiveFile.hashCode() * 31) + this.stagingRoot.hashCode();
        }

        public String toString() {
            File file = this.archiveFile;
            return "CommittedArtifacts(archiveFile=" + file + ", stagingRoot=" + this.stagingRoot + ")";
        }

        public CommittedArtifacts(File archiveFile, File stagingRoot) {
            Intrinsics.checkNotNullParameter(archiveFile, "archiveFile");
            Intrinsics.checkNotNullParameter(stagingRoot, "stagingRoot");
            this.archiveFile = archiveFile;
            this.stagingRoot = stagingRoot;
        }

        public final File getArchiveFile() {
            return this.archiveFile;
        }

        public final File getStagingRoot() {
            return this.stagingRoot;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchivePackageUpdater$DownloadNetworkPhaseRelay;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;", "reportingEnabled", "", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterListener;Z)V", "waitingForNetwork", "onProgress", "", "packageId", "", "onWaitingForNetwork", "promote", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class DownloadNetworkPhaseRelay {
        private final ArchiveUpdaterListener listener;
        private boolean reportingEnabled;
        private boolean waitingForNetwork;

        public DownloadNetworkPhaseRelay(ArchiveUpdaterListener listener, boolean z) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
            this.reportingEnabled = z;
        }

        public DownloadNetworkPhaseRelay(ArchiveUpdaterListener archiveUpdaterListener, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(archiveUpdaterListener, (i & 2) != 0 ? true : z);
        }

        public final synchronized void onProgress(String packageId) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            if (this.waitingForNetwork) {
                this.waitingForNetwork = false;
                if (this.reportingEnabled) {
                    this.listener.onPhase(ArchiveInstallerPhase.DOWNLOADING, packageId);
                }
            }
        }

        public final synchronized void onWaitingForNetwork(String packageId) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            this.waitingForNetwork = true;
            if (this.reportingEnabled) {
                this.listener.onPhase(ArchiveInstallerPhase.WAITING_FOR_NETWORK, packageId);
            }
        }

        public final synchronized void promote(String packageId) {
            ArchiveInstallerPhase archiveInstallerPhase;
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            this.reportingEnabled = true;
            ArchiveUpdaterListener archiveUpdaterListener = this.listener;
            if (this.waitingForNetwork) {
                archiveInstallerPhase = ArchiveInstallerPhase.WAITING_FOR_NETWORK;
            } else {
                archiveInstallerPhase = ArchiveInstallerPhase.DOWNLOADING;
            }
            archiveUpdaterListener.onPhase(archiveInstallerPhase, packageId);
        }
    }
}
