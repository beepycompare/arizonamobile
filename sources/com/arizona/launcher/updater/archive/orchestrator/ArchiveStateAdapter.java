package com.arizona.launcher.updater.archive.orchestrator;

import com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata;
import com.arizona.launcher.updater.archive.model.ArchiveGpu;
import com.arizona.launcher.updater.archive.model.ArchiveLocalState;
import com.arizona.launcher.updater.archive.model.ArchiveManifest;
import com.arizona.launcher.updater.archive.model.ArchivePackage;
import com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord;
import com.arizona.launcher.updater.archive.state.ArchivePackageIdentity;
import com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry;
import com.arizona.launcher.updater.archive.state.ArchivePackagePhase;
import com.arizona.launcher.updater.archive.state.ArchiveStateInvariantException;
import com.arizona.launcher.updater.archive.state.ArchiveStateValidation;
import com.arizona.launcher.updater.archive.state.ArchiveUpdaterState;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u0005J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveStateAdapter;", "", "<init>", "()V", "createInitialState", "Lcom/arizona/launcher/updater/archive/state/ArchiveUpdaterState;", "manifest", "Lcom/arizona/launcher/updater/archive/model/ArchiveManifest;", "nowEpochMs", "", "toPlannerState", "Lcom/arizona/launcher/updater/archive/model/ArchiveLocalState;", RemoteConfigConstants.ResponseFieldKey.STATE, "sameIdentityRepairPackageIds", "", "", "replacePackage", "replacement", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageJournalEntry;", "markPayloadMetadataReconciled", "identitiesMatch", "", "manifestId", "transactionId", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveStateAdapter {
    public static final int $stable = 0;
    public static final ArchiveStateAdapter INSTANCE = new ArchiveStateAdapter();

    private ArchiveStateAdapter() {
    }

    public final ArchiveUpdaterState createInitialState(ArchiveManifest manifest, long j) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        String manifestId = manifestId(manifest);
        String manifestVersion = manifest.getManifestVersion();
        int schemaVersion = manifest.getSchemaVersion();
        String wireName = manifest.getSelectedGpu().getWireName();
        List<ArchivePackage> packages = manifest.getPackages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
        for (ArchivePackage archivePackage : packages) {
            ArchivePackageIdentity archivePackageIdentity = new ArchivePackageIdentity(archivePackage.getId(), archivePackage.getArchiveSize(), archivePackage.getCrc32());
            ArchivePackagePhase archivePackagePhase = ArchivePackagePhase.PLANNED;
            List<ArchiveEntryMetadata> entries = archivePackage.getEntries();
            if (entries == null) {
                entries = CollectionsKt.emptyList();
            }
            List<ArchiveEntryMetadata> list = entries;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ArchiveEntryMetadata archiveEntryMetadata : list) {
                arrayList2.add(new ArchivePackageFileRecord(archiveEntryMetadata.getTargetRelativePath(), archiveEntryMetadata.getSize(), archiveEntryMetadata.getCrc32(), (String) null, 8, (DefaultConstructorMarker) null));
            }
            arrayList.add(new ArchivePackageJournalEntry(archivePackageIdentity, archivePackagePhase, 0L, (ArchivePackageIdentity) null, (List) null, arrayList2, (List) null, j, (String) null, 348, (DefaultConstructorMarker) null));
        }
        ArchiveUpdaterState archiveUpdaterState = new ArchiveUpdaterState(0, manifestId, manifestVersion, schemaVersion, wireName, (List) arrayList, (List) null, false, j, 193, (DefaultConstructorMarker) null);
        ArchiveStateValidation.INSTANCE.requireValidState(archiveUpdaterState);
        return archiveUpdaterState;
    }

    public final ArchiveLocalState toPlannerState(ArchiveUpdaterState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ArchiveStateValidation.INSTANCE.requireValidState(state);
        ArchiveGpu fromWireName = ArchiveGpu.Companion.fromWireName(state.getSelectedGpu());
        if (fromWireName == null) {
            throw new ArchiveStateInvariantException("Unknown selectedGpu '" + state.getSelectedGpu() + "'", null, 2, null);
        }
        int manifestSchemaVersion = state.getManifestSchemaVersion();
        String manifestVersion = state.getManifestVersion();
        boolean isPayloadCommitted = state.isPayloadCommitted();
        List<ArchivePackageJournalEntry> packages = state.getPackages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
        for (ArchivePackageJournalEntry archivePackageJournalEntry : packages) {
            arrayList.add(new com.arizona.launcher.updater.archive.model.ArchivePackageIdentity(archivePackageJournalEntry.getPackageId(), archivePackageJournalEntry.getArchiveSize(), archivePackageJournalEntry.getArchiveCrc32()));
        }
        return new ArchiveLocalState(manifestSchemaVersion, manifestVersion, fromWireName, isPayloadCommitted, arrayList);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> sameIdentityRepairPackageIds(com.arizona.launcher.updater.archive.state.ArchiveUpdaterState r5) {
        /*
            r4 = this;
            java.lang.String r4 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            com.arizona.launcher.updater.archive.state.ArchiveStateValidation r4 = com.arizona.launcher.updater.archive.state.ArchiveStateValidation.INSTANCE
            r4.requireValidState(r5)
            java.util.List r4 = r5.getPackages()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r4 = r4.iterator()
        L1c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r4.next()
            r1 = r0
            com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry r1 = (com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry) r1
            com.arizona.launcher.updater.archive.state.ArchivePackagePhase r1 = r1.getPhase()
            com.arizona.launcher.updater.archive.state.ArchivePackagePhase r2 = com.arizona.launcher.updater.archive.state.ArchivePackagePhase.COMMITTED
            if (r1 == r2) goto L1c
            r5.add(r0)
            goto L1c
        L35:
            java.util.List r5 = (java.util.List) r5
            boolean r4 = r5.isEmpty()
            r0 = 0
            if (r4 == 0) goto L3f
            return r0
        L3f:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r4 = r5 instanceof java.util.Collection
            if (r4 == 0) goto L4f
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L4f
            goto L7b
        L4f:
            java.util.Iterator r4 = r5.iterator()
        L53:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r4.next()
            com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry r1 = (com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry) r1
            com.arizona.launcher.updater.archive.state.ArchivePackageIdentity r2 = r1.getPreviousCommitted()
            com.arizona.launcher.updater.archive.state.ArchivePackageIdentity r3 = r1.getIdentity()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L7a
            java.util.List r1 = r1.getPreviousFiles()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L7a
            goto L53
        L7a:
            return r0
        L7b:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r4.<init>(r0)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r5 = r5.iterator()
        L8c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r5.next()
            com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry r0 = (com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry) r0
            java.lang.String r0 = r0.getPackageId()
            r4.add(r0)
            goto L8c
        La0:
            java.util.List r4 = (java.util.List) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveStateAdapter.sameIdentityRepairPackageIds(com.arizona.launcher.updater.archive.state.ArchiveUpdaterState):java.util.List");
    }

    public final ArchiveUpdaterState replacePackage(ArchiveUpdaterState state, ArchivePackageJournalEntry replacement, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        Iterator<ArchivePackageJournalEntry> it = state.getPackages().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getPackageId(), replacement.getPackageId())) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            String packageId = replacement.getPackageId();
            throw new ArchiveStateInvariantException("Package '" + packageId + "' is not part of manifest '" + state.getManifestId() + "'", null, 2, null);
        }
        List mutableList = CollectionsKt.toMutableList((Collection) state.getPackages());
        mutableList.set(i, replacement);
        ArchiveUpdaterState copy$default = ArchiveUpdaterState.copy$default(state, 0, null, null, 0, null, mutableList, null, false, j, 95, null);
        ArchiveStateValidation.INSTANCE.requireValidState(copy$default);
        return copy$default;
    }

    public final ArchiveUpdaterState markPayloadMetadataReconciled(ArchiveUpdaterState state, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.isPayloadCommitted()) {
            throw new ArchiveStateInvariantException("Cannot reconcile payload metadata before every archive package is committed", null, 2, null);
        }
        ArchiveUpdaterState copy$default = ArchiveUpdaterState.copy$default(state, 0, null, null, 0, null, null, null, true, j, 127, null);
        ArchiveStateValidation.INSTANCE.requireValidState(copy$default);
        return copy$default;
    }

    public final boolean identitiesMatch(ArchiveUpdaterState state, ArchiveManifest manifest) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        if (state.getManifestSchemaVersion() == manifest.getSchemaVersion() && Intrinsics.areEqual(state.getManifestVersion(), manifest.getManifestVersion()) && Intrinsics.areEqual(state.getSelectedGpu(), manifest.getSelectedGpu().getWireName())) {
            List<ArchivePackageJournalEntry> packages = state.getPackages();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(packages, 10)), 16));
            for (ArchivePackageJournalEntry archivePackageJournalEntry : packages) {
                Pair pair = TuplesKt.to(archivePackageJournalEntry.getPackageId(), new Triple(Long.valueOf(archivePackageJournalEntry.getArchiveSize()), Long.valueOf(archivePackageJournalEntry.getArchiveCrc32()), true));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            List<ArchivePackage> packages2 = manifest.getPackages();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(packages2, 10)), 16));
            for (ArchivePackage archivePackage : packages2) {
                Pair pair2 = TuplesKt.to(archivePackage.getId(), new Triple(Long.valueOf(archivePackage.getArchiveSize()), Long.valueOf(archivePackage.getCrc32()), true));
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
            return Intrinsics.areEqual(linkedHashMap, linkedHashMap2);
        }
        return false;
    }

    public final String manifestId(ArchiveManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        String wireName = manifest.getSelectedGpu().getWireName();
        return wireName + StringUtils.PROCESS_POSTFIX_DELIMITER + manifest.getManifestVersion();
    }

    public final String transactionId(String manifestId) {
        Intrinsics.checkNotNullParameter(manifestId, "manifestId");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = manifestId.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        return StringsKt.take(ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
            @Override
            public final Object invoke(Object obj) {
                return ArchiveStateAdapter.transactionId$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 32);
    }

    static final CharSequence transactionId$lambda$0(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
