package com.miami.game.core.local.repository.common;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.local.repository.common.LocalRepository", f = "LocalRepository.kt", i = {0, 0}, l = {56}, m = "remove$suspendImpl", n = {"$this", "key"}, nl = {61}, s = {"L$0", "L$1"}, v = 2)
final class LocalRepository$remove$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final LocalRepository this$0;

    LocalRepository$remove$1(LocalRepository localRepository, Continuation<? super LocalRepository$remove$1> continuation) {
        super(continuation);
        this.this$0 = localRepository;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LocalRepository.remove$suspendImpl(this.this$0, null, this);
    }
}
