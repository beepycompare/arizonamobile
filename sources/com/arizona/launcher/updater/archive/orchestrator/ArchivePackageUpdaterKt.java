package com.arizona.launcher.updater.archive.orchestrator;

import android.util.Log;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.orchestrator.ArchiveUpdaterResult;
import com.arizona.launcher.updater.archive.transaction.ArchiveFileRetirement;
import com.arizona.launcher.updater.archive.transaction.ArchiveOwnedPath;
import com.arizona.launcher.updater.archive.transaction.ArchiveRetirementResult;
import com.arizona.launcher.updater.archive.transaction.ArchiveTrashCleanupResult;
import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001aE\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¨\u0006\u0014"}, d2 = {"logSelectiveFallback", "", "packageId", "", "reason", "networkBytes", "", FishCuttingProtocol.RESULT_FAILURE, "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "code", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterErrorCode;", UpdateServiceContract.BundleKey.DETAIL, "runtimeDownloadBytes", "runtimeRequiredFreeSpaceBytes", "(Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveUpdaterResult$Failure;", "archiveRetirementClient", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveRetirementClient;", "gameRoot", "Ljava/io/File;", "workRoot", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ArchivePackageUpdaterKt {
    public static final void logSelectiveFallback(String str, String str2, long j) {
        try {
            Log.w("ArchivePackageUpdater", "Selective update falls back to the whole ZIP: package=" + str + " reason=" + str2 + " fetched=" + j);
        } catch (Throwable unused) {
        }
    }

    static ArchiveUpdaterResult.Failure failure$default(ArchiveUpdaterErrorCode archiveUpdaterErrorCode, String str, String str2, Long l, Long l2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        return failure(archiveUpdaterErrorCode, str, str2, l, l2);
    }

    public static final ArchiveUpdaterResult.Failure failure(ArchiveUpdaterErrorCode archiveUpdaterErrorCode, String str, String str2, Long l, Long l2) {
        return new ArchiveUpdaterResult.Failure(archiveUpdaterErrorCode, str, str2, null, null, l, l2, 24, null);
    }

    public static final ArchiveRetirementClient archiveRetirementClient(File file, File file2) {
        final ArchiveFileRetirement archiveFileRetirement = new ArchiveFileRetirement(file, null, file2, 2, null);
        return new ArchiveRetirementClient() {
            @Override
            public ArchiveRetirementResult quarantine(String transactionId, List<ArchiveOwnedPath> retired) {
                Intrinsics.checkNotNullParameter(transactionId, "transactionId");
                Intrinsics.checkNotNullParameter(retired, "retired");
                return ArchiveFileRetirement.this.quarantine(transactionId, retired);
            }

            @Override
            public ArchiveTrashCleanupResult cleanup(String transactionId) {
                Intrinsics.checkNotNullParameter(transactionId, "transactionId");
                return ArchiveFileRetirement.this.cleanupTrash(transactionId);
            }
        };
    }
}
