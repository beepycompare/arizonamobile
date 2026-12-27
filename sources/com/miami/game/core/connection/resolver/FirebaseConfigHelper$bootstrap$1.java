package com.miami.game.core.connection.resolver;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.connection.resolver.FirebaseConfigHelper", f = "FirebaseServerHandler.kt", i = {}, l = {191, 192}, m = "bootstrap", n = {}, nl = {192, -1}, s = {}, v = 2)
final class FirebaseConfigHelper$bootstrap$1 extends ContinuationImpl {
    int label;
    Object result;
    final FirebaseConfigHelper this$0;

    FirebaseConfigHelper$bootstrap$1(FirebaseConfigHelper firebaseConfigHelper, Continuation<? super FirebaseConfigHelper$bootstrap$1> continuation) {
        super(continuation);
        this.this$0 = firebaseConfigHelper;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bootstrap(this);
    }
}
