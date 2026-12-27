package com.arizona.launcher.updater.archive.orchestrator;

import android.content.Context;
import com.arizona.launcher.DownloadRetryConfig;
import com.arizona.launcher.DownloadRetryPolicy;
import com.arizona.launcher.updater.archive.download.AndroidArchiveNetworkMonitor;
import com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor;
import com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata;
import com.arizona.launcher.updater.archive.model.ArchivePackage;
import com.arizona.launcher.updater.archive.model.ArchivePackageType;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestCandidate;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolutionResult;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveRangeRetryListener;
import com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult;
import com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord;
import com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry;
import com.arizona.launcher.updater.archive.state.ArchiveUpdaterState;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 *2\u00020\u0001:\u0001*B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012J(\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010$\u001a\u00020%H\u0002J\u001c\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0014\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010(\u001a\u0004\u0018\u00010%*\b\u0012\u0004\u0012\u00020)0\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolver;", "", "packageIndexSource", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexSource;", "indexFetchConcurrency", "", "indexReadTimeoutMs", "", "<init>", "(Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexSource;IJ)V", "resolve", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolutionResult;", "candidate", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestCandidate;", "serverBaseUrl", "", "loadedState", "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestCandidate;Ljava/lang/String;Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveOriginalTz", "descriptor", "Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchiveManifestDescriptor;", "(Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchiveManifestDescriptor;Ljava/lang/String;Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveOriginalTzIndexes", "variantCoverageFailure", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolutionResult$Failure;", "installed", "", "Lcom/arizona/launcher/updater/archive/model/ArchivePackage;", "inactiveVariants", "readRemoteIndex", "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndexResult;", "packageDescriptor", "Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;", "(Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolvedPackage", FirebaseAnalytics.Param.INDEX, "Lcom/arizona/launcher/updater/archive/orchestrator/OriginalTzArchivePackageIndex;", "reusableIndex", RemoteConfigConstants.ResponseFieldKey.STATE, "toPackageIndexOrNull", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageFileRecord;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveManifestResolver {
    public static final int INDEX_FETCH_CONCURRENCY = 6;
    public static final long INDEX_HTTP_CALL_TIMEOUT_SECONDS = 30;
    public static final long INDEX_READ_TIMEOUT_MS = 60000;
    private final int indexFetchConcurrency;
    private final long indexReadTimeoutMs;
    private final OriginalTzArchivePackageIndexSource packageIndexSource;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ArchiveManifestResolver() {
        this(null, 0, 0L, 7, null);
    }

    public ArchiveManifestResolver(OriginalTzArchivePackageIndexSource packageIndexSource, int i, long j) {
        Intrinsics.checkNotNullParameter(packageIndexSource, "packageIndexSource");
        this.packageIndexSource = packageIndexSource;
        this.indexFetchConcurrency = i;
        this.indexReadTimeoutMs = j;
    }

    public ArchiveManifestResolver(AnonymousClass1 anonymousClass1, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new OriginalTzArchivePackageIndexSource() {
            @Override
            public final Object read(OriginalTzArchivePackageDescriptor originalTzArchivePackageDescriptor, String str, Continuation<? super OriginalTzArchivePackageIndexResult> continuation) {
                return new OriginalTzArchivePackageIndexResult.Failure(ArchiveManifestResolutionErrorCode.REMOTE_INDEX_UNAVAILABLE, "original-TZ package index source is not configured");
            }
        } : anonymousClass1, (i2 & 2) != 0 ? 6 : i, (i2 & 4) != 0 ? 60000L : j);
    }

    public final Object resolve(ArchiveManifestCandidate archiveManifestCandidate, String str, ArchiveUpdaterState archiveUpdaterState, Continuation<? super ArchiveManifestResolutionResult> continuation) {
        if (archiveManifestCandidate instanceof ArchiveManifestCandidate.Resolved) {
            return new ArchiveManifestResolutionResult.Success(((ArchiveManifestCandidate.Resolved) archiveManifestCandidate).getManifest());
        }
        if (!(archiveManifestCandidate instanceof ArchiveManifestCandidate.OriginalTz)) {
            throw new NoWhenBranchMatchedException();
        }
        return resolveOriginalTz(((ArchiveManifestCandidate.OriginalTz) archiveManifestCandidate).getDescriptor(), str, archiveUpdaterState, continuation);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveOriginalTz(com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor r10, java.lang.String r11, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState r12, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolutionResult> r13) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver.resolveOriginalTz(com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor, java.lang.String, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveOriginalTzIndexes(com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor r12, java.lang.String r13, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState r14, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolutionResult> r15) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver.resolveOriginalTzIndexes(com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestDescriptor, java.lang.String, com.arizona.launcher.updater.archive.state.ArchiveUpdaterState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ArchiveManifestResolutionResult.Failure variantCoverageFailure(List<ArchivePackage> list, List<ArchivePackage> list2) {
        Object obj;
        if (list2.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (ArchivePackage archivePackage : list) {
            List<ArchiveEntryMetadata> entries = archivePackage.getEntries();
            if (entries == null) {
                entries = CollectionsKt.emptyList();
            }
            List<ArchiveEntryMetadata> list3 = entries;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (ArchiveEntryMetadata archiveEntryMetadata : list3) {
                String targetRelativePath = archiveEntryMetadata.getTargetRelativePath();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = targetRelativePath.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            CollectionsKt.addAll(hashSet, arrayList);
        }
        HashSet hashSet2 = hashSet;
        for (ArchivePackage archivePackage2 : list2) {
            List<ArchiveEntryMetadata> entries2 = archivePackage2.getEntries();
            if (entries2 == null) {
                entries2 = CollectionsKt.emptyList();
            }
            Iterator<T> it = entries2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String targetRelativePath2 = ((ArchiveEntryMetadata) obj).getTargetRelativePath();
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = targetRelativePath2.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!hashSet2.contains(lowerCase2)) {
                    break;
                }
            }
            ArchiveEntryMetadata archiveEntryMetadata2 = (ArchiveEntryMetadata) obj;
            if (archiveEntryMetadata2 != null) {
                String str = "season variant manifest error: no active variant provides " + archiveEntryMetadata2.getTargetRelativePath() + " (only " + archivePackage2.getId() + ")";
                ArchiveManifestResolverKt.logResolverError(str);
                return new ArchiveManifestResolutionResult.Failure(ArchiveManifestResolutionErrorCode.PACKAGE_METADATA_INVALID, archivePackage2.getId(), str);
            }
        }
        return null;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readRemoteIndex(com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor r13, java.lang.String r14, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.OriginalTzArchivePackageIndexResult> r15) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveManifestResolver.readRemoteIndex(com.arizona.launcher.updater.archive.manifest.OriginalTzArchivePackageDescriptor, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final ArchivePackage resolvedPackage(OriginalTzArchivePackageDescriptor originalTzArchivePackageDescriptor, OriginalTzArchivePackageIndex originalTzArchivePackageIndex) {
        return new ArchivePackage(originalTzArchivePackageDescriptor.getId(), ArchivePackageType.ARCHIVE, originalTzArchivePackageDescriptor.getUrl(), originalTzArchivePackageDescriptor.getArchiveSize(), originalTzArchivePackageIndex.getInstalledSize(), originalTzArchivePackageDescriptor.getCrc32(), originalTzArchivePackageIndex.getEntries(), false, originalTzArchivePackageDescriptor.getCentralDirectorySha256(), originalTzArchivePackageIndex.getCentralDirectorySha256(), originalTzArchivePackageIndex.getResolvedZipIndexMetadata(), 128, null);
    }

    private final OriginalTzArchivePackageIndex reusableIndex(OriginalTzArchivePackageDescriptor originalTzArchivePackageDescriptor, ArchiveUpdaterState archiveUpdaterState) {
        ArchivePackageJournalEntry packageById;
        if (archiveUpdaterState == null || (packageById = archiveUpdaterState.packageById(originalTzArchivePackageDescriptor.getId())) == null || packageById.getArchiveSize() != originalTzArchivePackageDescriptor.getArchiveSize() || packageById.getArchiveCrc32() != originalTzArchivePackageDescriptor.getCrc32() || !packageById.isReady() || packageById.getFiles().isEmpty()) {
            return null;
        }
        return toPackageIndexOrNull(packageById.getFiles());
    }

    private final OriginalTzArchivePackageIndex toPackageIndexOrNull(List<ArchivePackageFileRecord> list) {
        try {
            List<ArchivePackageFileRecord> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            long j = 0;
            for (ArchivePackageFileRecord archivePackageFileRecord : list2) {
                j = Math.addExact(j, archivePackageFileRecord.getSize());
                arrayList.add(new ArchiveEntryMetadata("files/" + archivePackageFileRecord.getRelativePath(), archivePackageFileRecord.getSize(), archivePackageFileRecord.getCrc32()));
            }
            ArrayList arrayList2 = arrayList;
            if (j > 0 && !arrayList2.isEmpty()) {
                return new OriginalTzArchivePackageIndex(arrayList2, j, null, null, 12, null);
            }
        } catch (ArithmeticException | IllegalArgumentException unused) {
        }
        return null;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolver$Companion;", "", "<init>", "()V", "INDEX_FETCH_CONCURRENCY", "", "INDEX_READ_TIMEOUT_MS", "", "INDEX_HTTP_CALL_TIMEOUT_SECONDS", "create", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveManifestResolver;", "context", "Landroid/content/Context;", "retryEnabled", "", "retryListener", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRangeRetryListener;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static ArchiveManifestResolver create$default(Companion companion, Context context, boolean z, ArchiveRangeRetryListener archiveRangeRetryListener, int i, Object obj) {
            if ((i & 4) != 0) {
                archiveRangeRetryListener = ArchiveRangeRetryListener.None.INSTANCE;
            }
            return companion.create(context, z, archiveRangeRetryListener);
        }

        public final ArchiveManifestResolver create(Context context, boolean z, ArchiveRangeRetryListener retryListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(retryListener, "retryListener");
            return new ArchiveManifestResolver(new RemoteOriginalTzArchivePackageIndexSource(new OkHttpArchiveByteRangeSource(new DownloadRetryPolicy(new DownloadRetryConfig(z, 0, 0L, 0L, 14, null), null, 2, null), new AndroidArchiveNetworkMonitor(context), retryListener, null, false, 30L, 24, null), null, false, 2, null), 0, 0L, 6, null);
        }
    }
}
