package com.google.firebase.sessions;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl", f = "SharedSessionRepository.kt", i = {0, 0}, l = {206}, m = "notifySubscribers", n = {"sessionId", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY}, s = {"L$0", "L$1"})
final class SharedSessionRepositoryImpl$notifySubscribers$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final SharedSessionRepositoryImpl this$0;

    SharedSessionRepositoryImpl$notifySubscribers$1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, Continuation<? super SharedSessionRepositoryImpl$notifySubscribers$1> continuation) {
        super(continuation);
        this.this$0 = sharedSessionRepositoryImpl;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.notifySubscribers(null, null, this);
    }
}
