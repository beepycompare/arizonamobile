package com.miami.game.core.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
@Metadata(k = 3, mv = {2, 4, 0}, xi = 48)
@DebugMetadata(c = "com.miami.game.core.server.ServersInteractor", f = "ServersInteractor.kt", i = {0, 0, 2}, l = {393, 319, 322, 330}, m = "getServersDesktopList", n = {"$this$getSuspend$iv", "key$iv", "serverList"}, nl = {286, 417, 323, 331}, s = {"L$0", "L$1", "L$0"}, v = 2)
final class ServersInteractor$getServersDesktopList$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ServersInteractor this$0;

    ServersInteractor$getServersDesktopList$1(ServersInteractor serversInteractor, Continuation<? super ServersInteractor$getServersDesktopList$1> continuation) {
        super(continuation);
        this.this$0 = serversInteractor;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Object serversDesktopList;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        serversDesktopList = this.this$0.getServersDesktopList(this);
        return serversDesktopList;
    }
}
