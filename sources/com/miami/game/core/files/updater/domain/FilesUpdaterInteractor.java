package com.miami.game.core.files.updater.domain;

import com.arizona.launcher.UpdateServiceContract;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.miami.game.core.downloader.sync.domain.DownloaderSyncInteractor;
import com.miami.game.core.downloader.sync.domain.model.BytesAndSpeedState;
import com.miami.game.core.files.updater.domain.model.CheckedFile;
import com.miami.game.core.files.updater.domain.model.FilesUpdaterState;
import java.io.File;
import java.security.MessageDigest;
import java.util.LinkedList;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
@Singleton
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J.\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0003b\u0010\b\u001d\u0012\f\b\u001e\u0012\b\b\fJ\u0004\b\b(\u001fJ\u000e\u0010 \u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010!J\u0006\u0010#\u001a\u00020\u0016J\u000e\u0010$\u001a\u00020%H\u0082@¢\u0006\u0002\u0010!J\u0016\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0082@¢\u0006\u0002\u0010!J\u000e\u0010,\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010!J\f\u0010-\u001a\u00020.*\u00020/H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u0002\b1¨\u00060"}, d2 = {"Lcom/miami/game/core/files/updater/domain/FilesUpdaterInteractor;", "", "downloaderSyncInteractor", "Lcom/miami/game/core/downloader/sync/domain/DownloaderSyncInteractor;", "<init>", "(Lcom/miami/game/core/downloader/sync/domain/DownloaderSyncInteractor;)V", "Ljavax/inject/Inject;", "stateStore", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/miami/game/core/files/updater/domain/model/FilesUpdaterState;", "interactorStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getInteractorStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "gameInfoFilesCheckedList", "Ljava/util/LinkedList;", "Lcom/miami/game/core/files/updater/domain/model/CheckedFile;", "collectBytes", "Lkotlinx/coroutines/Job;", "updateStateBytes", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/miami/game/core/downloader/sync/domain/model/BytesAndSpeedState;", "calculatePercentage", "bytes", "", UpdateServiceContract.BundleKey.SPEED, "Landroid/annotation/SuppressLint;", "value", "DefaultLocale", "downloadGame", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDownload", "onRepairGameClick", "repairGame", "", "downloadFiles", "currentTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finalValidationFiles", "", "Lcom/miami/game/core/domain/model/GameInfoFile;", "cancelDownloadFiles", "md5", "", "Ljava/io/File;", "files-updater", "Ljavax/inject/Singleton;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FilesUpdaterInteractor {
    private final DownloaderSyncInteractor downloaderSyncInteractor;
    private LinkedList<CheckedFile> gameInfoFilesCheckedList;
    private final StateFlow<FilesUpdaterState> interactorStateFlow;
    private final CoroutineScope scope;
    private final MutableStateFlow<FilesUpdaterState> stateStore;

    @Inject
    public FilesUpdaterInteractor(DownloaderSyncInteractor downloaderSyncInteractor) {
        Intrinsics.checkNotNullParameter(downloaderSyncInteractor, "downloaderSyncInteractor");
        this.downloaderSyncInteractor = downloaderSyncInteractor;
        MutableStateFlow<FilesUpdaterState> MutableStateFlow = StateFlowKt.MutableStateFlow(FilesUpdaterState.Companion.initial());
        this.stateStore = MutableStateFlow;
        this.interactorStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.gameInfoFilesCheckedList = new LinkedList<>();
    }

    public final StateFlow<FilesUpdaterState> getInteractorStateFlow() {
        return this.interactorStateFlow;
    }

    public final Job collectBytes() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FilesUpdaterInteractor$collectBytes$1(this, null), 3, null);
        return launch$default;
    }

    public final void updateStateBytes(BytesAndSpeedState bytesAndSpeedState) {
        calculatePercentage(bytesAndSpeedState.getBytes(), bytesAndSpeedState.getSpeed());
    }

    static void calculatePercentage$default(FilesUpdaterInteractor filesUpdaterInteractor, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        filesUpdaterInteractor.calculatePercentage(j, j2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void calculatePercentage(long r31, long r33) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.files.updater.domain.FilesUpdaterInteractor.calculatePercentage(long, long):void");
    }

    public final Object downloadGame(Continuation<? super Job> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new FilesUpdaterInteractor$downloadGame$2(this, null), continuation);
    }

    public final Object cancelDownload(Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FilesUpdaterInteractor$cancelDownload$2(this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public final void onRepairGameClick() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new FilesUpdaterInteractor$onRepairGameClick$1(this, null), 3, null);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object repairGame(kotlin.coroutines.Continuation<? super java.lang.Boolean> r28) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.files.updater.domain.FilesUpdaterInteractor.repairGame(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object downloadFiles(long j, Continuation<? super Unit> continuation) throws Exception {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FilesUpdaterInteractor$downloadFiles$2(this, j, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finalValidationFiles(kotlin.coroutines.Continuation<? super java.util.List<com.miami.game.core.domain.model.GameInfoFile>> r18) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.files.updater.domain.FilesUpdaterInteractor.finalValidationFiles(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object cancelDownloadFiles(Continuation<? super Unit> continuation) throws Exception {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new FilesUpdaterInteractor$cancelDownloadFiles$2(this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    private final String md5(File file) {
        byte[] digest = MessageDigest.getInstance("MD5").digest(FilesKt.readBytes(file));
        Intrinsics.checkNotNull(digest);
        return HexExtensionsKt.toHexString$default(digest, (HexFormat) null, 1, (Object) null);
    }
}
