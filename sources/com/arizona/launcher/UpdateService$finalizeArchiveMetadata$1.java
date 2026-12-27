package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService", f = "UpdateService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {1919, 1925}, m = "finalizeArchiveMetadata", n = {"manifest", "session", "maintenance", "shouldPurgeMapCache", "manifest", "session", "maintenance", "finalized", "shouldPurgeMapCache"}, nl = {1920, 1930}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 2)
final class UpdateService$finalizeArchiveMetadata$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    Object result;
    final UpdateService this$0;

    UpdateService$finalizeArchiveMetadata$1(UpdateService updateService, Continuation<? super UpdateService$finalizeArchiveMetadata$1> continuation) {
        super(continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.finalizeArchiveMetadata(null, this);
    }
}
