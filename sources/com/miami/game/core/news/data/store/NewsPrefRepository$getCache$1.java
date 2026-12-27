package com.miami.game.core.news.data.store;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.news.data.store.NewsPrefRepository", f = "NewsPrefRepository.kt", i = {0, 0}, l = {43}, m = "getCache", n = {"$this$getSuspend$iv", "key$iv"}, nl = {23}, s = {"L$0", "L$1"}, v = 2)
final class NewsPrefRepository$getCache$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final NewsPrefRepository this$0;

    NewsPrefRepository$getCache$1(NewsPrefRepository newsPrefRepository, Continuation<? super NewsPrefRepository$getCache$1> continuation) {
        super(continuation);
        this.this$0 = newsPrefRepository;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCache(this);
    }
}
