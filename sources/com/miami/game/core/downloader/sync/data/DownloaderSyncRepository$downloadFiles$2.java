package com.miami.game.core.downloader.sync.data;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.extractor.ts.TsExtractor;
import com.miami.game.core.domain.model.GameInfoFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ru.mrlargha.commonui.elements.donate.presentation.views.DonateAuctionConfettiView;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.downloader.sync.data.DownloaderSyncRepository$downloadFiles$2", f = "DownloaderSyncRepository.kt", i = {2}, l = {63, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, DonateAuctionConfettiView.PARTICLE_COUNT}, m = "invokeSuspend", n = {"data"}, nl = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT, DonateAuctionConfettiView.PARTICLE_COUNT, TsExtractor.TS_SYNC_BYTE}, s = {"L$0"}, v = 2)
final class DownloaderSyncRepository$downloadFiles$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
    final long $currentTime;
    final GameInfoFile $gameInfoFile;
    Object L$0;
    int label;
    final DownloaderSyncRepository this$0;

    DownloaderSyncRepository$downloadFiles$2(GameInfoFile gameInfoFile, DownloaderSyncRepository downloaderSyncRepository, long j, Continuation<? super DownloaderSyncRepository$downloadFiles$2> continuation) {
        super(2, continuation);
        this.$gameInfoFile = gameInfoFile;
        this.this$0 = downloaderSyncRepository;
        this.$currentTime = j;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloaderSyncRepository$downloadFiles$2(this.$gameInfoFile, this.this$0, this.$currentTime, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
        return ((DownloaderSyncRepository$downloadFiles$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r7 = r7.L$0
            com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel r7 = (com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8f
        L1a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L26:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L2a:
            kotlin.ResultKt.throwOnFailure(r8)
            timber.log.Timber$Forest r8 = timber.log.Timber.Forest
            com.miami.game.core.domain.model.GameInfoFile r1 = r7.$gameInfoFile
            java.lang.String r1 = r1.getName()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Загрузка начата "
            r5.<init>(r6)
            java.lang.StringBuilder r1 = r5.append(r1)
            java.lang.String r1 = r1.toString()
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r8.d(r1, r5)
            com.miami.game.core.downloader.sync.data.DownloaderSyncRepository r8 = r7.this$0
            com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository r8 = com.miami.game.core.downloader.sync.data.DownloaderSyncRepository.access$getDbRepository$p(r8)
            com.miami.game.core.domain.model.GameInfoFile r1 = r7.$gameInfoFile
            java.lang.String r1 = r1.getName()
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r4
            java.lang.Object r8 = r8.deleteDownloaderInfo(r1, r5)
            if (r8 != r0) goto L62
            goto L8d
        L62:
            com.miami.game.core.downloader.sync.data.DownloaderSyncRepository r8 = r7.this$0
            com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository r8 = com.miami.game.core.downloader.sync.data.DownloaderSyncRepository.access$getApiRepository$p(r8)
            com.miami.game.core.domain.model.GameInfoFile r1 = r7.$gameInfoFile
            long r4 = r7.$currentTime
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r3
            java.lang.Object r8 = r8.downloadFile(r1, r4, r6)
            if (r8 != r0) goto L78
            goto L8d
        L78:
            com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel r8 = (com.miami.game.core.downloader.database.entity.DownloaderInfoDbModel) r8
            com.miami.game.core.downloader.sync.data.DownloaderSyncRepository r1 = r7.this$0
            com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository r1 = com.miami.game.core.downloader.sync.data.DownloaderSyncRepository.access$getDbRepository$p(r1)
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r7 = r1.saveDownloaderInfoDbModel(r8, r3)
            if (r7 != r0) goto L8e
        L8d:
            return r0
        L8e:
            r7 = r8
        L8f:
            long r7 = r7.getId()
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.data.DownloaderSyncRepository$downloadFiles$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
