package com.arizona.launcher;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.arizona.launcher.UpdateService", f = "UpdateService.kt", i = {0, 0}, l = {567}, m = "runPrimaryGameCheckPreflight", n = {"operationToken", "startedAtElapsedMs"}, nl = {568}, s = {"J$0", "J$1"}, v = 2)
final class UpdateService$runPrimaryGameCheckPreflight$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    Object result;
    final UpdateService this$0;

    UpdateService$runPrimaryGameCheckPreflight$1(UpdateService updateService, Continuation<? super UpdateService$runPrimaryGameCheckPreflight$1> continuation) {
        super(continuation);
        this.this$0 = updateService;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object runPrimaryGameCheckPreflight;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        runPrimaryGameCheckPreflight = this.this$0.runPrimaryGameCheckPreflight(0L, this);
        return runPrimaryGameCheckPreflight;
    }
}
