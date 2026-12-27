package com.arizona.launcher.updater.archive.manifest;

import com.arizona.launcher.updater.archive.model.ArchiveGpu;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchiveManifestDescriptor;", "", "selectedGpu", "Lcom/arizona/launcher/updater/archive/model/ArchiveGpu;", "manifestVersion", "", "packages", "", "Lcom/arizona/launcher/updater/archive/manifest/OriginalTzArchivePackageDescriptor;", "inactiveVariantPackages", "<init>", "(Lcom/arizona/launcher/updater/archive/model/ArchiveGpu;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getSelectedGpu", "()Lcom/arizona/launcher/updater/archive/model/ArchiveGpu;", "getManifestVersion", "()Ljava/lang/String;", "getPackages", "()Ljava/util/List;", "getInactiveVariantPackages", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class OriginalTzArchiveManifestDescriptor {
    public static final int $stable = 0;
    private final List<OriginalTzArchivePackageDescriptor> inactiveVariantPackages;
    private final String manifestVersion;
    private final List<OriginalTzArchivePackageDescriptor> packages;
    private final ArchiveGpu selectedGpu;

    public static OriginalTzArchiveManifestDescriptor copy$default(OriginalTzArchiveManifestDescriptor originalTzArchiveManifestDescriptor, ArchiveGpu archiveGpu, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            archiveGpu = originalTzArchiveManifestDescriptor.selectedGpu;
        }
        if ((i & 2) != 0) {
            str = originalTzArchiveManifestDescriptor.manifestVersion;
        }
        if ((i & 4) != 0) {
            list = originalTzArchiveManifestDescriptor.packages;
        }
        if ((i & 8) != 0) {
            list2 = originalTzArchiveManifestDescriptor.inactiveVariantPackages;
        }
        return originalTzArchiveManifestDescriptor.copy(archiveGpu, str, list, list2);
    }

    public final ArchiveGpu component1() {
        return this.selectedGpu;
    }

    public final String component2() {
        return this.manifestVersion;
    }

    public final List<OriginalTzArchivePackageDescriptor> component3() {
        return this.packages;
    }

    public final List<OriginalTzArchivePackageDescriptor> component4() {
        return this.inactiveVariantPackages;
    }

    public final OriginalTzArchiveManifestDescriptor copy(ArchiveGpu selectedGpu, String manifestVersion, List<OriginalTzArchivePackageDescriptor> packages, List<OriginalTzArchivePackageDescriptor> inactiveVariantPackages) {
        Intrinsics.checkNotNullParameter(selectedGpu, "selectedGpu");
        Intrinsics.checkNotNullParameter(manifestVersion, "manifestVersion");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(inactiveVariantPackages, "inactiveVariantPackages");
        return new OriginalTzArchiveManifestDescriptor(selectedGpu, manifestVersion, packages, inactiveVariantPackages);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OriginalTzArchiveManifestDescriptor) {
            OriginalTzArchiveManifestDescriptor originalTzArchiveManifestDescriptor = (OriginalTzArchiveManifestDescriptor) obj;
            return this.selectedGpu == originalTzArchiveManifestDescriptor.selectedGpu && Intrinsics.areEqual(this.manifestVersion, originalTzArchiveManifestDescriptor.manifestVersion) && Intrinsics.areEqual(this.packages, originalTzArchiveManifestDescriptor.packages) && Intrinsics.areEqual(this.inactiveVariantPackages, originalTzArchiveManifestDescriptor.inactiveVariantPackages);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.selectedGpu.hashCode() * 31) + this.manifestVersion.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.inactiveVariantPackages.hashCode();
    }

    public String toString() {
        ArchiveGpu archiveGpu = this.selectedGpu;
        String str = this.manifestVersion;
        List<OriginalTzArchivePackageDescriptor> list = this.packages;
        return "OriginalTzArchiveManifestDescriptor(selectedGpu=" + archiveGpu + ", manifestVersion=" + str + ", packages=" + list + ", inactiveVariantPackages=" + this.inactiveVariantPackages + ")";
    }

    public OriginalTzArchiveManifestDescriptor(ArchiveGpu selectedGpu, String manifestVersion, List<OriginalTzArchivePackageDescriptor> packages, List<OriginalTzArchivePackageDescriptor> inactiveVariantPackages) {
        Intrinsics.checkNotNullParameter(selectedGpu, "selectedGpu");
        Intrinsics.checkNotNullParameter(manifestVersion, "manifestVersion");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(inactiveVariantPackages, "inactiveVariantPackages");
        this.selectedGpu = selectedGpu;
        this.manifestVersion = manifestVersion;
        this.packages = packages;
        this.inactiveVariantPackages = inactiveVariantPackages;
    }

    public final ArchiveGpu getSelectedGpu() {
        return this.selectedGpu;
    }

    public final String getManifestVersion() {
        return this.manifestVersion;
    }

    public final List<OriginalTzArchivePackageDescriptor> getPackages() {
        return this.packages;
    }

    public OriginalTzArchiveManifestDescriptor(ArchiveGpu archiveGpu, String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(archiveGpu, str, list, (i & 8) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<OriginalTzArchivePackageDescriptor> getInactiveVariantPackages() {
        return this.inactiveVariantPackages;
    }
}
