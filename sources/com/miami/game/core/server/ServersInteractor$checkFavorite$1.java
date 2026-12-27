package com.miami.game.core.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.server.ServersInteractor", f = "ServersInteractor.kt", i = {}, l = {104}, m = "checkFavorite", n = {}, nl = {105}, s = {}, v = 2)
final class ServersInteractor$checkFavorite$1 extends ContinuationImpl {
    int label;
    Object result;
    final ServersInteractor this$0;

    ServersInteractor$checkFavorite$1(ServersInteractor serversInteractor, Continuation<? super ServersInteractor$checkFavorite$1> continuation) {
        super(continuation);
        this.this$0 = serversInteractor;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object checkFavorite;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        checkFavorite = this.this$0.checkFavorite(this);
        return checkFavorite;
    }
}
