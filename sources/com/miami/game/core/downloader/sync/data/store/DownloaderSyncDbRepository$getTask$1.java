package com.miami.game.core.downloader.sync.data.store;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.downloader.sync.data.store.DownloaderSyncDbRepository", f = "DownloaderSyncDbRepository.kt", i = {0}, l = {37}, m = "getTask", n = {TtmlNode.ATTR_ID}, nl = {38}, s = {"J$0"}, v = 2)
final class DownloaderSyncDbRepository$getTask$1 extends ContinuationImpl {
    long J$0;
    int label;
    Object result;
    final DownloaderSyncDbRepository this$0;

    DownloaderSyncDbRepository$getTask$1(DownloaderSyncDbRepository downloaderSyncDbRepository, Continuation<? super DownloaderSyncDbRepository$getTask$1> continuation) {
        super(continuation);
        this.this$0 = downloaderSyncDbRepository;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTask(0L, this);
    }
}
