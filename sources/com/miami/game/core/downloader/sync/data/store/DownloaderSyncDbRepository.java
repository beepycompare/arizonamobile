package com.miami.game.core.downloader.sync.data.store;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.miami.game.core.domain.model.DownloaderInfo;
import com.miami.game.core.downloader.database.DownloaderInfoDatabase;
import com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
@Singleton
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0086@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\b0\u0019J\u000e\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\nJ\u0018\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u0002\b!¨\u0006 "}, d2 = {"Lcom/miami/game/core/downloader/sync/data/store/DownloaderSyncDbRepository;", "", "database", "Lcom/miami/game/core/downloader/database/DownloaderInfoDatabase;", "<init>", "(Lcom/miami/game/core/downloader/database/DownloaderInfoDatabase;)V", "Ljavax/inject/Inject;", "getAllNotCompletedTasks", "", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveDownloaderInfoDbModel", "", "data", "Lcom/miami/game/core/downloader/database/entity/DownloaderInfoDbModel;", "(Lcom/miami/game/core/downloader/database/entity/DownloaderInfoDbModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTask", "Lcom/miami/game/core/domain/model/DownloaderInfo;", TtmlNode.ATTR_ID, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCompleted", "isCompleted", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllFlow", "Lkotlinx/coroutines/flow/Flow;", "wipeData", "", "deleteDownloaderInfo", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloader-sync", "Ljavax/inject/Singleton;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class DownloaderSyncDbRepository {
    private final DownloaderInfoDatabase database;

    @Inject
    public DownloaderSyncDbRepository(DownloaderInfoDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.database = database;
    }

    public final Object getAllNotCompletedTasks(Continuation<? super List<Long>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DownloaderSyncDbRepository$getAllNotCompletedTasks$2(this, null), continuation);
    }

    public final Object saveDownloaderInfoDbModel(DownloaderInfoDbModel downloaderInfoDbModel, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new DownloaderSyncDbRepository$saveDownloaderInfoDbModel$2(downloaderInfoDbModel, this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTask(long r5, kotlin.coroutines.Continuation<? super com.miami.game.core.domain.model.DownloaderInfo> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository$getTask$1
            if (r0 == 0) goto L14
            r0 = r7
            com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository$getTask$1 r0 = (com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository$getTask$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository$getTask$1 r0 = new com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository$getTask$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            long r4 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            com.miami.game.core.downloader.database.DownloaderInfoDatabase r4 = r4.database
            com.miami.game.core.downloader.database.dao.DownloaderInfoDao r4 = r4.downloaderInfoDao()
            r0.J$0 = r5
            r0.label = r3
            java.lang.Object r7 = r4.get(r5, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel r7 = (com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel) r7
            if (r7 == 0) goto L51
            com.miami.game.core.domain.model.DownloaderInfo r4 = com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepositoryKt.access$toDomain(r7)
            return r4
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository.getTask(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updateCompleted(long j, boolean z, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new DownloaderSyncDbRepository$updateCompleted$2(this, j, z, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public final Flow<List<DownloaderInfo>> getAllFlow() {
        return new DownloaderSyncDbRepository$getAllFlow$$inlined$map$1(this.database.downloaderInfoDao().getAllFlow());
    }

    public final Object wipeData(Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DownloaderSyncDbRepository$wipeData$2(this, null), continuation);
    }

    public final Object deleteDownloaderInfo(String str, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new DownloaderSyncDbRepository$deleteDownloaderInfo$2(str, this, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }
}
