package com.miami.game.core.downloader.sync.data;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.downloader.sync.data.DownloaderSyncRepository$cancelDownloadFiles$2", f = "DownloaderSyncRepository.kt", i = {1}, l = {80, 81}, m = "invokeSuspend", n = {"currentIdTasks"}, nl = {81, 82}, s = {"L$0"}, v = 2)
final class DownloaderSyncRepository$cancelDownloadFiles$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final DownloaderSyncRepository this$0;

    DownloaderSyncRepository$cancelDownloadFiles$2(DownloaderSyncRepository downloaderSyncRepository, Continuation<? super DownloaderSyncRepository$cancelDownloadFiles$2> continuation) {
        super(2, continuation);
        this.this$0 = downloaderSyncRepository;
    }

    @Override
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloaderSyncRepository$cancelDownloadFiles$2(this.this$0, continuation);
    }

    @Override
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DownloaderSyncRepository$cancelDownloadFiles$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r5 = r5.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L37
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            com.miami.game.core.downloader.sync.data.DownloaderSyncRepository r6 = r5.this$0
            com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository r6 = com.miami.game.core.downloader.sync.data.DownloaderSyncRepository.access$getDbRepository$p(r6)
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r3
            java.lang.Object r6 = r6.getAllNotCompletedTasks(r1)
            if (r6 != r0) goto L37
            goto L50
        L37:
            java.util.List r6 = (java.util.List) r6
            com.miami.game.core.downloader.sync.data.DownloaderSyncRepository r1 = r5.this$0
            com.miami.game.core.downloader.sync.data.api.DownloaderSyncApiRepository r1 = com.miami.game.core.downloader.sync.data.DownloaderSyncRepository.access$getApiRepository$p(r1)
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r4
            r5.label = r2
            java.lang.Object r5 = r1.cancelDownloadFiles(r6, r3)
            if (r5 != r0) goto L51
        L50:
            return r0
        L51:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miami.game.core.downloader.sync.data.DownloaderSyncRepository$cancelDownloadFiles$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
