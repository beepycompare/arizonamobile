package com.miami.game.core.downloader.sync.data.api;

import com.google.android.gms.common.internal.ImagesContract;
import com.miami.game.core.domain.model.GameInfoFile;
import com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/miami/game/core/downloader/database/entity/DownloaderInfoDbModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository$downloadFile$2", f = "DownloaderSyncApiRepository.kt", i = {1}, l = {73, 74}, m = "invokeSuspend", n = {ImagesContract.URL}, nl = {74, 79}, s = {"L$0"}, v = 2)
final class DownloaderSyncApiRepository$downloadFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloaderInfoDbModel>, Object> {
    final long $currentTime;
    final GameInfoFile $gameInfoFile;
    Object L$0;
    int label;
    final DownloaderSyncApiRepository this$0;

    DownloaderSyncApiRepository$downloadFile$2(DownloaderSyncApiRepository downloaderSyncApiRepository, GameInfoFile gameInfoFile, long j, Continuation<? super DownloaderSyncApiRepository$downloadFile$2> continuation) {
        super(2, continuation);
        this.this$0 = downloaderSyncApiRepository;
        this.$gameInfoFile = gameInfoFile;
        this.$currentTime = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloaderSyncApiRepository$downloadFile$2(this.this$0, this.$gameInfoFile, this.$currentTime, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloaderInfoDbModel> continuation) {
        return ((DownloaderSyncApiRepository$downloadFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r13.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L71
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1e:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L38
        L22:
            kotlin.ResultKt.throwOnFailure(r14)
            com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository r14 = r13.this$0
            com.miami.game.core.connection.resolver.api.ConnectionResolver r14 = com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository.access$getConnectionResolver$p(r14)
            r1 = r13
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r13.label = r3
            r3 = -1
            java.lang.Object r14 = r14.getDownloadFilesChannel(r3, r1)
            if (r14 != r0) goto L38
            goto L70
        L38:
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Object r14 = r14.component1()
            java.lang.String r14 = (java.lang.String) r14
            com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository r1 = r13.this$0
            com.miami.game.core.domain.model.GameInfoFile r3 = r13.$gameInfoFile
            java.lang.String r3 = r3.getPath()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r14)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            com.miami.game.core.domain.model.GameInfoFile r4 = r13.$gameInfoFile
            java.lang.String r4 = r4.getLocalPath()
            r5 = r13
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r13.L$0 = r14
            r13.label = r2
            java.lang.Object r14 = r1.downloadFile(r3, r4, r5)
            if (r14 != r0) goto L71
        L70:
            return r0
        L71:
            java.lang.Number r14 = (java.lang.Number) r14
            long r1 = r14.longValue()
            com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel r0 = new com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.String r3 = r14.getPath()
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.String r4 = r14.getName()
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.Long r5 = r14.getSize()
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.String r6 = r14.getHash()
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.Long r7 = r14.getDateChange()
            com.miami.game.core.domain.model.GameInfoFile r14 = r13.$gameInfoFile
            java.lang.String r8 = r14.getGpuType()
            long r13 = r13.$currentTime
            java.lang.Long r10 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r13)
            long r13 = java.lang.System.currentTimeMillis()
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r13)
            r9 = 0
            r11 = 0
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository$downloadFile$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
