package com.arizona.launcher.updater.archive.model;

import com.arizona.launcher.updater.archive.manifest.OriginalTzArchiveManifestParser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fÊ\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/arizona/launcher/updater/archive/model/ArchiveResolvedZipIndexMetadata;", "", "indexFetchBytes", "", "centralDirectoryOffset", "localHeaderOffsets", "", OriginalTzArchiveManifestParser.FILES_ROOT, "Lcom/arizona/launcher/updater/archive/model/ArchiveResolvedZipFileMetadata;", "<init>", "(JJLjava/util/List;Ljava/util/List;)V", "getIndexFetchBytes", "()J", "getCentralDirectoryOffset", "getLocalHeaderOffsets", "()Ljava/util/List;", "getFiles", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveResolvedZipIndexMetadata {
    public static final int $stable = 0;
    private final long centralDirectoryOffset;
    private final List<ArchiveResolvedZipFileMetadata> files;
    private final long indexFetchBytes;
    private final List<Long> localHeaderOffsets;

    public static ArchiveResolvedZipIndexMetadata copy$default(ArchiveResolvedZipIndexMetadata archiveResolvedZipIndexMetadata, long j, long j2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = archiveResolvedZipIndexMetadata.indexFetchBytes;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = archiveResolvedZipIndexMetadata.centralDirectoryOffset;
        }
        long j4 = j2;
        List<Long> list3 = list;
        if ((i & 4) != 0) {
            list3 = archiveResolvedZipIndexMetadata.localHeaderOffsets;
        }
        List list4 = list3;
        List<ArchiveResolvedZipFileMetadata> list5 = list2;
        if ((i & 8) != 0) {
            list5 = archiveResolvedZipIndexMetadata.files;
        }
        return archiveResolvedZipIndexMetadata.copy(j3, j4, list4, list5);
    }

    public final long component1() {
        return this.indexFetchBytes;
    }

    public final long component2() {
        return this.centralDirectoryOffset;
    }

    public final List<Long> component3() {
        return this.localHeaderOffsets;
    }

    public final List<ArchiveResolvedZipFileMetadata> component4() {
        return this.files;
    }

    public final ArchiveResolvedZipIndexMetadata copy(long j, long j2, List<Long> localHeaderOffsets, List<ArchiveResolvedZipFileMetadata> files) {
        Intrinsics.checkNotNullParameter(localHeaderOffsets, "localHeaderOffsets");
        Intrinsics.checkNotNullParameter(files, "files");
        return new ArchiveResolvedZipIndexMetadata(j, j2, localHeaderOffsets, files);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ArchiveResolvedZipIndexMetadata) {
            ArchiveResolvedZipIndexMetadata archiveResolvedZipIndexMetadata = (ArchiveResolvedZipIndexMetadata) obj;
            return this.indexFetchBytes == archiveResolvedZipIndexMetadata.indexFetchBytes && this.centralDirectoryOffset == archiveResolvedZipIndexMetadata.centralDirectoryOffset && Intrinsics.areEqual(this.localHeaderOffsets, archiveResolvedZipIndexMetadata.localHeaderOffsets) && Intrinsics.areEqual(this.files, archiveResolvedZipIndexMetadata.files);
        }
        return false;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.indexFetchBytes) * 31) + Long.hashCode(this.centralDirectoryOffset)) * 31) + this.localHeaderOffsets.hashCode()) * 31) + this.files.hashCode();
    }

    public String toString() {
        long j = this.indexFetchBytes;
        long j2 = this.centralDirectoryOffset;
        List<Long> list = this.localHeaderOffsets;
        return "ArchiveResolvedZipIndexMetadata(indexFetchBytes=" + j + ", centralDirectoryOffset=" + j2 + ", localHeaderOffsets=" + list + ", files=" + this.files + ")";
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArchiveResolvedZipIndexMetadata(long r3, long r5, java.util.List<java.lang.Long> r7, java.util.List<com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata> r8) {
        /*
            r2 = this;
            java.lang.String r0 = "localHeaderOffsets"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "files"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r2.<init>()
            r2.indexFetchBytes = r3
            r2.centralDirectoryOffset = r5
            r2.localHeaderOffsets = r7
            r2.files = r8
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto Ld1
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 <= 0) goto Lc5
            r3 = r7
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto Lb9
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r3 = r7 instanceof java.util.Collection
            if (r3 == 0) goto L38
            r3 = r7
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L38
            goto L63
        L38:
            java.util.Iterator r3 = r7.iterator()
        L3c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r3.next()
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L57
            long r6 = r2.centralDirectoryOffset
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L57
            goto L3c
        L57:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP local header offsets must precede the central directory"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L63:
            java.util.List<com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata> r3 = r2.files
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto Lad
            java.util.List<com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata> r3 = r2.files
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L7f
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L7f
            return
        L7f:
            java.util.Iterator r3 = r3.iterator()
        L83:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto Lac
            java.lang.Object r4 = r3.next()
            com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata r4 = (com.arizona.launcher.updater.archive.model.ArchiveResolvedZipFileMetadata) r4
            java.util.List<java.lang.Long> r5 = r2.localHeaderOffsets
            long r6 = r4.getLocalHeaderOffset()
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto La0
            goto L83
        La0:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP file layout must reference an observed local header"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lac:
            return
        Lad:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP file layout must not be empty"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lb9:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP local header offsets must not be empty"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lc5:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP central directory offset must be positive"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Ld1:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "ZIP index fetch bytes must be positive"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.model.ArchiveResolvedZipIndexMetadata.<init>(long, long, java.util.List, java.util.List):void");
    }

    public final long getIndexFetchBytes() {
        return this.indexFetchBytes;
    }

    public final long getCentralDirectoryOffset() {
        return this.centralDirectoryOffset;
    }

    public final List<Long> getLocalHeaderOffsets() {
        return this.localHeaderOffsets;
    }

    public final List<ArchiveResolvedZipFileMetadata> getFiles() {
        return this.files;
    }
}
