package com.arizona.launcher.updater.archive.orchestrator;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.ArchiveBootstrapPrefetcher", f = "ArchiveBootstrapPrefetcher.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "prefetch", n = {"packages", "serverBaseUrl", "archivePackage", ImagesContract.URL, "identity"}, nl = {49}, s = {"L$0", "L$1", "L$3", "L$4", "L$5"}, v = 2)
final class ArchiveBootstrapPrefetcher$prefetch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;
    final ArchiveBootstrapPrefetcher this$0;

    ArchiveBootstrapPrefetcher$prefetch$1(ArchiveBootstrapPrefetcher archiveBootstrapPrefetcher, Continuation<? super ArchiveBootstrapPrefetcher$prefetch$1> continuation) {
        super(continuation);
        this.this$0 = archiveBootstrapPrefetcher;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.prefetch(null, null, this);
    }
}
