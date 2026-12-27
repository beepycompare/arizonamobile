package com.arizona.launcher.updater.archive.orchestrator;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import coil3.disk.DiskLruCache;
import com.arizona.launcher.UpdateServiceContract;
import com.arizona.launcher.updater.archive.install.WholeFileCrc32Verifier;
import com.arizona.launcher.updater.archive.install.WholeFileVerificationResult;
import com.arizona.launcher.updater.archive.io.ArchiveDirectoryCreator;
import com.arizona.launcher.updater.archive.io.ArchiveLivePathSafety;
import com.arizona.launcher.updater.archive.io.JvmArchiveDirectoryCreator;
import com.arizona.launcher.updater.archive.state.ArchivePackageFileRecord;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.zip.CRC32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 22\u00020\u0001:\u00012Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00128\u0010\f\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001cJ:\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00032\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0086@¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J\u001a\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010)\u001a\u00020*2\u0006\u0010!\u001a\u00020\u0003H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020*H\u0002J\u0018\u0010-\u001a\u00020(2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003H\u0002J\u0018\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\f\u001a4\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b4\u0012\b\b5\u0012\u0004\b\u0003\u0010\u0000¨\u00063"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectivePackageInstaller;", "", "gameRoot", "Ljava/io/File;", "indexFetcher", "Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetcher;", "entryReader", "Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipEntryRangeReader;", "pathSafety", "Lcom/arizona/launcher/updater/archive/io/ArchiveLivePathSafety;", "directoryCreator", "Lcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;", "resolvePackageUrl", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "baseUrl", "packageUrl", "<init>", "(Ljava/io/File;Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipIndexFetcher;Lcom/arizona/launcher/updater/archive/orchestrator/RemoteZipEntryRangeReader;Lcom/arizona/launcher/updater/archive/io/ArchiveLivePathSafety;Lcom/arizona/launcher/updater/archive/io/ArchiveDirectoryCreator;Lkotlin/jvm/functions/Function2;)V", "probe", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectiveProbeResult;", "archivePackage", "Lcom/arizona/launcher/updater/archive/model/ArchivePackage;", DiskLruCache.JOURNAL_FILE, "Lcom/arizona/launcher/updater/archive/state/ArchivePackageJournalEntry;", "serverBaseUrl", "(Lcom/arizona/launcher/updater/archive/model/ArchivePackage;Lcom/arizona/launcher/updater/archive/state/ArchivePackageJournalEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "install", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectiveInstallResult;", "session", "Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectiveInstallSession;", "stagingRoot", "onNetworkProgress", "Lkotlin/Function1;", "", "", "(Lcom/arizona/launcher/updater/archive/model/ArchivePackage;Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectiveInstallSession;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "liveFileMatches", "", "record", "Lcom/arizona/launcher/updater/archive/state/ArchivePackageFileRecord;", "copyLiveFile", "validatedLiveSource", "containedTarget", TypedValues.AttributesType.S_TARGET, "addFetched", UpdateServiceContract.BundleKey.CURRENT, "extra", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArchiveSelectivePackageInstaller {
    @Deprecated
    public static final int BUFFER_SIZE = 65536;
    private final ArchiveDirectoryCreator directoryCreator;
    private final RemoteZipEntryRangeReader entryReader;
    private final File gameRoot;
    private final RemoteZipIndexFetcher indexFetcher;
    private final ArchiveLivePathSafety pathSafety;
    private final Function2<String, String, String> resolvePackageUrl;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RemoteZipEntryReadErrorCode.values().length];
            try {
                iArr[RemoteZipEntryReadErrorCode.NO_SPACE_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteZipEntryReadErrorCode.REPRESENTATION_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ArchiveSelectivePackageInstaller(File gameRoot, RemoteZipIndexFetcher indexFetcher, RemoteZipEntryRangeReader entryReader, ArchiveLivePathSafety pathSafety, ArchiveDirectoryCreator directoryCreator, Function2<? super String, ? super String, String> resolvePackageUrl) {
        Intrinsics.checkNotNullParameter(gameRoot, "gameRoot");
        Intrinsics.checkNotNullParameter(indexFetcher, "indexFetcher");
        Intrinsics.checkNotNullParameter(entryReader, "entryReader");
        Intrinsics.checkNotNullParameter(pathSafety, "pathSafety");
        Intrinsics.checkNotNullParameter(directoryCreator, "directoryCreator");
        Intrinsics.checkNotNullParameter(resolvePackageUrl, "resolvePackageUrl");
        this.gameRoot = gameRoot;
        this.indexFetcher = indexFetcher;
        this.entryReader = entryReader;
        this.pathSafety = pathSafety;
        this.directoryCreator = directoryCreator;
        this.resolvePackageUrl = resolvePackageUrl;
    }

    public ArchiveSelectivePackageInstaller(File file, RemoteZipIndexFetcher remoteZipIndexFetcher, RemoteZipEntryRangeReader remoteZipEntryRangeReader, ArchiveLivePathSafety archiveLivePathSafety, JvmArchiveDirectoryCreator jvmArchiveDirectoryCreator, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, remoteZipIndexFetcher, remoteZipEntryRangeReader, archiveLivePathSafety, (i & 16) != 0 ? JvmArchiveDirectoryCreator.INSTANCE : jvmArchiveDirectoryCreator, function2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object probe(com.arizona.launcher.updater.archive.model.ArchivePackage r39, com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry r40, java.lang.String r41, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectiveProbeResult> r42) {
        /*
            Method dump skipped, instructions count: 1437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectivePackageInstaller.probe(com.arizona.launcher.updater.archive.model.ArchivePackage, com.arizona.launcher.updater.archive.state.ArchivePackageJournalEntry, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object install(com.arizona.launcher.updater.archive.model.ArchivePackage r23, com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectiveInstallSession r24, java.io.File r25, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r26, kotlin.coroutines.Continuation<? super com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectiveInstallResult> r27) {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectivePackageInstaller.install(com.arizona.launcher.updater.archive.model.ArchivePackage, com.arizona.launcher.updater.archive.orchestrator.ArchiveSelectiveInstallSession, java.io.File, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void install$reportProgress(Function1<? super Long, Unit> function1, long j, long j2) {
        function1.invoke(Long.valueOf(RangesKt.coerceAtMost(j2, j)));
    }

    static final Unit install$lambda$0(ArchiveSelectivePackageInstaller archiveSelectivePackageInstaller, Ref.LongRef longRef, Function1 function1, long j, long j2) {
        install$reportProgress(function1, j, archiveSelectivePackageInstaller.addFetched(longRef.element, j2));
        return Unit.INSTANCE;
    }

    private final boolean liveFileMatches(ArchivePackageFileRecord archivePackageFileRecord) {
        File validatedLiveSource = validatedLiveSource(archivePackageFileRecord);
        if (validatedLiveSource == null) {
            return false;
        }
        return WholeFileCrc32Verifier.INSTANCE.verify(validatedLiveSource, archivePackageFileRecord.getSize(), archivePackageFileRecord.getCrc32()) instanceof WholeFileVerificationResult.Success;
    }

    private final ArchivePackageFileRecord copyLiveFile(ArchivePackageFileRecord archivePackageFileRecord, File file) {
        File parentFile;
        File validatedLiveSource;
        File validatedLiveSource2;
        File file2 = new File(file, archivePackageFileRecord.getRelativePath());
        if (!containedTarget(file, file2) || (parentFile = file2.getParentFile()) == null) {
            return null;
        }
        if ((!parentFile.isDirectory() && !this.directoryCreator.createDirectories(parentFile)) || (validatedLiveSource = validatedLiveSource(archivePackageFileRecord)) == null || (validatedLiveSource2 = validatedLiveSource(archivePackageFileRecord)) == null || !Intrinsics.areEqual(validatedLiveSource, validatedLiveSource2)) {
            return null;
        }
        CRC32 crc32 = new CRC32();
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        try {
            FileInputStream fileInputStream = new FileInputStream(validatedLiveSource2);
            try {
                FileInputStream fileInputStream2 = fileInputStream;
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int read = fileInputStream2.read(bArr);
                    if (read < 0) {
                        break;
                    } else if (read != 0) {
                        fileOutputStream2.write(bArr, 0, read);
                        crc32.update(bArr, 0, read);
                        messageDigest.update(bArr, 0, read);
                        j += read;
                    }
                }
                fileOutputStream2.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                if (j != archivePackageFileRecord.getSize() || crc32.getValue() != archivePackageFileRecord.getCrc32()) {
                    file2.delete();
                    return null;
                }
                String relativePath = archivePackageFileRecord.getRelativePath();
                long value = crc32.getValue();
                byte[] digest = messageDigest.digest();
                Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                return new ArchivePackageFileRecord(relativePath, j, value, ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() {
                    @Override
                    public final Object invoke(Object obj) {
                        return ArchiveSelectivePackageInstaller.copyLiveFile$lambda$1(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null));
            } finally {
            }
        } catch (IOException unused) {
            file2.delete();
            return null;
        } catch (SecurityException unused2) {
            file2.delete();
            return null;
        }
    }

    static final CharSequence copyLiveFile$lambda$1(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final File validatedLiveSource(ArchivePackageFileRecord archivePackageFileRecord) {
        try {
            File file = new File(this.gameRoot, archivePackageFileRecord.getRelativePath());
            File canonicalFile = this.gameRoot.getCanonicalFile();
            if (!this.pathSafety.isSymbolicLink(file)) {
                ArchiveLivePathSafety archiveLivePathSafety = this.pathSafety;
                Intrinsics.checkNotNull(canonicalFile);
                if (!archiveLivePathSafety.hasSymbolicLinkComponent(canonicalFile, file)) {
                    File canonicalFile2 = file.getCanonicalFile();
                    ArchiveLivePathSafety archiveLivePathSafety2 = this.pathSafety;
                    Intrinsics.checkNotNull(canonicalFile2);
                    if (archiveLivePathSafety2.isStrictChild(canonicalFile2, canonicalFile) && !this.pathSafety.isSymbolicLink(file)) {
                        if (!this.pathSafety.hasUnsafeCanonicalAlias(canonicalFile, file, canonicalFile2)) {
                            return canonicalFile2;
                        }
                    }
                }
            }
        } catch (IOException | SecurityException unused) {
        }
        return null;
    }

    private final boolean containedTarget(File file, File file2) {
        File normalizedAbsoluteFile;
        File normalizedAbsoluteFile2 = this.pathSafety.normalizedAbsoluteFile(file);
        if (normalizedAbsoluteFile2 == null || (normalizedAbsoluteFile = this.pathSafety.normalizedAbsoluteFile(file2)) == null) {
            return false;
        }
        return this.pathSafety.isStrictChild(normalizedAbsoluteFile, normalizedAbsoluteFile2);
    }

    private final long addFetched(long j, long j2) {
        try {
            return Math.addExact(j, j2);
        } catch (ArithmeticException unused) {
            return Long.MAX_VALUE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/arizona/launcher/updater/archive/orchestrator/ArchiveSelectivePackageInstaller$Companion;", "", "<init>", "()V", "BUFFER_SIZE", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    private static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
