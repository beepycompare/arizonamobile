package com.miami.game.core.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.server.ServersInteractor", f = "ServersInteractor.kt", i = {0, 0, 1, 1}, l = {393, 199}, m = "getCurrentServer", n = {"$this$getSuspend$iv", "key$iv", "currentServer", "it"}, nl = {197, 199}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
final class ServersInteractor$getCurrentServer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ServersInteractor this$0;

    ServersInteractor$getCurrentServer$1(ServersInteractor serversInteractor, Continuation<? super ServersInteractor$getCurrentServer$1> continuation) {
        super(continuation);
        this.this$0 = serversInteractor;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object currentServer;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        currentServer = this.this$0.getCurrentServer(this);
        return currentServer;
    }
}
