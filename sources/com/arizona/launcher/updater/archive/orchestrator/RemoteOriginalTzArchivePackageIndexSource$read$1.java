package com.arizona.launcher.updater.archive.orchestrator;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.updater.archive.orchestrator.RemoteOriginalTzArchivePackageIndexSource", f = "ArchiveManifestResolver.kt", i = {0, 0, 0}, l = {889}, m = "read", n = {"packageDescriptor", "serverBaseUrl", "archiveUrl"}, nl = {894}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class RemoteOriginalTzArchivePackageIndexSource$read$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final RemoteOriginalTzArchivePackageIndexSource this$0;

    RemoteOriginalTzArchivePackageIndexSource$read$1(RemoteOriginalTzArchivePackageIndexSource remoteOriginalTzArchivePackageIndexSource, Continuation<? super RemoteOriginalTzArchivePackageIndexSource$read$1> continuation) {
        super(continuation);
        this.this$0 = remoteOriginalTzArchivePackageIndexSource;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.read(null, null, this);
    }
}
