package com.miami.game.core.local.repository.common;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.local.repository.common.LocalRepository", f = "LocalRepository.kt", i = {0, 0, 0}, l = {31}, m = "save$suspendImpl", n = {"$this", "key", "value"}, nl = {41}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class LocalRepository$save$1<V> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final LocalRepository this$0;

    LocalRepository$save$1(LocalRepository localRepository, Continuation<? super LocalRepository$save$1> continuation) {
        super(continuation);
        this.this$0 = localRepository;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LocalRepository.save$suspendImpl(this.this$0, null, null, this);
    }
}
