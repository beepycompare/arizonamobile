package com.miami.game.core.connection.resolver;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.connection.resolver.FirebaseConfigHelper", f = "FirebaseServerHandler.kt", i = {0, 0, 0, 0}, l = {371}, m = "fetchAndActivateWithRetry", n = {"minimumIntervalSeconds", "attempts", "attempt", "fetched"}, nl = {373}, s = {"J$0", "I$0", "I$2", "I$3"}, v = 2)
final class FirebaseConfigHelper$fetchAndActivateWithRetry$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    int label;
    Object result;
    final FirebaseConfigHelper this$0;

    FirebaseConfigHelper$fetchAndActivateWithRetry$1(FirebaseConfigHelper firebaseConfigHelper, Continuation<? super FirebaseConfigHelper$fetchAndActivateWithRetry$1> continuation) {
        super(continuation);
        this.this$0 = firebaseConfigHelper;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object fetchAndActivateWithRetry;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        fetchAndActivateWithRetry = this.this$0.fetchAndActivateWithRetry(0L, 0, this);
        return fetchAndActivateWithRetry;
    }
}
