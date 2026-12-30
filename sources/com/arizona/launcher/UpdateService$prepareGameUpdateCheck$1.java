package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService", f = "UpdateService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {657}, m = "prepareGameUpdateCheck", n = {"response", "server", "kind", "evaluation", "viceResponse", "operationToken", "migrationPending", "generationIncomplete", "viceEnabled"}, nl = {737}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "I$1", "Z$0"}, v = 2)
final class UpdateService$prepareGameUpdateCheck$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    Object result;
    final UpdateService this$0;

    UpdateService$prepareGameUpdateCheck$1(UpdateService updateService, Continuation<? super UpdateService$prepareGameUpdateCheck$1> continuation) {
        super(continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object prepareGameUpdateCheck;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        prepareGameUpdateCheck = this.this$0.prepareGameUpdateCheck(null, null, null, 0L, this);
        return prepareGameUpdateCheck;
    }
}
