package com.arizona.launcher.updater.archive.range;

import androidx.exifinterface.media.ExifInterface;
import coil3.disk.DiskLruCache;
import com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata;
import com.arizona.launcher.updater.archive.model.ArchivePackage;
import com.arizona.launcher.updater.archive.planner.ArchivePlanReason;
import com.arizona.launcher.updater.archive.planner.ArchivePlanType;
import com.arizona.launcher.updater.archive.planner.ArchiveUpdatePlan;
import com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord;
import com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J$\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J>\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u0002H\u0015\u0018\u00010\u0013\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u0002H\u0015\u0012\u0004\u0012\u00020\u00140\u0018H\u0002J\u001e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/arizona/launcher/updater/archive/range/ArchiveSelectiveUpdatePolicy;", "", "<init>", "()V", "publishedBinding", "Lcom/arizona/launcher/updater/archive/range/ArchivePublishedRepresentationBinding;", "archivePackage", "Lcom/arizona/launcher/updater/archive/model/ArchivePackage;", "resolvedBinding", "Lcom/arizona/launcher/updater/archive/range/ArchiveResolvedRepresentationBinding;", "hasSelectiveRepresentationBinding", "", "remoteRegularEntriesMatchExpected", "remote", "Lcom/arizona/launcher/updater/archive/range/RemoteZipIndex;", "desired", "", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageFileRecord;", "uniqueByKey", "", "", ExifInterface.GPS_DIRECTION_TRUE, "items", "key", "Lkotlin/Function1;", "isCandidate", "plan", "Lcom/arizona/launcher/updater/archive/planner/ArchiveUpdatePlan;", DiskLruCache.JOURNAL_FILE, "Lcom/arizona/launcher/updater/archive/state/ArchivePackageJournalEntry;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveSelectiveUpdatePolicy {
    public static final int $stable = 0;
    public static final ArchiveSelectiveUpdatePolicy INSTANCE = new ArchiveSelectiveUpdatePolicy();

    private ArchiveSelectiveUpdatePolicy() {
    }

    public final ArchivePublishedRepresentationBinding publishedBinding(ArchivePackage archivePackage) {
        Intrinsics.checkNotNullParameter(archivePackage, "archivePackage");
        return new ArchivePublishedRepresentationBinding(archivePackage.getImmutableVersionedUrl(), null, Sha256Digest.Companion.parse(archivePackage.getCentralDirectorySha256()), 2, null);
    }

    public final ArchiveResolvedRepresentationBinding resolvedBinding(ArchivePackage archivePackage) {
        Intrinsics.checkNotNullParameter(archivePackage, "archivePackage");
        return new ArchiveResolvedRepresentationBinding(Sha256Digest.Companion.parse(archivePackage.getResolvedCentralDirectorySha256()));
    }

    public final boolean hasSelectiveRepresentationBinding(ArchivePackage archivePackage) {
        Intrinsics.checkNotNullParameter(archivePackage, "archivePackage");
        return publishedBinding(archivePackage).getHasTrustAnchor() || resolvedBinding(archivePackage).getHasTrustAnchor();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remoteRegularEntriesMatchExpected(com.arizona.launcher.updater.archive.range.RemoteZipIndex r10, com.arizona.launcher.updater.archive.model.ArchivePackage r11, java.util.List<com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord> r12) {
        /*
            r9 = this;
            java.lang.String r0 = "remote"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "archivePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "desired"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.List r0 = r11.getEntries()
            r1 = 0
            if (r0 != 0) goto L18
            return r1
        L18:
            long r2 = r10.getTotalUncompressedBytes()
            long r4 = r11.getInstalledSize()
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 == 0) goto L25
            return r1
        L25:
            java.util.List r10 = r10.getEntries()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Collection r11 = (java.util.Collection) r11
            java.util.Iterator r10 = r10.iterator()
        L36:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r10.next()
            r3 = r2
            com.arizona.launcher.updater.archive.range.RemoteZipEntry r3 = (com.arizona.launcher.updater.archive.range.RemoteZipEntry) r3
            boolean r3 = r3.isDirectory()
            if (r3 != 0) goto L36
            r11.add(r2)
            goto L36
        L4d:
            java.util.List r11 = (java.util.List) r11
            com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda0 r10 = new com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda0
            r10.<init>()
            java.util.Map r10 = r9.uniqueByKey(r11, r10)
            if (r10 != 0) goto L5b
            return r1
        L5b:
            com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda1 r11 = new com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda1
            r11.<init>()
            java.util.Map r11 = r9.uniqueByKey(r0, r11)
            if (r11 != 0) goto L67
            return r1
        L67:
            com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda2 r0 = new com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy$$ExternalSyntheticLambda2
            r0.<init>()
            java.util.Map r9 = r9.uniqueByKey(r12, r0)
            if (r9 != 0) goto L73
            return r1
        L73:
            java.util.Set r12 = r10.keySet()
            java.util.Set r0 = r11.keySet()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r12 != 0) goto L82
            return r1
        L82:
            java.util.Set r12 = r11.keySet()
            java.util.Set r0 = r9.keySet()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r12 != 0) goto L91
            return r1
        L91:
            java.util.Set r12 = r11.keySet()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            boolean r0 = r12 instanceof java.util.Collection
            r2 = 1
            if (r0 == 0) goto La6
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La6
            return r2
        La6:
            java.util.Iterator r12 = r12.iterator()
        Laa:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lfa
            java.lang.Object r0 = r12.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = kotlin.collections.MapsKt.getValue(r11, r0)
            com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata r3 = (com.arizona.launcher.updater.archive.model.ArchiveEntryMetadata) r3
            java.lang.Object r4 = kotlin.collections.MapsKt.getValue(r10, r0)
            com.arizona.launcher.updater.archive.range.RemoteZipEntry r4 = (com.arizona.launcher.updater.archive.range.RemoteZipEntry) r4
            java.lang.Object r0 = kotlin.collections.MapsKt.getValue(r9, r0)
            com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord r0 = (com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord) r0
            long r5 = r3.getSize()
            long r7 = r0.getSize()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto Lf9
            long r5 = r3.getCrc32()
            long r7 = r0.getCrc32()
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto Lf9
            long r5 = r4.getSize()
            long r7 = r0.getSize()
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto Lf9
            long r3 = r4.getCrc32()
            long r5 = r0.getCrc32()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto Lf9
            goto Laa
        Lf9:
            return r1
        Lfa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.range.ArchiveSelectiveUpdatePolicy.remoteRegularEntriesMatchExpected(com.arizona.launcher.updater.archive.range.RemoteZipIndex, com.arizona.launcher.updater.archive.model.ArchivePackage, java.util.List):boolean");
    }

    static final String remoteRegularEntriesMatchExpected$lambda$1(RemoteZipEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String target = entry.getTarget();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = target.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    static final String remoteRegularEntriesMatchExpected$lambda$2(ArchiveEntryMetadata entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String targetRelativePath = entry.getTargetRelativePath();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = targetRelativePath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    static final String remoteRegularEntriesMatchExpected$lambda$3(ArchivePackageFileRecord file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String relativePath = file.getRelativePath();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = relativePath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private final <T> Map<String, T> uniqueByKey(List<? extends T> list, Function1<? super T, String> function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        Iterator<? extends T> it = list.iterator();
        while (it.hasNext()) {
            Object obj = (T) it.next();
            if (linkedHashMap.put(function1.invoke(obj), obj) != null) {
                return null;
            }
        }
        return linkedHashMap;
    }

    public final boolean isCandidate(ArchiveUpdatePlan plan, ArchivePackageJournalEntry journal, ArchivePackage archivePackage) {
        List<ArchiveEntryMetadata> entries;
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(journal, "journal");
        Intrinsics.checkNotNullParameter(archivePackage, "archivePackage");
        if (plan.getType() != ArchivePlanType.FULL_UPDATE || plan.getReason() == ArchivePlanReason.PAYLOAD_REPAIR || plan.getReason() == ArchivePlanReason.REPAIR_REQUESTED || (entries = archivePackage.getEntries()) == null || entries.isEmpty() || !hasSelectiveRepresentationBinding(archivePackage) || journal.getPreviousCommitted() == null || journal.getPreviousFiles().isEmpty() || journal.getDesiredFiles().isEmpty()) {
            return false;
        }
        ArchiveEntryChangePlan plan2 = ArchiveSelectiveEntryDiff.INSTANCE.plan(journal.getPreviousFiles(), journal.getDesiredFiles());
        return (plan2.getReusable().isEmpty() || plan2.getToFetch().isEmpty()) ? false : true;
    }
}
